package com.nano.genericapp.util

import android.net.Uri

data class VehicleUiState(
    val reg: String = "",
    val make: String = "",
    val colour: String = "",
    val miles: String = "",
    val photo: Uri? = null
) {
    val isComplete get() =
        reg.isNotBlank() && make.isNotBlank() && colour.isNotBlank() && photo != null
}