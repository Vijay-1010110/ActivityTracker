package com.activitytracker.data.repository

import com.activitytracker.core.model.Session
import com.activitytracker.data.local.dao.SessionDao
import com.activitytracker.data.mapper.toDomain
import com.activitytracker.data.mapper.toEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

interface SessionRepository {
    fun observeAll(): Flow<List<Session>>
    suspend fun getById(id: String): Session?
    suspend fun upsert(session: Session)
    suspend fun softDelete(id: String, timestamp: Long)
    suspend fun getPendingSync(): List<Session>
}

@Singleton
class LocalSessionRepository @Inject constructor(
    private val sessionDao: SessionDao
) : SessionRepository {
    override fun observeAll(): Flow<List<Session>> {
        return sessionDao.observeAll().map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override suspend fun getById(id: String): Session? {
        return sessionDao.getById(id)?.toDomain()
    }

    override suspend fun upsert(session: Session) {
        sessionDao.upsert(session.toEntity())
    }

    override suspend fun softDelete(id: String, timestamp: Long) {
        sessionDao.softDelete(id, timestamp)
    }

    override suspend fun getPendingSync(): List<Session> {
        return sessionDao.getPendingSync().map { it.toDomain() }
    }
}
