package com.activitytracker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import com.activitytracker.features.dashboard.ui.DashboardScreen
import com.activitytracker.features.dashboard.ui.DashboardViewModel
import com.activitytracker.features.tracker.ui.ManualEntryScreen
import com.activitytracker.features.tracker.ui.ManualEntryViewModel
import com.activitytracker.features.tracker.ui.TrackerScreen
import com.activitytracker.features.tracker.ui.TrackerViewModel
import com.activitytracker.assistant.AssistantCommandRouter
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    @Inject lateinit var assistantRouter: AssistantCommandRouter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        assistantRouter.handleIntent(intent)
        enableEdgeToEdge()
        setContent {
            ActivityTrackerTheme {
                MainContent()
            }
        }
    }

    override fun onNewIntent(intent: Intent?) {
        super.onNewIntent(intent)
        intent?.let {
            assistantRouter.handleIntent(it)
        }
    }
}

@Composable
fun MainContent() {
    var currentScreen by remember { mutableStateOf("tracker") }

    Scaffold(
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = currentScreen == "tracker",
                    onClick = { currentScreen = "tracker" },
                    icon = { Icon(Icons.Default.PlayArrow, contentDescription = "Tracker") },
                    label = { Text("Tracker") }
                )
                NavigationBarItem(
                    selected = currentScreen == "manual",
                    onClick = { currentScreen = "manual" },
                    icon = { Icon(Icons.Default.Add, contentDescription = "Manual") },
                    label = { Text("Manual") }
                )
                NavigationBarItem(
                    selected = currentScreen == "dashboard",
                    onClick = { currentScreen = "dashboard" },
                    icon = { Icon(Icons.Default.List, contentDescription = "Dashboard") },
                    label = { Text("Dashboard") }
                )
                NavigationBarItem(
                    selected = currentScreen == "settings",
                    onClick = { currentScreen = "settings" },
                    icon = { Icon(Icons.Default.Settings, contentDescription = "Settings") },
                    label = { Text("Settings") }
                )
            }
        }
    ) { innerPadding ->
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            color = MaterialTheme.colorScheme.background
        ) {
            when (currentScreen) {
                "tracker" -> {
                    val viewModel: TrackerViewModel = androidx.lifecycle.viewmodel.compose.viewModel()
                    TrackerScreen(viewModel = viewModel)
                }
                "manual" -> {
                    val viewModel: ManualEntryViewModel = androidx.lifecycle.viewmodel.compose.viewModel()
                    ManualEntryScreen(
                        viewModel = viewModel,
                        onNavigateBack = { currentScreen = "dashboard" }
                    )
                }
                "dashboard" -> {
                    val viewModel: DashboardViewModel = androidx.lifecycle.viewmodel.compose.viewModel()
                    DashboardScreen(viewModel = viewModel)
                }
                "settings" -> {
                    com.activitytracker.features.dashboard.ui.SettingsScreen()
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Welcome to $name!",
        modifier = modifier
    )
}

@Composable
fun ActivityTrackerTheme(content: @Composable () -> Unit) {
    // Placeholder theme
    content()
}
