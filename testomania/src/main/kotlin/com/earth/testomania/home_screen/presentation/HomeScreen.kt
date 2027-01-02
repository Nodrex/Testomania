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
            ModalDrawerSheet {
                Spacer(Modifier.height(24.dp))
                NavigationDrawerItem(
                    label = { kiwi.orbit.compose.ui.controls.Text(stringResource(R.string.all_tests)) },
                    icon = { Icon(painter = painterResource(kiwi.orbit.compose.icons.R.drawable.ic_orbit_grid), contentDescription = null) },
                    selected = viewModel.category == HomeCategory.All,
                    onClick = {
                        viewModel.selectCategory(HomeCategory.All)
                        scope.launch { drawerState.close() }
                    },
                    modifier = Modifier.padding(horizontal = 12.dp),
                )
                NavigationDrawerItem(
                    label = { kiwi.orbit.compose.ui.controls.Text(stringResource(R.string.driving_license_tests)) },
                    icon = { Icon(painter = painterResource(R.drawable.ic_driver_license), contentDescription = null, tint = Color.Unspecified) },
                    selected = viewModel.category == HomeCategory.DrivingLicence,
                    onClick = {
                        viewModel.selectCategory(HomeCategory.DrivingLicence)
                        scope.launch { drawerState.close() }
                    },
                    modifier = Modifier.padding(horizontal = 12.dp),
                )
                NavigationDrawerItem(
                    label = { kiwi.orbit.compose.ui.controls.Text(stringResource(R.string.general_tests)) },
                    icon = { Icon(painter = painterResource(R.drawable.knowelage), contentDescription = null, tint = Color.Unspecified) },
                    selected = viewModel.category == HomeCategory.General,
                    onClick = {
                        viewModel.selectCategory(HomeCategory.General)
                        scope.launch { drawerState.close() }
                    },
                    modifier = Modifier.padding(horizontal = 12.dp),
                )
                NavigationDrawerItem(
                    label = { kiwi.orbit.compose.ui.controls.Text(stringResource(R.string.about)) },
                    icon = { Icon(painter = painterResource(kiwi.orbit.compose.icons.R.drawable.ic_orbit_information_circle), contentDescription = null) },
                    selected = false,
                    onClick = {
                        scope.launch { drawerState.close() }
                        navigator?.navigate(AboutDestination)
                    },
                    modifier = Modifier.padding(horizontal = 12.dp),
                )
            }
        },
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
        ) {
            HomeTopBar(
                title = stringResource(R.string.app_name),
                onMenuClick = { scope.launch { drawerState.open() } },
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

@Composable
private fun HomeTopBar(title: String, onMenuClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp)
            .padding(horizontal = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(
            modifier = Modifier
                .size(48.dp)
                .clip(CircleShape)
                .clickable(role = Role.Button, onClick = onMenuClick),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                painter = painterResource(kiwi.orbit.compose.icons.R.drawable.ic_orbit_menu_hamburger),
                contentDescription = stringResource(R.string.menu),
            )
        }
        Text(
            text = title,
            style = OrbitTheme.typography.title3,
            modifier = Modifier
                .padding(start = 8.dp)
                .semantics { heading() },
        )
    }
}
