package com.just.app.data.mapper

import com.just.app.data.entity.TagEntity
import com.just.app.data.model.Tag

object TagMapper {
    fun toModel(entity: TagEntity): Tag = Tag(
        id = entity.id,
        name = entity.name,
        colorHex = entity.colorHex
    )

    fun toEntity(model: Tag): TagEntity = TagEntity(
        id = model.id,
        name = model.name,
        colorHex = model.colorHex
    )

    fun toModelList(entities: List<TagEntity>): List<Tag> = entities.map { toModel(it) }
    fun toEntityList(models: List<Tag>): List<TagEntity> = models.map { toEntity(it) }
}
