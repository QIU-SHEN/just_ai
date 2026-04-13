package com.just.app.data.repository

import com.just.app.data.local.OutlineNodeDao
import com.just.app.data.mapper.OutlineNodeMapper
import com.just.app.data.model.OutlineNode
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import java.time.LocalDate
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class OutlineRepositoryImpl @Inject constructor(
    private val outlineNodeDao: OutlineNodeDao
) : OutlineRepository {

    override fun getAllNodes(): Flow<List<OutlineNode>> {
        return outlineNodeDao.getAll().map { OutlineNodeMapper.toModelList(it) }
    }

    override fun getNodesByDate(date: LocalDate): Flow<List<OutlineNode>> {
        return outlineNodeDao.getByDate(date.toEpochDay()).map { OutlineNodeMapper.toModelList(it) }
    }

    override fun getNodesByParentId(parentId: String): Flow<List<OutlineNode>> {
        return outlineNodeDao.getByParentId(parentId).map { OutlineNodeMapper.toModelList(it) }
    }

    override suspend fun getNodeById(id: String): OutlineNode? {
        return withContext(Dispatchers.IO) {
            outlineNodeDao.getById(id)?.let { OutlineNodeMapper.toModel(it) }
        }
    }

    override suspend fun saveNode(node: OutlineNode) {
        withContext(Dispatchers.IO) {
            outlineNodeDao.insert(OutlineNodeMapper.toEntity(node))
        }
    }

    override suspend fun saveNodes(nodes: List<OutlineNode>) {
        withContext(Dispatchers.IO) {
            outlineNodeDao.insertAll(OutlineNodeMapper.toEntityList(nodes))
        }
    }

    override suspend fun deleteNode(node: OutlineNode) {
        withContext(Dispatchers.IO) {
            outlineNodeDao.delete(OutlineNodeMapper.toEntity(node))
        }
    }

    override suspend fun deleteNodeById(id: String) {
        withContext(Dispatchers.IO) {
            outlineNodeDao.deleteById(id)
        }
    }

    override suspend fun deleteNodesByParentId(parentId: String) {
        withContext(Dispatchers.IO) {
            outlineNodeDao.deleteByParentId(parentId)
        }
    }
}
