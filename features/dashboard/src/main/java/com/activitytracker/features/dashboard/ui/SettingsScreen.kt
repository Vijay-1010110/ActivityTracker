package com.activitytracker.features.dashboard.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.activitytracker.core.utils.UsageStatsHelper

@Composable
fun SettingsScreen(
    authViewModel: AuthViewModel = androidx.lifecycle.viewmodel.compose.viewModel()
) {
    val context = LocalContext.current
    val currentUser by authViewModel.currentUser.collectAsState(initial = null)
    
    var hasUsagePermission by remember { 
        mutableStateOf(UsageStatsHelper.hasUsageStatsPermission(context)) 
    }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Account", style = MaterialTheme.typography.headlineMedium)
        
        Spacer(modifier = Modifier.height(16.dp))

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                if (currentUser == null) {
                    Text("Not signed in", style = MaterialTheme.typography.titleMedium)
                    Text("Sign in to sync your data across devices.", style = MaterialTheme.typography.bodySmall)
                    Spacer(modifier = Modifier.height(16.dp))
                    Button(onClick = { authViewModel.signInAnonymously() }) {
                        Text("Sign In Anonymously")
                    }
                } else {
                    Text("Signed in as ${currentUser?.uid}", style = MaterialTheme.typography.titleMedium)
                    Spacer(modifier = Modifier.height(16.dp))
                    OutlinedButton(onClick = { authViewModel.signOut() }) {
                        Text("Sign Out")
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text("Privacy Settings", style = MaterialTheme.typography.titleLarge)
        
        Spacer(modifier = Modifier.height(24.dp))

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("App Usage Tracking", style = MaterialTheme.typography.titleMedium)
                Text(
                    "Allow ActivityTracker to see which apps you use during active sessions to provide better insights.",
                    style = MaterialTheme.typography.bodySmall
                )
                Spacer(modifier = Modifier.height(16.dp))
                
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text(if (hasUsagePermission) "Permission Granted" else "Permission Required")
                    Button(onClick = { 
                        UsageStatsHelper.openUsageStatsSettings(context)
                    }) {
                        Text(if (hasUsagePermission) "Check Again" else "Grant Access")
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Data Management", style = MaterialTheme.typography.titleMedium)
                Text("Export your session data for backup or analysis.", style = MaterialTheme.typography.bodySmall)
                Spacer(modifier = Modifier.height(16.dp))

                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Button(
                        onClick = { 
                            // In a real app, we'd trigger a share intent with the file from DataExportHelper
                        },
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Export JSON")
                    }
                    Button(
                        onClick = { 
                            // Trigger CSV export
                        },
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Export CSV")
                    }
                }
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedButton(
                    onClick = { 
                        // Placeholder for file picker and import logic
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Import JSON")
                }
            }
        }
    }
}
