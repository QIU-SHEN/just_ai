package com.just.app.core.util

import java.time.LocalTime
import java.time.format.DateTimeFormatter

object TimeFormat {
    private val formatter = DateTimeFormatter.ofPattern("HH:mm")

    fun format(localTime: LocalTime): String = localTime.format(formatter)

    fun parse(timeString: String): LocalTime = LocalTime.parse(timeString, formatter)
}
