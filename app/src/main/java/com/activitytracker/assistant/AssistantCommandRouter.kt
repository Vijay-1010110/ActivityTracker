package com.activitytracker.assistant

import android.content.Intent
import android.net.Uri
import com.activitytracker.domain.usecase.StartSessionUseCase
import com.activitytracker.domain.usecase.StopSessionUseCase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AssistantCommandRouter @Inject constructor(
    private val startSessionUseCase: StartSessionUseCase,
    private val stopSessionUseCase: StopSessionUseCase
) {
    private val scope = CoroutineScope(Dispatchers.IO)

    fun handleIntent(intent: Intent?) {
        val uri: Uri = intent?.data ?: return

        when (uri.host) {
            "session" -> {
                when (uri.path) {
                    "/start" -> {
                        val category = uri.getQueryParameter("category") ?: "General"
                        scope.launch {
                            startSessionUseCase(category)
                        }
                    }
                    "/stop" -> {
                        scope.launch {
                            stopSessionUseCase()
                        }
                    }
                }
            }
            "stats" -> {
                // Future: Navigate to stats or show toast
            }
        }
    }
}
