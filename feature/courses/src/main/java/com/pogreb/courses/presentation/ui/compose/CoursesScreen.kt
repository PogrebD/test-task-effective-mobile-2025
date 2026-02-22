package com.pogreb.courses.presentation.ui.compose

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.pogreb.courses.presentation.state.CoursesState
import com.pogreb.courses.presentation.viewmodel.CoursesViewModel
import com.pogreb.design.R
import com.pogreb.design.component.ErrorMassage
import com.pogreb.design.component.FullScreenProgressIndicator

@RequiresApi(Build.VERSION_CODES.O)
@Composable
internal fun CoursesScreen(
    viewModel: CoursesViewModel,
) {
    val state by viewModel.state.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.initialize()
    }

    Scaffold { paddingValues ->
        when (val currentState = state) {
            is CoursesState.Initialize -> {}

            is CoursesState.Content ->
                CoursesContent(
                    modifier = Modifier
                        .padding(paddingValues),
                    searchQuery = currentState.searchQuery,
                    courses = currentState.courses,
                    onSearchQueryChange = { viewModel.updateSearchQuery(it) },
                    onFavoriteClick = { viewModel.updateFavorites(it) },
                    onSortClick = { viewModel.sortByDate() },
                )

            is CoursesState.Loading ->
                FullScreenProgressIndicator()

            is CoursesState.Error -> ErrorMassage(
                message = stringResource(R.string.error_massage),
                onRetry = viewModel::initialize,
            )
        }
    }
}