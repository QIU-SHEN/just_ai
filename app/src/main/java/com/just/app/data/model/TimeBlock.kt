package com.just.app.data.model

import java.time.LocalDate
import java.time.LocalTime

data class TimeBlock(
    val id: String,
    val title: String,
    val date: LocalDate,
    val startTime: LocalTime,
    val endTime: LocalTime,
    val tagId: String?,
    val linkedOutlineId: String?
)
