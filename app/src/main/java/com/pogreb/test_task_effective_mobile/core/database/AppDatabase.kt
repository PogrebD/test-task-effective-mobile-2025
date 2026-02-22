package com.pogreb.test_task_effective_mobile.core.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.pogreb.test_task_effective_mobile.core.database.dao.CourseDao
import com.pogreb.test_task_effective_mobile.core.database.dao.FavoriteCourseDao

@Database(
    entities = [FavoriteCourseEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun favoriteCourseDao(): FavoriteCourseDao
    abstract fun courseDao(): CourseDao
}