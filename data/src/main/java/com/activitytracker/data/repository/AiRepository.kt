package com.activitytracker.data.repository

import com.activitytracker.core.model.Session
import com.google.ai.client.generativeai.GenerativeModel
import com.google.ai.client.generativeai.type.content
import javax.inject.Inject
import javax.inject.Singleton

interface AiRepository {
    suspend fun generateSummary(sessions: List<Session>): String
    suspend fun suggestCategory(startTime: Long): String
}

@Singleton
class GeminiAiRepository @Inject constructor() : AiRepository {
    
    // API Key should be provided via BuildConfig or safe mechanism
    private val generativeModel = GenerativeModel(
        modelName = "gemini-1.5-flash",
        apiKey = "YOUR_GEMINI_API_KEY" // Placeholder
    )

    override suspend fun generateSummary(sessions: List<Session>): String {
        if (sessions.isEmpty()) return "No activity tracked yet."

        val prompt = "Based on the following activity logs, give me a 2-sentence summary of my productivity and habits: " +
                sessions.joinToString("; ") { "Category: ${it.categoryId}, Duration: ${it.durationMs?.let { ms -> ms / 60000 } ?: 0} min" }

        return try {
            val response = generativeModel.generateContent(prompt)
            response.text ?: "Could not generate summary."
        } catch (e: Exception) {
            "Error: ${e.message}"
        }
    }

    override suspend fun suggestCategory(startTime: Long): String {
        // Simple heuristic for now, could be upgraded to full LLM prediction
        return "Work" // Placeholder prediction
    }
}
