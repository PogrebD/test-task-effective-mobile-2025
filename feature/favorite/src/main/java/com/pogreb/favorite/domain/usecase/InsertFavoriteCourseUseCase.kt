package com.pogreb.favorite.domain.usecase

import com.pogreb.favorite.domain.entity.FavoriteCourse
import com.pogreb.favorite.domain.repository.FavoriteRepository
import javax.inject.Inject

class InsertFavoriteCourseUseCase @Inject constructor(
    private val repository: FavoriteRepository
) : suspend (FavoriteCourse) -> Unit by repository::insertFavoriteCourse