package com.earth.testomania.home_screen.presentation

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.earth.testomania.common.custom_ui_components.AppModalSheet
import com.earth.testomania.common.custom_ui_components.rememberSheetController
import com.earth.testomania.home_screen.presentation.ui_components.AboutBottomSheet
import com.earth.testomania.home_screen.presentation.ui_components.GridWithItems
import com.earth.testomania.home_screen.presentation.ui_components.NetworkStateManager
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.annotation.RootGraph
import com.ramcosta.composedestinations.navigation.DestinationsNavigator
import kiwi.orbit.compose.ui.controls.ToastHost
import kiwi.orbit.compose.ui.controls.rememberToastHostState

@Preview(showSystemUi = true)
@Destination<RootGraph>(route = "home", start = true)
@Composable
fun HomeScreen(
    navigator: DestinationsNavigator? = null,
) {
    val viewModel: HomeScreenViewModel = hiltViewModel()

    val aboutSheet = rememberSheetController()
    val toastHostState = rememberToastHostState()

    val configuration = LocalConfiguration.current
    val halfScreenHeight = configuration.screenHeightDp.dp / 2
    val screen80Percent = configuration.screenHeightDp * 0.8
    val screen50Percent = configuration.screenHeightDp * 0.5

    Box(modifier = Modifier
        .fillMaxSize()
        .statusBarsPadding()
    ) {
        GridWithItems(
            Modifier.fillMaxSize(),
            viewModel,
            navigator,
            toastHostState,
            aboutSheet,
            halfScreenHeight,
        )

        ToastHost(
            hostState = toastHostState,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .navigationBarsPadding(),
        )
    }

    AppModalSheet(aboutSheet) {
        Column(
            Modifier.heightIn(min = screen50Percent.dp, max = screen80Percent.dp)
        ) {
            AboutBottomSheet(aboutSheet)
        }
    }

    NetworkStateManager(viewModel.networkObserver)
}
