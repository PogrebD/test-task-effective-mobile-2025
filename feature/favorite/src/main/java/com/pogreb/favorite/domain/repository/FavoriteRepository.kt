package com.pogreb.favorite.domain.repository

import com.pogreb.favorite.domain.entity.FavoriteCourse

interface FavoriteRepository {
    suspend fun getAllFavoriteCourses(): List<FavoriteCourse>
    suspend fun insertFavoriteCourse(favoriteCourse: FavoriteCourse)
    suspend fun deleteFavoriteCourse(favoriteCourse: FavoriteCourse)
}