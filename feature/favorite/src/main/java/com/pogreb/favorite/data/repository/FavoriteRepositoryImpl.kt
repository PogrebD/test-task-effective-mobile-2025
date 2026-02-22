package com.pogreb.favorite.data.repository

import com.pogreb.favorite.data.converter.FavoriteCourseConverter
import com.pogreb.favorite.data.datasource.LocalFavoriteDataSource
import com.pogreb.favorite.domain.entity.FavoriteCourse
import com.pogreb.favorite.domain.repository.FavoriteRepository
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