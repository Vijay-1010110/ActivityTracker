package com.activitytracker.domain.usecase

import com.activitytracker.core.model.Session
import com.activitytracker.core.model.SessionType
import com.activitytracker.data.repository.SessionRepository
import java.util.UUID
import javax.inject.Inject

class StartSessionUseCase @Inject constructor(
    private val repository: SessionRepository
) {
    suspend operator fun invoke(
        userId: String,
        categoryId: String,
        subcategoryId: String? = null,
        type: SessionType = SessionType.LIVE,
        flags: Map<String, Boolean> = emptyMap(),
        metadata: Map<String, String> = emptyMap()
    ): Session {
        val session = Session(
            id = UUID.randomUUID().toString(),
            userId = userId,
            categoryId = categoryId,
            subcategoryId = subcategoryId,
            startTs = System.currentTimeMillis(),
            type = type,
            flags = flags,
            metadata = metadata,
            updatedAt = System.currentTimeMillis()
        )
        repository.upsert(session)
        return session
    }
}

class StopSessionUseCase @Inject constructor(
    private val repository: SessionRepository
) {
    suspend operator fun invoke(sessionId: String): Session? {
        val session = repository.getById(sessionId) ?: return null
        val now = System.currentTimeMillis()
        val updatedSession = session.copy(
            endTs = now,
            durationMs = now - session.startTs,
            updatedAt = now
        )
        repository.upsert(updatedSession)
        return updatedSession
    }
}
