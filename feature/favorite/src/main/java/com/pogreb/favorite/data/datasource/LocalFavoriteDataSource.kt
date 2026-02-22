package com.pogreb.favorite.data.datasource

import com.pogreb.core.database.FavoriteCourseEntity
import com.pogreb.core.database.dao.FavoriteCourseDao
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