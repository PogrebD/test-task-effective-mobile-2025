package com.pogreb.courses.data.repository

import com.pogreb.courses.data.converter.CourseConverter
import com.pogreb.courses.data.datasource.LocalCourseDataSource
import com.pogreb.courses.data.datasource.RemoteCoursesDataSource
import com.pogreb.courses.domain.entity.Course
import com.pogreb.courses.domain.repository.CoursesRepository
import javax.inject.Inject

class CoursesRepositoryImpl @Inject constructor(
    private val remoteDataSource: RemoteCoursesDataSource,
    private val localCourseDataSource: LocalCourseDataSource,
    private val courseConverter: CourseConverter,
) : CoursesRepository {
    override suspend fun getAllCourses(): List<Course> =
        remoteDataSource.getAllCourses()

    override suspend fun insertFavoriteCourse(favoriteCourse: Course) =
        localCourseDataSource.insertFavoriteCourse(
            courseConverter.convertToFavoriteCourseEntity(
                favoriteCourse
            )
        )

    override suspend fun deleteFavoriteCourse(favoriteCourse: Course) =
        localCourseDataSource.deleteFavoriteCourse(
            courseConverter.convertToFavoriteCourseEntity(
                favoriteCourse
            )
        )
}