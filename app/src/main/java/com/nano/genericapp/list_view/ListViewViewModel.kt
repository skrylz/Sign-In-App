package com.nano.genericapp.list_view

import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nano.genericapp.database.RecordEntity
import com.nano.genericapp.database.VehicleRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import java.io.File
import javax.inject.Inject
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

@HiltViewModel
class ListViewViewModel @Inject constructor(
    private val repo: VehicleRepository
) : ViewModel() {

    val vehicles: StateFlow<List<RecordEntity>> =
        repo.allRecords()
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5_000),
                initialValue = emptyList()
            )

    fun delete(record: RecordEntity) = viewModelScope.launch {
        runCatching { File(Uri.parse(record.photoUri).path!!).delete() }
        repo.deleteRecord(record.id)
    }

    // ADDED
    fun update(record: RecordEntity) = viewModelScope.launch {
        repo.updateRecord(record)
    }
}