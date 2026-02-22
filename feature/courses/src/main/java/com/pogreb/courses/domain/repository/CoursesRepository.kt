package com.pogreb.courses.domain.repository

import com.pogreb.courses.domain.entity.Course

interface CoursesRepository {
    suspend fun getAllCourses(): List<Course>
    suspend fun insertFavoriteCourse(favoriteCourse: Course)
    suspend fun deleteFavoriteCourse(favoriteCourse: Course)
}