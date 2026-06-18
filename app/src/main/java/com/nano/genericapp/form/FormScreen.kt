package com.nano.genericapp.form

import android.content.pm.PackageManager
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.core.content.FileProvider
import androidx.hilt.navigation.compose.hiltViewModel
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.navigation.DestinationsNavigator
import java.io.File
import android.Manifest
import android.net.Uri
import androidx.compose.foundation.border
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.Alignment
import androidx.compose.ui.layout.ContentScale
import coil.compose.AsyncImage

@OptIn(ExperimentalMaterial3Api::class)
@Destination
@Composable
fun FormScreen(
    navigator: DestinationsNavigator,
    viewModel: FormViewModel = hiltViewModel()
) {
    val state by viewModel.uiState.collectAsState()
    val context = LocalContext.current

    var captureUri by remember { mutableStateOf<Uri?>(null) }

    fun newTempPhotoUri(): Uri = FileProvider.getUriForFile(
        context,
        "${context.packageName}.FileProvider",
        File.createTempFile("vehicle_", ".jpg", context.cacheDir)
    )

    val takePictureLauncher =
        rememberLauncherForActivityResult(ActivityResultContracts.TakePicture()) { ok ->
            if (ok && captureUri != null) {
                state.photo?.takeIf { it != captureUri }?.let { old ->
                    runCatching { File(old.path!!).delete() }
                }
                viewModel.onPhotoSaved(captureUri!!)
            } else {
                captureUri?.let { File(it.path!!).delete() }
            }
        }

    val cameraPermissionLauncher =
        rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->
            if (granted) takePictureLauncher.launch(captureUri)
            else Toast.makeText(context, "Camera permission denied", Toast.LENGTH_SHORT).show()
        }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Add a vehicle") },
                navigationIcon = {
                    IconButton(onClick = { navigator.popBackStack() }) {
                        Icon(Icons.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(
                        onClick = {
                            if (state.isComplete) {
                                viewModel.saveRecord { navigator.popBackStack() }
                            } else {
                                Toast.makeText(
                                    context,
                                    "Please complete the form and photo first",
                                    Toast.LENGTH_SHORT
                                ).show()
                            }
                        }
                    ) {
                        Icon(Icons.Filled.AddCircle, contentDescription = "Save")
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            OutlinedTextField(
                value = state.reg,
                onValueChange = viewModel::onRegChange,
                label = { Text("Registration") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = state.make,
                onValueChange = viewModel::onMakeChange,
                label = { Text("Make") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = state.colour,
                onValueChange = viewModel::onColourChange,
                label = { Text("Colour") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = state.miles,
                onValueChange = viewModel::onMilesChange,
                label = { Text("Miles") },
                modifier = Modifier.fillMaxWidth()
            )


            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(4f / 3f)
                    .border(1.dp, MaterialTheme.colorScheme.outline, RoundedCornerShape(8.dp)),
                contentAlignment = Alignment.Center
            ) {
                if (state.photo != null) {
                    AsyncImage(
                        model = state.photo,
                        contentDescription = "Vehicle photo",
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                } else {
                    Text("No photo", style = MaterialTheme.typography.bodyMedium)
                }
            }

            Button(
                onClick = {
                    captureUri = newTempPhotoUri()
                    if (ContextCompat.checkSelfPermission(
                            context, Manifest.permission.CAMERA
                        ) == PackageManager.PERMISSION_GRANTED
                    ) {
                        takePictureLauncher.launch(captureUri)
                    } else {
                        cameraPermissionLauncher.launch(Manifest.permission.CAMERA)
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(if (state.photo == null) "Retake picture" else "Take Picture")
            }
        }
    }
}
