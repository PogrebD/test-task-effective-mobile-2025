package com.pogreb.test_task_effective_mobile.feature.courses.domain.repository

import com.pogreb.test_task_effective_mobile.feature.courses.domain.entity.Course

interface CoursesRepository {
    suspend fun getAllCourses(): List<Course>
    suspend fun insertFavoriteCourse(favoriteCourse: Course)
    suspend fun deleteFavoriteCourse(favoriteCourse: Course)
}