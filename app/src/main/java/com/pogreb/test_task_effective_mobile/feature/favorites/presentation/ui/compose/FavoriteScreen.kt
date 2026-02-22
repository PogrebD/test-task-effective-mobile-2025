package com.pogreb.test_task_effective_mobile.feature.favorites.presentation.ui.compose

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import com.pogreb.test_task_effective_mobile.feature.courses.presentation.state.CoursesState
import com.pogreb.test_task_effective_mobile.feature.favorites.presentation.state.FavoriteState
import com.pogreb.test_task_effective_mobile.feature.favorites.presentation.viewmodel.FavoriteViewModel
import com.pogreb.test_task_effective_mobile.shared.component.ErrorMassage
import com.pogreb.test_task_effective_mobile.shared.component.FullScreenProgressIndicator

@Composable
internal fun FavoriteScreen(
    viewModel: FavoriteViewModel,
) {
    val state by viewModel.state.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.initialize()
    }

    Scaffold { paddingValues ->
        when (val currentState = state) {
            is FavoriteState.Initialize -> {}

            is FavoriteState.Content ->
                FavoriteContent(
                    modifier = Modifier
                        .padding(paddingValues),
                    courses = currentState.courses,
                    onFavoriteClick = { viewModel.updateFavorites(it) },
                )

            is FavoriteState.Loading ->
                FullScreenProgressIndicator()

            is FavoriteState.Error -> ErrorMassage(
                message = "Какие-то неполадки. Увы",
                onRetry = viewModel::initialize
            )
        }
    }
}