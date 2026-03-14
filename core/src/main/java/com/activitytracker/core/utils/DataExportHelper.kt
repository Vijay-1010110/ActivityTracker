package com.activitytracker.core.utils

import android.content.Context
import com.activitytracker.core.model.Session
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import java.io.File

object DataExportHelper {

    fun exportSessionsToJson(context: Context, sessions: List<Session>): File? {
        return try {
            val json = Json.encodeToString(sessions)
            val file = File(context.cacheDir, "sessions_export_${System.currentTimeMillis()}.json")
            file.writeText(json)
            file
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    fun exportSessionsToCsv(context: Context, sessions: List<Session>): File? {
        return try {
            val header = "id,userId,categoryId,startTs,endTs,durationMs,type,synced\n"
            val rows = sessions.joinToString("\n") { session ->
                "${session.id},${session.userId},${session.categoryId},${session.startTs},${session.endTs},${session.durationMs},${session.type},${session.synced}"
            }
            val content = header + rows
            val file = File(context.cacheDir, "sessions_export_${System.currentTimeMillis()}.csv")
            file.writeText(content)
            file
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }
}
