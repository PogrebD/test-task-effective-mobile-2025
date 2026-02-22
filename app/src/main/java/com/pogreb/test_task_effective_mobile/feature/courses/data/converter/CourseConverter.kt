package com.pogreb.test_task_effective_mobile.feature.courses.data.converter

import com.pogreb.test_task_effective_mobile.core.database.FavoriteCourseEntity
import com.pogreb.test_task_effective_mobile.feature.courses.domain.entity.Course
import javax.inject.Inject

class CourseConverter @Inject constructor() {
    fun convertToFavoriteCourseEntity(course: Course): FavoriteCourseEntity =
        FavoriteCourseEntity(
            id = course.id,
            title = course.title,
            text = course.text,
            price = course.price,
            rate = course.rate,
            startDate = course.startDate,
            hasLike = course.hasLike,
            publishDate = course.publishDate,
        )
}