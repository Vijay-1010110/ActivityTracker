package com.activitytracker.shared_ui.charts

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun SimpleBarChart(
    data: List<Pair<String, Float>>,
    modifier: Modifier = Modifier,
    barColor: Color = MaterialTheme.colorScheme.primary
) {
    val maxVal = data.maxOfOrNull { it.second } ?: 1f
    
    Canvas(modifier = modifier) {
        val width = size.width
        val height = size.height
        val barWidth = width / (data.size * 1.5f)
        val space = (width - barWidth * data.size) / (data.size + 1)

        data.forEachIndexed { index, pair ->
            val barHeight = (pair.second / maxVal) * height
            val x = space + index * (barWidth + space)
            val y = height - barHeight

            drawRect(
                color = barColor,
                topLeft = Offset(x, y),
                size = Size(barWidth, barHeight)
            )
        }
    }
}

@Composable
fun WeeklyHeatmap(
    // data: Map<DayOfWeek, List<Float>> (24 hours)
    modifier: Modifier = Modifier
) {
    // Placeholder for a heatmap implementation
    Canvas(modifier = modifier) {
        // Draw 7x24 grid
    }
}
