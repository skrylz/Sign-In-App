package com.nano.genericapp.home

import androidx.camera.extensions.internal.Version
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material.icons.filled.List
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.nano.genericapp.destinations.FormScreenDestination
import com.nano.genericapp.destinations.ListViewScreenDestination
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.annotation.RootNavGraph
import com.ramcosta.composedestinations.navigation.DestinationsNavigator
import com.nano.genericapp.R
import com.nano.genericapp.destinations.LoginScreenDestination
import android.content.res.ColorStateList
import androidx.core.content.ContextCompat
import androidx.compose.material3.ButtonDefaults
import androidx.compose.ui.graphics.Color

@OptIn(ExperimentalMaterial3Api::class)
@Destination
@Composable
fun HomeScreen(
    navigator: DestinationsNavigator
) {

    println("Hello")
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Vehicle Manager") }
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

            Image(
                painter = painterResource(id = R.drawable.new_logo),
                contentDescription = "CitNOW logo",
                modifier = Modifier
                    .size(width = 200.dp, height = 80.dp)
            )

            //Spacer
            Spacer(Modifier.weight(1f))

            //Button
            FilledTonalButton(
                onClick = { navigator.navigate(FormScreenDestination) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
            ) {
                Icon(
                    imageVector = Icons.Filled.Add,
                    contentDescription = null
                )
                Spacer(Modifier.width(8.dp))
                Text("Add a vehicle")
            }

            //Spacer
            Spacer(Modifier.height(16.dp))

            FilledTonalButton(
                onClick = { navigator.navigate(ListViewScreenDestination) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
            ) {
                Icon(
                    imageVector = Icons.Filled.List,
                    contentDescription = null
                )
                Spacer(Modifier.width(16.dp))
                Text("View vehicles")
            }

            //Spacer
            Spacer(Modifier.height(64.dp))

            FilledTonalButton(
                onClick = { navigator.navigate(LoginScreenDestination) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                colors = ButtonDefaults.filledTonalButtonColors(
                    containerColor = Color(0xFFB71C1C),  // red background
                    contentColor = Color.White           // icon + text color
                )
            ) {
                Icon(
                    imageVector = Icons.Filled.ExitToApp,
                    contentDescription = null
                )
                Spacer(Modifier.width(16.dp))
                Text("Log Out")

            }

            //Spacer
            Spacer(Modifier.weight(1f))

            //Text
            Version()


            }
        }
    }
