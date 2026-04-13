package com.just.app.data.repository

import com.just.app.data.local.TagDao
import com.just.app.data.mapper.TagMapper
import com.just.app.data.model.Tag
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class TagRepositoryImpl @Inject constructor(
    private val tagDao: TagDao
) : TagRepository {

    override fun getAllTags(): Flow<List<Tag>> {
        return tagDao.getAll().map { TagMapper.toModelList(it) }
    }

    override fun getTagById(id: String): Flow<Tag?> {
        return tagDao.getById(id).map { it?.let { TagMapper.toModel(it) } }
    }

    override suspend fun saveTag(tag: Tag) {
        withContext(Dispatchers.IO) {
            tagDao.insert(TagMapper.toEntity(tag))
        }
    }

    override suspend fun saveTags(tags: List<Tag>) {
        withContext(Dispatchers.IO) {
            tagDao.insertAll(TagMapper.toEntityList(tags))
        }
    }

    override suspend fun deleteTag(tag: Tag) {
        withContext(Dispatchers.IO) {
            tagDao.delete(TagMapper.toEntity(tag))
        }
    }

    override suspend fun deleteTagById(id: String) {
        withContext(Dispatchers.IO) {
            tagDao.deleteById(id)
        }
    }
}
