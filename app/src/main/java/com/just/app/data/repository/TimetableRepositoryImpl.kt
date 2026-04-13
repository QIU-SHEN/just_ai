package com.just.app.data.repository

import com.just.app.data.local.TimeBlockDao
import com.just.app.data.mapper.TimeBlockMapper
import com.just.app.data.model.TimeBlock
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import java.time.LocalDate
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class TimetableRepositoryImpl @Inject constructor(
    private val timeBlockDao: TimeBlockDao
) : TimetableRepository {

    override fun getAllBlocks(): Flow<List<TimeBlock>> {
        return timeBlockDao.getAll().map { TimeBlockMapper.toModelList(it) }
    }

    override fun getBlocksByDate(date: LocalDate): Flow<List<TimeBlock>> {
        return timeBlockDao.getByDate(date.toEpochDay()).map { TimeBlockMapper.toModelList(it) }
    }

    override suspend fun getBlockById(id: String): TimeBlock? {
        return withContext(Dispatchers.IO) {
            timeBlockDao.getById(id)?.let { TimeBlockMapper.toModel(it) }
        }
    }

    override suspend fun saveBlock(block: TimeBlock) {
        withContext(Dispatchers.IO) {
            timeBlockDao.insert(TimeBlockMapper.toEntity(block))
        }
    }

    override suspend fun saveBlocks(blocks: List<TimeBlock>) {
        withContext(Dispatchers.IO) {
            timeBlockDao.insertAll(TimeBlockMapper.toEntityList(blocks))
        }
    }

    override suspend fun deleteBlock(block: TimeBlock) {
        withContext(Dispatchers.IO) {
            timeBlockDao.delete(TimeBlockMapper.toEntity(block))
        }
    }

    override suspend fun deleteBlockById(id: String) {
        withContext(Dispatchers.IO) {
            timeBlockDao.deleteById(id)
        }
    }
}
