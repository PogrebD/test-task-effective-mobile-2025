package com.pogreb.courses.data.converter

import com.pogreb.core.database.FavoriteCourseEntity
import com.pogreb.courses.domain.entity.Course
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