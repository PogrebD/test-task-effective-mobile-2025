package com.pogreb.favorite.presentation.ui.compose

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.pogreb.design.R
import com.pogreb.design.component.ErrorMassage
import com.pogreb.design.component.FullScreenProgressIndicator
import com.pogreb.favorite.presentation.state.FavoriteState
import com.pogreb.favorite.presentation.viewmodel.FavoriteViewModel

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
                message = stringResource(R.string.error_massage),
                onRetry = viewModel::initialize,
            )
        }
    }
}