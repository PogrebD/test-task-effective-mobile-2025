package com.pogreb.courses.data.datasource

import com.pogreb.courses.domain.entity.Course
import javax.inject.Inject

class RemoteCoursesDataSource @Inject constructor(
    private val api: CoursesApi,
) {
    suspend fun getAllCourses(): List<Course> =
        api.getAllCourses().courses
}