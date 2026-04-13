package com.just.app.data.repository

import com.just.app.data.model.Tag
import kotlinx.coroutines.flow.Flow

interface TagRepository {
    fun getAllTags(): Flow<List<Tag>>
    fun getTagById(id: String): Flow<Tag?>
    suspend fun saveTag(tag: Tag)
    suspend fun saveTags(tags: List<Tag>)
    suspend fun deleteTag(tag: Tag)
    suspend fun deleteTagById(id: String)
}
