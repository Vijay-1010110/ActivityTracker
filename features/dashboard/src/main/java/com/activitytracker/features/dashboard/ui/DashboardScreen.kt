package com.activitytracker.features.dashboard.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.activitytracker.core.model.Session
import com.activitytracker.shared_ui.charts.SimpleBarChart
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun DashboardScreen(
    viewModel: DashboardViewModel
) {
    val sessions by viewModel.sessions.collectAsState()
    
    val chartData = remember(sessions) {
        sessions.take(7).reversed().map { 
            val label = it.categoryId
            val value = it.durationMs?.toFloat() ?: 0f
            label to value
        }
    }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Daily Activity", style = MaterialTheme.typography.headlineMedium)
        
        val aiSummary by viewModel.aiSummary.collectAsState()
        val isGenerating by viewModel.isGenerating.collectAsState()

        Spacer(modifier = Modifier.height(16.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.tertiaryContainer)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("AI Insights", style = MaterialTheme.typography.titleMedium)
                Spacer(modifier = Modifier.height(8.dp))
                if (isGenerating) {
                    CircularProgressIndicator(modifier = Modifier.size(24.dp))
                } else {
                    Text(
                        text = aiSummary ?: "Tap refresh for AI activity analysis.",
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
                Spacer(modifier = Modifier.height(12.dp))
                Button(
                    onClick = { viewModel.generateSummary() },
                    modifier = Modifier.align(Alignment.End)
                ) {
                    Text("Refresh")
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))
        
        if (chartData.isNotEmpty()) {
            SimpleBarChart(
                data = chartData,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
                    .padding(vertical = 16.dp)
            )
        }

        Spacer(modifier = Modifier.height(24.dp))
        
        Text("Recent Sessions", style = MaterialTheme.typography.titleLarge)

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(sessions) { session ->
                SessionItem(session)
            }
        }
    }
}

@Composable
fun SessionItem(session: Session) {
    val dateFormat = remember { SimpleDateFormat("MMM dd, HH:mm", Locale.getDefault()) }
    
    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = "Category: ${session.categoryId}", style = MaterialTheme.typography.titleMedium)
            Text(text = "Started: ${dateFormat.format(Date(session.startTs))}", style = MaterialTheme.typography.bodySmall)
            session.durationMs?.let {
                val minutes = it / 60000
                Text(text = "Duration: $minutes min", style = MaterialTheme.typography.bodyMedium)
            }
            Text(text = "Type: ${session.type}", style = MaterialTheme.typography.labelSmall)
        }
    }
}
