package com.pogreb.test_task_effective_mobile.feature.courses.presentation.viewmodel

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.pogreb.test_task_effective_mobile.feature.courses.domain.usecase.DeleteFavoriteCourseUseCase
import com.pogreb.test_task_effective_mobile.feature.courses.domain.usecase.GetCoursesUseCase
import com.pogreb.test_task_effective_mobile.feature.courses.domain.usecase.InsertFavoriteCourseUseCase
import com.pogreb.test_task_effective_mobile.feature.courses.presentation.state.CoursesState
import com.pogreb.test_task_effective_mobile.feature.favorites.presentation.state.FavoriteState
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.time.LocalDate
import javax.inject.Inject

class CoursesViewModel @Inject constructor(
    private val getCoursesUseCase: GetCoursesUseCase,
    private val insertFavoriteCourseUseCase: InsertFavoriteCourseUseCase,
    private val deleteFavoriteCourseUseCase: DeleteFavoriteCourseUseCase,
) : ViewModel() {
    private val _state = MutableStateFlow<CoursesState>(CoursesState.Initialize)
    val state: StateFlow<CoursesState> = _state.asStateFlow()

    private val jobs = mutableMapOf<Long, Job>()

    fun initialize() {
        if (_state.value is CoursesState.Content) return

        _state.update { CoursesState.Loading }
        viewModelScope.launch {
            try {
                val courses = getCoursesUseCase()

                _state.update {
                    CoursesState.Content(
                        courses = courses,
                        searchQuery = "",
                    )
                }
            } catch (e: Exception) {
                _state.value = CoursesState.Error(e.message.orEmpty())
            }
        }
    }

    fun updateSearchQuery(searchQuery: String) {
        _state.update { currentState ->
            if (currentState is CoursesState.Content) {
                currentState.copy(
                    searchQuery = searchQuery
                )
            } else currentState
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
            if (state is CoursesState.Content) {
                val updatedCourses = state.courses.map { course ->
                    if (course.id == id) course.copy(hasLike = !course.hasLike) else course
                }
                state.copy(courses = updatedCourses)
            } else state
        }
    }

    private suspend fun saveLikeToDatabase(id: Long) {
        try {
            val currentState = _state.value
            if (currentState is CoursesState.Content) {
                val course = currentState.courses.find { it.id == id } ?: return
                if (course.hasLike) {
                    insertFavoriteCourseUseCase(course)
                } else {
                    deleteFavoriteCourseUseCase(course)
                }
            }
        } catch (e: Exception) {
            _state.value = CoursesState.Error(e.message.orEmpty())
        } finally {
            jobs.remove(id)
        }
    }

    @RequiresApi(Build.VERSION_CODES.O)
    fun sortByDate() {
        _state.update { state ->
            if (state is CoursesState.Content) {
                val sortedCourses = state.courses.sortedByDescending { course ->
                    LocalDate.parse(course.publishDate)
                }
                state.copy(courses = sortedCourses)
            } else state
        }
    }
}