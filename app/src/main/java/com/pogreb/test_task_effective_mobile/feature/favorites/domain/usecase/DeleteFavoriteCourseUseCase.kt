package com.pogreb.test_task_effective_mobile.feature.favorites.domain.usecase

import com.pogreb.test_task_effective_mobile.feature.courses.domain.entity.Course
import com.pogreb.test_task_effective_mobile.feature.courses.domain.repository.CoursesRepository
import com.pogreb.test_task_effective_mobile.feature.favorites.domain.entity.FavoriteCourse
import com.pogreb.test_task_effective_mobile.feature.favorites.domain.repository.FavoriteRepository
import javax.inject.Inject

class DeleteFavoriteCourseUseCase @Inject constructor(
    private val repository: FavoriteRepository
) : suspend (FavoriteCourse) -> Unit by repository::deleteFavoriteCourse