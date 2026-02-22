package com.pogreb.test_task_effective_mobile.feature.courses.domain.entity

import kotlinx.serialization.Serializable

@Serializable
data class Course(
    val id: Long,
    val title: String,
    val text: String,
    val price: String,
    val rate: String,
    val startDate: String,
    val hasLike: Boolean,
    val publishDate: String,
)