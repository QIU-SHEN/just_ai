package com.just.app.data.model

import java.time.LocalDate

data class OutlineNode(
    val id: String,
    val title: String,
    val parentId: String?,    // null = root node
    val level: Int,           // 0=day, 1=topic, 2=item
    val sortOrder: Int,
    val isChecked: Boolean,
    val date: LocalDate,
    val createdAt: Long
)
