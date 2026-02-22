package com.pogreb.test_task_effective_mobile.feature.favorites.domain.repository

import com.pogreb.test_task_effective_mobile.feature.favorites.domain.entity.FavoriteCourse

interface FavoriteRepository {
    suspend fun getAllFavoriteCourses(): List<FavoriteCourse>
    suspend fun insertFavoriteCourse(favoriteCourse: FavoriteCourse)
    suspend fun deleteFavoriteCourse(favoriteCourse: FavoriteCourse)
}