package com.pogreb.test_task_effective_mobile.feature.courses.data.datasource

import com.pogreb.test_task_effective_mobile.feature.courses.domain.entity.Course
import javax.inject.Inject

class RemoteCoursesDataSource  @Inject constructor(
    private val api: CoursesApi,
) {
    suspend fun getAllCourses(): List<Course> =
        api.getAllCourses().courses
}