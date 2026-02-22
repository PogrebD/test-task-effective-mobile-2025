package com.pogreb.test_task_effective_mobile.feature.favorites.data.datasource

import com.pogreb.test_task_effective_mobile.core.database.FavoriteCourseEntity
import com.pogreb.test_task_effective_mobile.core.database.dao.FavoriteCourseDao
import com.pogreb.test_task_effective_mobile.feature.favorites.domain.entity.FavoriteCourse
import javax.inject.Inject

class LocalFavoriteDataSource @Inject constructor(
    private val dao: FavoriteCourseDao,
) {
    suspend fun getFavoriteCourses(): List<FavoriteCourseEntity> =
        dao.getFavoriteCourses()

    suspend fun uploadFavoriteCourse(favoriteCourse: FavoriteCourseEntity) =
        dao.insertFavoriteCourse(favoriteCourse)

    suspend fun deleteFavoriteCourse(favoriteCourse: FavoriteCourseEntity) =
        dao.deleteFavoriteCourse(favoriteCourse)
}