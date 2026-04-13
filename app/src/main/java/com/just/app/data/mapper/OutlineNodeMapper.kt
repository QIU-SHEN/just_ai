package com.just.app.data.mapper

import com.just.app.data.entity.OutlineNodeEntity
import com.just.app.data.model.OutlineNode
import java.time.LocalDate

object OutlineNodeMapper {
    fun toModel(entity: OutlineNodeEntity): OutlineNode = OutlineNode(
        id = entity.id,
        title = entity.title,
        parentId = entity.parentId,
        level = entity.level,
        sortOrder = entity.sortOrder,
        isChecked = entity.isChecked,
        date = LocalDate.ofEpochDay(entity.date),
        createdAt = entity.createdAt
    )

    fun toEntity(model: OutlineNode): OutlineNodeEntity = OutlineNodeEntity(
        id = model.id,
        title = model.title,
        parentId = model.parentId,
        level = model.level,
        sortOrder = model.sortOrder,
        isChecked = model.isChecked,
        date = model.date.toEpochDay(),
        createdAt = model.createdAt
    )

    fun toModelList(entities: List<OutlineNodeEntity>): List<OutlineNode> = entities.map { toModel(it) }
    fun toEntityList(models: List<OutlineNode>): List<OutlineNodeEntity> = models.map { toEntity(it) }
}
