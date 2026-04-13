package com.just.app.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.just.app.data.entity.OutlineNodeEntity
import com.just.app.data.entity.TagEntity
import com.just.app.data.entity.TimeBlockEntity

@Database(
    entities = [
        TagEntity::class,
        OutlineNodeEntity::class,
        TimeBlockEntity::class
    ],
    version = 1,
    exportSchema = true
)
@TypeConverters(Converters::class)
abstract class JustDatabase : RoomDatabase() {
    abstract fun tagDao(): TagDao
    abstract fun outlineNodeDao(): OutlineNodeDao
    abstract fun timeBlockDao(): TimeBlockDao
}
