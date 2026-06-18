package com.nano.genericapp.database

import javax.inject.Inject
import javax.inject.Singleton
import kotlinx.coroutines.flow.Flow

@Singleton
class RecordRepository @Inject constructor(
    private val dao: RecordDao
) : VehicleRepository {

    override fun allRecords(): Flow<List<RecordEntity>> = dao.getAll()

    override suspend fun addRecord(
        reg: String,
        make: String,
        colour: String,
        miles: String,
        photoUri: String
    ) {
        dao.insert(
            RecordEntity(
                reg = reg,
                make = make,
                colour = colour,
                miles = miles,
                photoUri = photoUri
            )
        )
    }

    override suspend fun getRecord(id: Long): RecordEntity? = dao.getById(id)

    override suspend fun deleteRecord(id: Long) = dao.deleteById(id)

    override suspend fun updateRecord(record: RecordEntity) = dao.update(record) // ADDED
}