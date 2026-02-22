package com.pogreb.courses.domain.usecase

import com.pogreb.courses.domain.entity.Course
import com.pogreb.courses.domain.repository.CoursesRepository
import javax.inject.Inject

class InsertFavoriteCourseUseCase @Inject constructor(
    private val repository: CoursesRepository
) : suspend (Course) -> Unit by repository::insertFavoriteCourse