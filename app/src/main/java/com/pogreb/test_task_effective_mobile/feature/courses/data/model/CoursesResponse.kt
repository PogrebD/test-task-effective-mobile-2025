package com.pogreb.test_task_effective_mobile.feature.courses.data.model

import com.pogreb.test_task_effective_mobile.feature.courses.domain.entity.Course
import kotlinx.serialization.Serializable

@Serializable
data class CoursesResponse(
    val courses: List<Course>
)