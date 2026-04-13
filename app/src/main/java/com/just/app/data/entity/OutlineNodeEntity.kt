package com.just.app.data.entity

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "outline_nodes",
    indices = [
        Index(value = ["parentId"]),
        Index(value = ["date"]),
        Index(value = ["sortOrder"])
    ]
)
data class OutlineNodeEntity(
    @PrimaryKey
    val id: String,
    val title: String,
    val parentId: String?,
    val level: Int,
    val sortOrder: Int,
    val isChecked: Boolean,
    val date: Long,       // epochDay
    val createdAt: Long
)
