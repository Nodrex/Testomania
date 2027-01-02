package com.earth.testomania.home_screen.presentation

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.earth.testomania.R
import com.earth.testomania.common.custom_ui_components.AppTopBar
import com.earth.testomania.home_screen.presentation.ui_components.GridWithItems
import com.earth.testomania.home_screen.presentation.ui_components.NetworkStateManager
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.annotation.RootGraph
import com.ramcosta.composedestinations.generated.destinations.AboutDestination
import com.ramcosta.composedestinations.navigation.DestinationsNavigator
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.Role
import kiwi.orbit.compose.ui.OrbitTheme
import kiwi.orbit.compose.ui.controls.Icon
import kiwi.orbit.compose.ui.controls.Text
import kiwi.orbit.compose.ui.controls.ToastHost
import kiwi.orbit.compose.ui.controls.rememberToastHostState
import kotlinx.coroutines.launch

@Preview(showSystemUi = true)
@Destination<RootGraph>(route = "home", start = true)
@Composable
fun HomeScreen(
    navigator: DestinationsNavigator? = null,
) {
    val viewModel: HomeScreenViewModel = hiltViewModel()

    val toastHostState = rememberToastHostState()
    val drawerState = rememberDrawerState(DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    val halfScreenHeight = LocalConfiguration.current.screenHeightDp.dp / 2

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            HomeDrawerContent(
                selected = viewModel.category,
                onCategoryClick = {
                    viewModel.selectCategory(it)
                    scope.launch { drawerState.close() }
                },
                onAboutClick = {
                    scope.launch { drawerState.close() }
                    navigator?.navigate(AboutDestination)
                },
            )
        },
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
        ) {
            AppTopBar(
                title = stringResource(R.string.app_name),
                icon = kiwi.orbit.compose.icons.R.drawable.ic_orbit_menu_hamburger,
                iconDescription = stringResource(R.string.menu),
                onIconClick = { scope.launch { drawerState.open() } },
            )

            Box(modifier = Modifier.weight(1f)) {
                GridWithItems(
                    Modifier.fillMaxSize(),
                    viewModel,
                    navigator,
                    toastHostState,
                    halfScreenHeight,
                )

                ToastHost(
                    hostState = toastHostState,
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .navigationBarsPadding(),
                )
            }
        }
    }

    NetworkStateManager(viewModel.networkObserver)
}
