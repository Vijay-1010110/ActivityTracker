package com.activitytracker.features.tracker.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ManualEntryScreen(
    viewModel: ManualEntryViewModel,
    onNavigateBack: () -> Unit
) {
    var categoryId by viewModel.categoryId.collectAsState()
    val isSaved by viewModel.isSaved.collectAsState()

    LaunchedEffect(isSaved) {
        if (isSaved) {
            onNavigateBack()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("Manual Session Entry", style = MaterialTheme.typography.headlineMedium)
        
        TextField(
            value = categoryId,
            onValueChange = { viewModel.onCategoryChanged(it) },
            label = { Text("Category ID") },
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = { 
                val now = System.currentTimeMillis()
                viewModel.saveManualEntry(now - 3600000, now) 
            },
            modifier = Modifier.fillMaxWidth(),
            enabled = categoryId.isNotBlank()
        ) {
            Text("Save Manual Log")
        }

        OutlinedButton(
            onClick = onNavigateBack,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Cancel")
        }
    }
}
