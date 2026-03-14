package com.activitytracker.features.tracker.ui

import android.content.Context
import android.content.Intent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.activitytracker.features.tracker.service.TrackingService

@Composable
fun TrackerScreen(
    viewModel: TrackerViewModel
) {
    val context = LocalContext.current
    val activeSession by viewModel.activeSession.collectAsState()

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        if (activeSession == null) {
            val suggested by viewModel.suggestedCategory.collectAsState()
            
            suggested?.let {
                Text(
                    text = "Suggested: $it",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.secondary
                )
                Spacer(modifier = Modifier.height(8.dp))
            }

            Button(
                onClick = {
                    viewModel.startTracking("Work") // Default to Work for now
                    // Start service with a placeholder session ID for now, actual ID will come from ViewModel
                    startService(context, "temp_session_id")
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Start Tracking")
            }
        } else {
            Text("Session Active since ${activeSession?.startTs}")
            Spacer(modifier = Modifier.height(16.dp))
            Button(
                onClick = {
                    viewModel.stopTracking()
                    stopService(context)
                },
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)
            ) {
                Text("Stop Session")
            }
        }
    }
}

private fun startService(context: Context, sessionId: String) {
    val intent = Intent(context, TrackingService::class.java).apply {
        action = TrackingService.ACTION_START
        putExtra(TrackingService.EXTRA_SESSION_ID, sessionId)
    }
    context.startForegroundService(intent)
}

private fun stopService(context: Context) {
    val intent = Intent(context, TrackingService::class.java).apply {
        action = TrackingService.ACTION_STOP
    }
    context.startService(intent)
}
