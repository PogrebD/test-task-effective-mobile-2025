package com.pogreb.courses.domain.usecase

import com.pogreb.courses.domain.entity.Course
import com.pogreb.courses.domain.repository.CoursesRepository
import javax.inject.Inject

class GetCoursesUseCase @Inject constructor(
    private val repository: CoursesRepository
) : suspend () -> List<Course> by repository::getAllCourses