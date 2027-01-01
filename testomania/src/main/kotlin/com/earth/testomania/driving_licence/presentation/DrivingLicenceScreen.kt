package com.earth.testomania.driving_licence.presentation

import android.util.Log
import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.annotation.RootGraph
import kiwi.orbit.compose.ui.controls.ButtonPrimary
import kiwi.orbit.compose.ui.controls.Text
import com.ramcosta.composedestinations.navigation.DestinationsNavigator

@Destination<RootGraph>(route = "home/driving_licence")
@Composable
fun DrivingLicenceScreen(
    navigator: DestinationsNavigator
) {

    Column {

        Text(text = "hey new comer 11!")

        ButtonPrimary(onClick = {
            Log.d("TAG", "DrivingLicenceScreen: Click")
        }) {
            Text(text = "next")
        }
    }
}
