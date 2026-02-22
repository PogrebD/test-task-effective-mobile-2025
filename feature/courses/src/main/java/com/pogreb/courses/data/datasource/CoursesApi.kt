package com.pogreb.courses.data.datasource

import com.pogreb.courses.data.model.CoursesResponse
import retrofit2.http.GET

interface CoursesApi {
    @GET("u/0/uc?id=15arTK7XT2b7Yv4BJsmDctA4Hg-BbS8-q&export=download")
    suspend fun getAllCourses(): CoursesResponse
}