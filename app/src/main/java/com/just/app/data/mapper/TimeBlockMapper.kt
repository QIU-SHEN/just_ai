package com.just.app.data.mapper

import com.just.app.data.entity.TimeBlockEntity
import com.just.app.data.model.TimeBlock
import java.time.LocalDate
import java.time.LocalTime

object TimeBlockMapper {
    fun toModel(entity: TimeBlockEntity): TimeBlock = TimeBlock(
        id = entity.id,
        title = entity.title,
        date = LocalDate.ofEpochDay(entity.date),
        startTime = LocalTime.ofSecondOfDay(entity.startTime * 60L),
        endTime = LocalTime.ofSecondOfDay(entity.endTime * 60L),
        tagId = entity.tagId,
        linkedOutlineId = entity.linkedOutlineId
    )

    fun toEntity(model: TimeBlock): TimeBlockEntity = TimeBlockEntity(
        id = model.id,
        title = model.title,
        date = model.date.toEpochDay(),
        startTime = model.startTime.hour * 60 + model.startTime.minute,
        endTime = model.endTime.hour * 60 + model.endTime.minute,
        tagId = model.tagId,
        linkedOutlineId = model.linkedOutlineId
    )

    fun toModelList(entities: List<TimeBlockEntity>): List<TimeBlock> = entities.map { toModel(it) }
    fun toEntityList(models: List<TimeBlock>): List<TimeBlockEntity> = models.map { toEntity(it) }
}
