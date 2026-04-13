package com.just.app.data.entity

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "time_blocks",
    indices = [
        Index(value = ["date"]),
        Index(value = ["tagId"]),
        Index(value = ["linkedOutlineId"])
    ]
)
data class TimeBlockEntity(
    @PrimaryKey
    val id: String,
    val title: String,
    val date: Long,           // epochDay
    val startTime: Int,       // minuteOfDay
    val endTime: Int,         // minuteOfDay
    val tagId: String?,
    val linkedOutlineId: String?
)
