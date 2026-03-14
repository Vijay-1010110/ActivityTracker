package com.activitytracker.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.activitytracker.core.model.SessionType

@Entity(tableName = "sessions")
data class SessionEntity(
    @PrimaryKey val sessionId: String,
    val userId: String,
    val categoryId: String,
    val subcategoryId: String?,
    val startTs: Long,
    val endTs: Long?,
    val durationMs: Long?,
    val type: SessionType,
    val flagsJson: String?,
    val metadataJson: String?,
    val synced: Boolean = false,
    val deleted: Boolean = false,
    val updatedAt: Long
)

@Entity(tableName = "categories")
data class CategoryEntity(
    @PrimaryKey val categoryId: String,
    val name: String,
    val parentId: String?,
    val color: String?,
    val icon: String?
)
