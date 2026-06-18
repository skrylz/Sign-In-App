package com.nano.genericapp.form

import android.net.Uri
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nano.genericapp.database.VehicleRepository
import com.nano.genericapp.util.VehicleUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@HiltViewModel
class FormViewModel @Inject constructor(
    private val repo: VehicleRepository,
    private val savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val _uiState = MutableStateFlow(
        VehicleUiState(
            reg    = savedStateHandle["reg"]     ?: "",
            make   = savedStateHandle["make"]    ?: "",
            colour = savedStateHandle["colour"] ?: "",
            miles = savedStateHandle["miles"]  ?: "",
            photo  = savedStateHandle.get<String>("photo")?.let(Uri::parse)
        )
    )
    val uiState: StateFlow<VehicleUiState> = _uiState.asStateFlow()

    /* ---------- Field updaters ---------- */
    fun onRegChange(value: String) = commit { copy(reg = value) }
    fun onMakeChange(value: String) = commit { copy(make = value) }
    fun onColourChange(value: String) = commit { copy(colour = value) }
    fun onMilesChange(value: String) = commit { copy(miles = value)}
    fun onPhotoSaved(uri: Uri) = commit { copy(photo = uri) }

    /* ---------- Persist to Room ---------- */
    fun saveRecord(onComplete: () -> Unit) {
        val state = _uiState.value
        if (state.isComplete) {
            viewModelScope.launch {
                repo.addRecord(
                    reg = state.reg,
                    make = state.make,
                    colour = state.colour,
                    miles = state.miles,
                    photoUri = state.photo!!.toString()


                )
                onComplete()
            }
        }
    }

    private inline fun commit(block: VehicleUiState.() -> VehicleUiState) {
        _uiState.update(block)
        _uiState.value.also { s ->
            savedStateHandle["reg"]    = s.reg
            savedStateHandle["make"]   = s.make
            savedStateHandle["colour"] = s.colour
            savedStateHandle["miles"] = s.miles
            savedStateHandle["photo"]  = s.photo?.toString()
        }
    }
}