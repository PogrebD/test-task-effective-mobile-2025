package com.pogreb.test_task_effective_mobile.feature.favorites.data.converter

import com.pogreb.test_task_effective_mobile.core.database.FavoriteCourseEntity
import com.pogreb.test_task_effective_mobile.feature.favorites.domain.entity.FavoriteCourse
import javax.inject.Inject

class FavoriteCourseConverter @Inject constructor() {
    fun convertToFavoriteCourseEntity(favoriteCourse: FavoriteCourse): FavoriteCourseEntity =
        FavoriteCourseEntity(
            id = favoriteCourse.id,
            title = favoriteCourse.title,
            text = favoriteCourse.text,
            price = favoriteCourse.price,
            rate = favoriteCourse.rate,
            startDate = favoriteCourse.startDate,
            hasLike = favoriteCourse.hasLike,
            publishDate = favoriteCourse.publishDate,
        )

    fun convertFromFavoriteCourseEntity(entity: FavoriteCourseEntity): FavoriteCourse =
        FavoriteCourse(
            id = entity.id,
            title = entity.title,
            text = entity.text,
            price = entity.price,
            rate = entity.rate,
            startDate = entity.startDate,
            hasLike = entity.hasLike,
            publishDate = entity.publishDate,
        )
}