package com.activitytracker.features.tracker.service

import android.app.*
import android.content.Intent
import android.os.IBinder
import androidx.core.app.NotificationCompat
import com.activitytracker.domain.usecase.StopSessionUseCase
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.*
import javax.inject.Inject

@AndroidEntryPoint
class TrackingService : Service() {

    @Inject
    lateinit var stopSessionUseCase: StopSessionUseCase

    private val serviceScope = CoroutineScope(SupervisorJob() + Dispatchers.Main)
    
    private var currentSessionId: String? = null

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        when (intent?.action) {
            ACTION_START -> {
                currentSessionId = intent.getStringExtra(EXTRA_SESSION_ID)
                startForegroundService()
            }
            ACTION_STOP -> {
                stopTracking()
            }
        }
        return START_STICKY
    }

    private fun startForegroundService() {
        // Capture initial metadata
        val connectivity = com.activitytracker.core.utils.ConnectivityHelper.getConnectivitySnapshot(this)
        // In a real app, we'd store this in the session entity metadata
        
        val channelId = "tracking_channel"
        val notificationManager = getSystemService(NotificationManager::class.java)
        
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_TypeCodes.O) {
            val channel = NotificationChannel(
                channelId,
                "Active Session",
                NotificationManager.IMPORTANCE_LOW
            )
            notificationManager.createNotificationChannel(channel)
        }

        val notification = NotificationCompat.Builder(this, channelId)
            .setContentTitle("Activity Tracking Active")
            .setContentText("Recording session...")
            .setSmallIcon(android.R.drawable.ic_media_play)
            .setOngoing(true)
            .build()

        startForeground(NOTIFICATION_ID, notification)
    }

    private fun stopTracking() {
        serviceScope.launch {
            val stats = com.activitytracker.core.utils.UsageStatsHelper.getAppUsageStats(
                this@TrackingService,
                System.currentTimeMillis() - 3600000, // example: last hour
                System.currentTimeMillis()
            )
            // Store stats in session metadata before stopping
            
            currentSessionId?.let { stopSessionUseCase(it) }
            stopForeground(STOP_FOREGROUND_REMOVE)
            stopSelf()
        }
    }

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onDestroy() {
        serviceScope.cancel()
        super.onDestroy()
    }

    companion object {
        const val NOTIFICATION_ID = 1
        const val ACTION_START = "ACTION_START"
        const val ACTION_STOP = "ACTION_STOP"
        const val EXTRA_SESSION_ID = "EXTRA_SESSION_ID"
    }
}
