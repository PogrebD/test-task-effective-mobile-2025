package com.pogreb.favorite.presentation.state

import com.pogreb.favorite.domain.entity.FavoriteCourse

interface FavoriteState {
    data object Initialize : FavoriteState

    data object Loading : FavoriteState

    data class Content(
        val courses: List<FavoriteCourse>,
    ) : FavoriteState

    data class Error(val reason: String) : FavoriteState
}