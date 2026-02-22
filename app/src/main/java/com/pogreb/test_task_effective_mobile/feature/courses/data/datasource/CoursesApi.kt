package com.pogreb.test_task_effective_mobile.feature.courses.data.datasource

import com.pogreb.test_task_effective_mobile.feature.courses.data.model.CoursesResponse
import com.pogreb.test_task_effective_mobile.feature.courses.domain.entity.Course
import retrofit2.http.GET

interface CoursesApi {
    @GET("u/0/uc?id=15arTK7XT2b7Yv4BJsmDctA4Hg-BbS8-q&export=download")
    suspend fun getAllCourses(): CoursesResponse

}