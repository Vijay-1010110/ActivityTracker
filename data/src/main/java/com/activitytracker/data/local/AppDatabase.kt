package com.activitytracker.data.local

import androidx.room.*
import com.activitytracker.data.local.converter.RoomConverters
import com.activitytracker.data.local.dao.SessionDao
import com.activitytracker.data.local.dao.CategoryDao
import com.activitytracker.data.local.entity.SessionEntity
import com.activitytracker.data.local.entity.CategoryEntity

@Database(entities = [SessionEntity::class, CategoryEntity::class], version = 1)
@TypeConverters(RoomConverters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun sessionDao(): SessionDao
    abstract fun categoryDao(): CategoryDao

    companion object {
        const val DATABASE_NAME = "activity_tracker.db"
    }
}
