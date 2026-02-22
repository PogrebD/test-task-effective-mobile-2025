package com.pogreb.test_task_effective_mobile.core.database.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import com.pogreb.test_task_effective_mobile.core.database.FavoriteCourseEntity

@Dao
interface FavoriteCourseDao {
    @Query("SELECT * FROM favoriteCourses")
    suspend fun getFavoriteCourses(): List<FavoriteCourseEntity>

    @Insert
    suspend fun insertFavoriteCourse(favoriteCourse: FavoriteCourseEntity)

    @Delete
    suspend fun deleteFavoriteCourse(favoriteCourse: FavoriteCourseEntity)
}