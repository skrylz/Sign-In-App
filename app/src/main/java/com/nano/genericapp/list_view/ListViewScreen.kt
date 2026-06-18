package com.nano.genericapp.list_view

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.nano.genericapp.database.RecordEntity
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.navigation.DestinationsNavigator
import androidx.compose.foundation.lazy.items

@OptIn(ExperimentalMaterial3Api::class)
@Destination
@Composable
fun ListViewScreen(
    navigator: DestinationsNavigator,
    viewModel: ListViewViewModel = hiltViewModel()
) {
    val items by viewModel.vehicles.collectAsState()

    var selectedSort by remember { mutableStateOf("Reg") }
    var expanded by remember { mutableStateOf(false) }
    val sortOptions = listOf("Reg No.", "Make", "Colour", "Miles", "Timestamp")
    val sortedItems = when (selectedSort) {
        "Make"      -> items.sortedBy { it.make }
        "Colour"    -> items.sortedBy { it.colour }
        "Reg No."   -> items.sortedBy { it.reg }
        "Miles"     -> items.sortedBy { it.miles }
        else        -> items.sortedBy { it.timestamp }
    }

    var editingRecord by remember { mutableStateOf<RecordEntity?>(null) }

    // Edit dialog
    editingRecord?.let { record ->
        var editedReg by remember { mutableStateOf(record.reg) }
        var editedMake by remember { mutableStateOf(record.make) }
        var editedColour by remember { mutableStateOf(record.colour) }
        var editedMiles by remember { mutableStateOf(record.miles) }

        AlertDialog(
            onDismissRequest = { editingRecord = null },
            title = { Text("Edit Vehicle") },
            text = {
                Column {
                    OutlinedTextField(value = editedReg, onValueChange = { editedReg = it }, label = { Text("Reg") })
                    OutlinedTextField(value = editedMake, onValueChange = { editedMake = it }, label = { Text("Make") })
                    OutlinedTextField(value = editedColour, onValueChange = { editedColour = it }, label = { Text("Colour") })
                    OutlinedTextField(value = editedMiles, onValueChange = { editedMiles = it }, label = { Text("Miles") })
                }
            },
            confirmButton = {
                TextButton(onClick = {
                    viewModel.update(record.copy(reg = editedReg, make = editedMake, colour = editedColour, miles = editedMiles))
                    editingRecord = null
                }) { Text("Save") }
            },
            dismissButton = {
                TextButton(onClick = { editingRecord = null }) { Text("Cancel") }
            }
        )
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Vehicles") },
                navigationIcon = {
                    IconButton(onClick = { navigator.popBackStack() }) {
                        Icon(Icons.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            ExposedDropdownMenuBox(
                expanded = expanded,
                onExpandedChange = { expanded = !expanded }
            ) {
                OutlinedTextField(
                    value = selectedSort,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Sort by") },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                    modifier = Modifier.fillMaxWidth().menuAnchor()
                )
                ExposedDropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                    sortOptions.forEach { option ->
                        DropdownMenuItem(
                            text = { Text(option) },
                            onClick = { selectedSort = option; expanded = false }
                        )
                    }
                }
            }

            Text(
                text = "${items.size} vehicle(s)",
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.padding(vertical = 8.dp)
            )

            if (items.isEmpty()) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text("No vehicles yet", style = MaterialTheme.typography.bodyLarge)
                }
            } else {
                LazyColumn(modifier = Modifier.fillMaxSize()) {
                    items(
                        items = sortedItems,
                        key = { it.id }
                    ) { record ->
                        VehicleCard(
                            record = record,
                            onDelete = { viewModel.delete(record) },
                            onEdit = { editingRecord = record }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun VehicleCard(
    record: RecordEntity,
    onDelete: () -> Unit,
    onEdit: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AsyncImage(
                model = record.photoUri,
                contentDescription = "Photo of ${record.reg}",
                modifier = Modifier
                    .size(72.dp)
                    .clip(RoundedCornerShape(8.dp)),
                contentScale = ContentScale.Crop
            )
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(record.reg, style = MaterialTheme.typography.titleMedium)
                Text(record.make, style = MaterialTheme.typography.bodyMedium)
                Text(record.colour, style = MaterialTheme.typography.bodySmall)
                Text("${record.miles} mile(s)", style = MaterialTheme.typography.bodySmall)
            }
            IconButton(onClick = onEdit) {
                Icon(Icons.Filled.Edit, contentDescription = "Edit vehicle")
            }
            IconButton(onClick = onDelete) {
                Icon(Icons.Filled.Delete, contentDescription = "Delete vehicle")
            }
        }
    }
}