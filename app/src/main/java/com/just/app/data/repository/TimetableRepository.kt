package com.just.app.data.repository

import com.just.app.data.model.TimeBlock
import kotlinx.coroutines.flow.Flow
import java.time.LocalDate

interface TimetableRepository {
    fun getAllBlocks(): Flow<List<TimeBlock>>
    fun getBlocksByDate(date: LocalDate): Flow<List<TimeBlock>>
    suspend fun getBlockById(id: String): TimeBlock?
    suspend fun saveBlock(block: TimeBlock)
    suspend fun saveBlocks(blocks: List<TimeBlock>)
    suspend fun deleteBlock(block: TimeBlock)
    suspend fun deleteBlockById(id: String)
}
