package com.just.app.data.repository

import com.just.app.data.model.OutlineNode
import kotlinx.coroutines.flow.Flow
import java.time.LocalDate

interface OutlineRepository {
    fun getAllNodes(): Flow<List<OutlineNode>>
    fun getNodesByDate(date: LocalDate): Flow<List<OutlineNode>>
    fun getNodesByParentId(parentId: String): Flow<List<OutlineNode>>
    suspend fun getNodeById(id: String): OutlineNode?
    suspend fun saveNode(node: OutlineNode)
    suspend fun saveNodes(nodes: List<OutlineNode>)
    suspend fun deleteNode(node: OutlineNode)
    suspend fun deleteNodeById(id: String)
    suspend fun deleteNodesByParentId(parentId: String)
}
