package com.nano.genericapp.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "records")
data class RecordEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val reg: String,
    val make: String,
    val colour: String,
    val miles: String,
    val photoUri: String,      // we’ll store the URI.toString()
    val timestamp: Long = System.currentTimeMillis()
)
