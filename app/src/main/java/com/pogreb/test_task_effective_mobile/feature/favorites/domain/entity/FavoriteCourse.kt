package com.pogreb.test_task_effective_mobile.feature.favorites.domain.entity

import kotlinx.serialization.Serializable

@Serializable
data class FavoriteCourse(
    val id: Long,
    val title: String,
    val text: String,
    val price: String,
    val rate: String,
    val startDate: String,
    val hasLike: Boolean,
    val publishDate: String,
)