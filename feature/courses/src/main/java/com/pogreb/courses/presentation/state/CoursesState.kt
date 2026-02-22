package com.pogreb.courses.presentation.state

import com.pogreb.courses.domain.entity.Course

interface CoursesState {
    data object Initialize : CoursesState

    data object Loading : CoursesState

    data class Content(
        val courses: List<Course>,
        val searchQuery: String,
    ) : CoursesState

    data class Error(val reason: String) : CoursesState
}