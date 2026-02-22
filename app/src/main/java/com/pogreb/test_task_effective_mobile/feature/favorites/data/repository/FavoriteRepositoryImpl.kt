package com.pogreb.test_task_effective_mobile.feature.favorites.data.repository

import com.pogreb.test_task_effective_mobile.feature.favorites.data.converter.FavoriteCourseConverter
import com.pogreb.test_task_effective_mobile.feature.favorites.data.datasource.LocalFavoriteDataSource
import com.pogreb.test_task_effective_mobile.feature.favorites.domain.entity.FavoriteCourse
import com.pogreb.test_task_effective_mobile.feature.favorites.domain.repository.FavoriteRepository
import javax.inject.Inject

class FavoriteRepositoryImpl @Inject constructor(
    private val localDataSource: LocalFavoriteDataSource,
    private val favoriteCourseConverter: FavoriteCourseConverter,
) : FavoriteRepository {
    override suspend fun getAllFavoriteCourses(): List<FavoriteCourse> =
        localDataSource.getFavoriteCourses()
            .map { favoriteCourseConverter.convertFromFavoriteCourseEntity(it) }

    override suspend fun insertFavoriteCourse(favoriteCourse: FavoriteCourse) {
        localDataSource.uploadFavoriteCourse(
            favoriteCourseConverter.convertToFavoriteCourseEntity(favoriteCourse)
        )
    }

    override suspend fun deleteFavoriteCourse(favoriteCourse: FavoriteCourse) {
        localDataSource.deleteFavoriteCourse(
            favoriteCourseConverter.convertToFavoriteCourseEntity(favoriteCourse)
        )
    }
}