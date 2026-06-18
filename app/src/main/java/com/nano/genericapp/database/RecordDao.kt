package com.nano.genericapp.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface RecordDao {
    @Insert suspend fun insert(record: RecordEntity): Long

    @Update suspend fun update(record: RecordEntity) // ADDED

    @Query("SELECT * FROM records ORDER BY timestamp DESC")
    fun getAll(): Flow<List<RecordEntity>>

    @Query("SELECT * FROM records WHERE id = :id")
    suspend fun getById(id: Long): RecordEntity?

    @Query("DELETE FROM records WHERE id = :id")
    suspend fun deleteById(id: Long)
}