package com.pogreb.test_task_effective_mobile.feature.courses.domain.usecase

import com.pogreb.test_task_effective_mobile.feature.courses.domain.entity.Course
import com.pogreb.test_task_effective_mobile.feature.courses.domain.repository.CoursesRepository
import javax.inject.Inject

class DeleteFavoriteCourseUseCase @Inject constructor(
    private val repository: CoursesRepository
) : suspend (Course) -> Unit by repository::deleteFavoriteCourse