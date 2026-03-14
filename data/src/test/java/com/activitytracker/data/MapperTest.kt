package com.activitytracker.data

import com.activitytracker.core.model.Session
import com.activitytracker.core.model.SessionType
import com.activitytracker.data.local.entity.SessionEntity
import com.activitytracker.data.mapper.toDomain
import com.activitytracker.data.mapper.toEntity
import org.junit.Assert.assertEquals
import org.junit.Test

class MapperTest {

    @Test
    fun session_toEntity_andBack_isConsistent() {
        val original = Session(
            id = "test_1",
            userId = "user_1",
            categoryId = "Work",
            startTs = 1000L,
            endTs = 2000L,
            durationMs = 1000L,
            type = SessionType.LIVE,
            updatedAt = 1500L
        )

        val entity = original.toEntity()
        val backToDomain = entity.toDomain()

        assertEquals(original.id, backToDomain.id)
        assertEquals(original.userId, backToDomain.userId)
        assertEquals(original.categoryId, backToDomain.categoryId)
        assertEquals(original.type, backToDomain.type)
        assertEquals(original.startTs, backToDomain.startTs)
    }
}
