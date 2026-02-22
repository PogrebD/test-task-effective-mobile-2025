package com.pogreb.test_task_effective_mobile.feature.favorites.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.pogreb.test_task_effective_mobile.feature.courses.domain.usecase.GetCoursesUseCase
import com.pogreb.test_task_effective_mobile.feature.courses.presentation.state.CoursesState
import com.pogreb.test_task_effective_mobile.feature.favorites.domain.usecase.DeleteFavoriteCourseUseCase
import com.pogreb.test_task_effective_mobile.feature.favorites.domain.usecase.GetFavoriteCourseUseCase
import com.pogreb.test_task_effective_mobile.feature.favorites.domain.usecase.InsertFavoriteCourseUseCase
import com.pogreb.test_task_effective_mobile.feature.favorites.presentation.state.FavoriteState
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

class FavoriteViewModel @Inject constructor(
    private val getFavoriteCourseUseCase: GetFavoriteCourseUseCase,
    private val insertFavoriteCourseUseCase: InsertFavoriteCourseUseCase,
    private val deleteFavoriteCourseUseCase: DeleteFavoriteCourseUseCase,
) : ViewModel() {
    private val _state = MutableStateFlow<FavoriteState>(FavoriteState.Initialize)
    val state: StateFlow<FavoriteState> = _state.asStateFlow()

    private val jobs = mutableMapOf<Long, Job>()

    fun initialize() {
        if (_state.value is FavoriteState.Content) return

        _state.update { FavoriteState.Loading }
        viewModelScope.launch {
            try {
                val courses = getFavoriteCourseUseCase()

                _state.update {
                    FavoriteState.Content(
                        courses = courses,
                    )
                }
            } catch (e: Exception) {
                _state.value = FavoriteState.Error(e.message.orEmpty())
            }
        }
    }

    fun updateFavorites(id: Long) {
        updateStateLike(id)

        jobs[id]?.cancel()

        jobs[id] = viewModelScope.launch {
            delay(500)

            saveLikeToDatabase(id)
        }
    }

    private fun updateStateLike(id: Long) {
        _state.update { state ->
            if (state is FavoriteState.Content) {
                val updatedCourses = state.courses.map { course ->
                    if (course.id == id) course.copy(hasLike = !course.hasLike) else course
                }
                state.copy(courses = updatedCourses)
            } else state
        }
    }

    private suspend fun saveLikeToDatabase(id: Long){
        try {
            val currentState = _state.value
            if (currentState is FavoriteState.Content) {
                val course = currentState.courses.find { it.id == id } ?: return
                if (course.hasLike) {
                    insertFavoriteCourseUseCase(course)
                } else {
                    deleteFavoriteCourseUseCase(course)
                }
            }
        } catch (e: Exception) {
            _state.value = FavoriteState.Error(e.message.orEmpty())
        } finally {
            jobs.remove(id)
        }
    }
}