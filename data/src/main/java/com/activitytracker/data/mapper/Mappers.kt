package com.activitytracker.data.mapper

import com.activitytracker.core.model.Session
import com.activitytracker.core.model.Category
import com.activitytracker.data.local.entity.SessionEntity
import com.activitytracker.data.local.entity.CategoryEntity
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

fun SessionEntity.toDomain(): Session {
    return Session(
        id = sessionId,
        userId = userId,
        categoryId = categoryId,
        subcategoryId = subcategoryId,
        startTs = startTs,
        endTs = endTs,
        durationMs = durationMs,
        type = type,
        flags = flagsJson?.let { Json.decodeFromString(it) } ?: emptyMap(),
        metadata = metadataJson?.let { Json.decodeFromString(it) } ?: emptyMap(),
        synced = synced,
        deleted = deleted,
        updatedAt = updatedAt
    )
}

fun Session.toEntity(): SessionEntity {
    return SessionEntity(
        sessionId = id,
        userId = userId,
        categoryId = categoryId,
        subcategoryId = subcategoryId,
        startTs = startTs,
        endTs = endTs,
        durationMs = durationMs,
        type = type,
        flagsJson = Json.encodeToString(flags),
        metadataJson = Json.encodeToString(metadata),
        synced = synced,
        deleted = deleted,
        updatedAt = updatedAt
    )
}

fun CategoryEntity.toDomain(): Category {
    return Category(
        id = categoryId,
        name = name,
        parentId = parentId,
        color = color,
        icon = icon
    )
}

fun Category.toEntity(): CategoryEntity {
    return CategoryEntity(
        categoryId = id,
        name = name,
        parentId = parentId,
        color = color,
        icon = icon
    )
}
