package com.pogreb.courses.data.model

import com.pogreb.courses.domain.entity.Course
import kotlinx.serialization.Serializable

@Serializable
data class CoursesResponse(
    val courses: List<Course>
)