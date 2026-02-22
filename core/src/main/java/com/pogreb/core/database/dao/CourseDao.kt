package com.pogreb.core.database.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import com.pogreb.core.database.FavoriteCourseEntity

@Dao
interface CourseDao {
    @Insert
    suspend fun insertFavoriteCourse(favoriteCourse: FavoriteCourseEntity)

    @Delete
    suspend fun deleteFavoriteCourse(course: FavoriteCourseEntity)
}