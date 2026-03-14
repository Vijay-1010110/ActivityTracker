package com.activitytracker.features.dashboard.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ConflictResolverScreen(
    onNavigateBack: () -> Unit
) {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Merge Conflicts", style = MaterialTheme.typography.headlineMedium)
        Text(
            "The following sessions have conflicting changes between this device and the cloud.",
            style = MaterialTheme.typography.bodySmall
        )
        
        Spacer(modifier = Modifier.height(24.dp))

        // Placeholder for conflicting sessions
        Text("No active conflicts", style = MaterialTheme.typography.bodyMedium)

        Spacer(modifier = Modifier.weight(1f))

        Button(onClick = onNavigateBack, modifier = Modifier.fillMaxWidth()) {
            Text("Back to Dashboard")
        }
    }
}
