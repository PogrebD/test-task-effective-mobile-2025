package com.pogreb.test_task_effective_mobile.feature.favorites.presentation.state

import com.pogreb.test_task_effective_mobile.feature.courses.domain.entity.Course
import com.pogreb.test_task_effective_mobile.feature.favorites.domain.entity.FavoriteCourse

interface FavoriteState {
    data object Initialize : FavoriteState

    data object Loading : FavoriteState

    data class Content(
        val courses: List<FavoriteCourse>,
    ) : FavoriteState

    data class Error(val reason: String) : FavoriteState
}