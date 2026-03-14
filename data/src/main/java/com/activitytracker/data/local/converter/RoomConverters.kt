package com.activitytracker.data.local.converter

import androidx.room.TypeConverter
import com.activitytracker.core.model.SessionType

class RoomConverters {
    @TypeConverter
    fun fromSessionType(value: SessionType): String = value.name

    @TypeConverter
    fun toSessionType(value: String): SessionType = SessionType.valueOf(value)
}
