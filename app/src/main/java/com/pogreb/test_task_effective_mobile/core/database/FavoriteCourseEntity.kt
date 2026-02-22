package com.pogreb.test_task_effective_mobile.core.database

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "favoriteCourses")
data class FavoriteCourseEntity(
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id")
    val id: Long,
    @ColumnInfo(name = "title")
    val title: String,
    @ColumnInfo(name = "text")
    val text: String,
    @ColumnInfo(name = "price")
    val price: String,
    @ColumnInfo(name = "rate")
    val rate: String,
    @ColumnInfo(name = "startDate")
    val startDate: String,
    @ColumnInfo(name = "hasLike")
    val hasLike: Boolean,
    @ColumnInfo(name = "publishDate")
    val publishDate: String,
)
