package com.pogreb.test_task_effective_mobile.feature.courses.data.datasource

import com.pogreb.test_task_effective_mobile.core.database.FavoriteCourseEntity
import com.pogreb.test_task_effective_mobile.core.database.dao.CourseDao
import javax.inject.Inject

class LocalCourseDataSource @Inject constructor(
    private val dao: CourseDao,
) {
    suspend fun insertFavoriteCourse(favoriteCourse: FavoriteCourseEntity) =
        dao.insertFavoriteCourse(favoriteCourse)

    suspend fun deleteFavoriteCourse(favoriteCourse: FavoriteCourseEntity) =
        dao.deleteFavoriteCourse(favoriteCourse)
}