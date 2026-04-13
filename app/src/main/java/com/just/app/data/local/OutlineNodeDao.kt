package com.just.app.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.just.app.data.entity.OutlineNodeEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface OutlineNodeDao {
    @Query("SELECT * FROM outline_nodes WHERE date = :date ORDER BY sortOrder ASC")
    fun getByDate(date: Long): Flow<List<OutlineNodeEntity>>

    @Query("SELECT * FROM outline_nodes WHERE parentId = :parentId ORDER BY sortOrder ASC")
    fun getByParentId(parentId: String): Flow<List<OutlineNodeEntity>>

    @Query("SELECT * FROM outline_nodes ORDER BY date DESC, sortOrder ASC")
    fun getAll(): Flow<List<OutlineNodeEntity>>

    @Query("SELECT * FROM outline_nodes WHERE id = :id LIMIT 1")
    suspend fun getById(id: String): OutlineNodeEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(node: OutlineNodeEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(nodes: List<OutlineNodeEntity>)

    @Update
    suspend fun update(node: OutlineNodeEntity)

    @Delete
    suspend fun delete(node: OutlineNodeEntity)

    @Query("DELETE FROM outline_nodes WHERE id = :id")
    suspend fun deleteById(id: String)

    @Query("DELETE FROM outline_nodes WHERE parentId = :parentId")
    suspend fun deleteByParentId(parentId: String)
}
