package com.pogreb.test_task_effective_mobile.feature.favorites.domain.usecase

import com.pogreb.test_task_effective_mobile.feature.favorites.domain.entity.FavoriteCourse
import com.pogreb.test_task_effective_mobile.feature.favorites.domain.repository.FavoriteRepository
import javax.inject.Inject

class GetFavoriteCourseUseCase @Inject constructor(
    private val repository: FavoriteRepository
) : suspend () -> List<FavoriteCourse> by repository::getAllFavoriteCourses