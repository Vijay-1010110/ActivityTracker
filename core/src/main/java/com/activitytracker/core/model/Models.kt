package com.activitytracker.core.model

import kotlinx.serialization.Serializable

@Serializable
enum class SessionType {
    LIVE, MANUAL
}

@Serializable
data class Session(
    val id: String,
    val userId: String,
    val categoryId: String,
    val subcategoryId: String? = null,
    val startTs: Long,
    val endTs: Long? = null,
    val durationMs: Long? = null,
    val type: SessionType,
    val flags: Map<String, Boolean> = emptyMap(),
    val metadata: Map<String, String> = emptyMap(),
    val synced: Boolean = false,
    val deleted: Boolean = false,
    val updatedAt: Long
)

@Serializable
data class Category(
    val id: String,
    val name: String,
    val parentId: String? = null,
    val color: String? = null,
    val icon: String? = null
)
