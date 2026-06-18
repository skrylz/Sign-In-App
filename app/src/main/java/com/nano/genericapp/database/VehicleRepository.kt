package com.nano.genericapp.database

import kotlinx.coroutines.flow.Flow

interface VehicleRepository {
    fun allRecords(): Flow<List<RecordEntity>>
    suspend fun addRecord(
        reg: String,
        make: String,
        colour: String,
        miles: String,
        photoUri: String
    )
    suspend fun getRecord(id: Long): RecordEntity?
    suspend fun deleteRecord(id: Long)
    suspend fun updateRecord(record: RecordEntity) // ADDED
}