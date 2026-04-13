package com.just.app.data.local

import androidx.room.TypeConverter
import java.time.LocalDate
import java.time.LocalTime

class Converters {
    @TypeConverter
    fun fromEpochDay(value: Long?): LocalDate? {
        return value?.let { LocalDate.ofEpochDay(it) }
    }

    @TypeConverter
    fun toEpochDay(date: LocalDate?): Long? {
        return date?.toEpochDay()
    }

    @TypeConverter
    fun fromMinuteOfDay(value: Int?): LocalTime? {
        return value?.let { LocalTime.ofSecondOfDay(it * 60L) }
    }

    @TypeConverter
    fun toMinuteOfDay(time: LocalTime?): Int? {
        return time?.let { it.hour * 60 + it.minute }
    }
}
