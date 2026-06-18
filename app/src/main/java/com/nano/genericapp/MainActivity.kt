package com.nano.genericapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.nano.genericapp.destinations.HomeScreenDestination
import com.nano.genericapp.destinations.LoginScreenDestination
import com.nano.genericapp.ui.theme.GenericAppTheme
import com.ramcosta.composedestinations.DestinationsNavHost
import dagger.hilt.android.AndroidEntryPoint

/**
    This class is the main activity of the app.
    It handles how the app starts and what it should do when it does.
 */
@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    var navController: NavController? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            GenericAppTheme {

                val navController = rememberNavController()

                DestinationsNavHost(
                    navGraph = NavGraphs.root,
                    startRoute = LoginScreenDestination,
                )

                this.navController = navController
            }
        }
    }
}