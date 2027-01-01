package com.earth.testomania

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.ramcosta.composedestinations.DestinationsNavHost
import com.ramcosta.composedestinations.generated.NavGraphs
import dagger.hilt.android.AndroidEntryPoint
import kiwi.orbit.compose.ui.OrbitTheme
import kiwi.orbit.compose.ui.foundation.darkColors
import kiwi.orbit.compose.ui.foundation.lightColors

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            val isSystemInDarkTheme = isSystemInDarkTheme()

            OrbitTheme(colors = if (isSystemInDarkTheme) darkColors() else lightColors()) {
                Testomania()
            }
        }
    }
}

@Composable
fun Testomania() {
    val navController: NavHostController = rememberNavController()

    TestomaniaNavigation(
        navHostController = navController
    )
}

@Composable
fun TestomaniaNavigation(
    navHostController: NavHostController,
) {

    DestinationsNavHost(
        navGraph = NavGraphs.root,
        navController = navHostController,
    )
}