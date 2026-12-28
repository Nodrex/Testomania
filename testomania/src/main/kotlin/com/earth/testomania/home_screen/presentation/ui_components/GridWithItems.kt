package com.earth.testomania.home_screen.presentation.ui_components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.material.ModalBottomSheetState
import androidx.compose.material.ScaffoldState
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.earth.testomania.R
import com.earth.testomania.common.custom_ui_components.dismissSnackbar
import com.earth.testomania.common.custom_ui_components.showSnackbar
import com.earth.testomania.common.networking.ConnectivityObserver
import com.earth.testomania.common.networking.NetworkConnectivityObserver
import com.earth.testomania.home_screen.domain.model.HomeDestinationItem
import com.earth.testomania.home_screen.presentation.HomeScreenViewModel
import com.ramcosta.composedestinations.navigation.DestinationsNavigator
import kiwi.orbit.compose.ui.controls.Icon
import kiwi.orbit.compose.ui.controls.SurfaceCard
import kiwi.orbit.compose.ui.controls.TextField
import kiwi.orbit.compose.ui.controls.Text
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterialApi::class)
@Composable
fun GridWithItems(
    modifier: Modifier,
    viewModel: HomeScreenViewModel,
    navigator: DestinationsNavigator?,
    scaffoldState: ScaffoldState,
    modalBottomSheetState: ModalBottomSheetState,
    halfScreenHeight: Dp,
) {
    val contentPadding = 20.dp

    var query by rememberSaveable { mutableStateOf("") }
    val names = viewModel.destinations.map { stringResource(it.name) }
    val destinations = viewModel.destinations.filterIndexed { index, _ ->
        names[index].contains(query.trim(), ignoreCase = true)
    }

    LazyVerticalGrid(
        modifier = modifier,
        columns = GridCells.Fixed(2),
        contentPadding = PaddingValues(contentPadding),
        horizontalArrangement = Arrangement.spacedBy(contentPadding),
        verticalArrangement = Arrangement.spacedBy(contentPadding)
    ) {

        // TODO place image in a column followed by tiles with grid layout
        if (query.isBlank()) {
            header(key = "illustration") {
                GridHeader(halfScreenHeight)
            }
        }

        header(key = "search") {
            TextField(
                value = query,
                onValueChange = { query = it },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text(stringResource(R.string.search_tests)) },
            )
        }

        if (destinations.isEmpty()) {
            header(key = "no_results") {
                Text(
                    text = stringResource(R.string.no_tests_found),
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth(),
                )
            }
        }

        items(destinations.size, key = { destinations[it].name }) { index ->
            val item = destinations[index]
            CardButton(
                item,
                navigator,
                scaffoldState,
                modalBottomSheetState,
                viewModel.networkObserver,
                index == destinations.lastIndex
            )
        }
    }
}

@OptIn(ExperimentalMaterialApi::class)
@Composable
fun CardButton(
    destinationInfo: HomeDestinationItem,
    navigator: DestinationsNavigator? = null,
    scaffoldState: ScaffoldState,
    modalBottomSheetState: ModalBottomSheetState,
    networkConnectivityObserver: NetworkConnectivityObserver,
    addBottomPadding: Boolean
) {
    val scope = rememberCoroutineScope()
    val status by networkConnectivityObserver.observe().collectAsState(initial = false)

    val infoText = stringResource(R.string.check_your_connection)
    val dismissText = stringResource(R.string.dismiss)

    var tileHeight = 125.dp
    var tileBottomPadding = 0.dp
    if (addBottomPadding) {
        tileHeight = 170.dp
        tileBottomPadding = 45.dp
    }

    SurfaceCard(
        modifier = Modifier
            .size(width = 125.dp, height = tileHeight)
            .padding(bottom = tileBottomPadding),
        shape = RoundedCornerShape(10.dp),
        enabled = true,
        onClick = {
            dismissSnackbar(scaffoldState)

            if (status == ConnectivityObserver.ConnectionState.Unavailable) {
                showSnackbar(scope, scaffoldState, infoText, dismissText)
                return@SurfaceCard
            }

            when (destinationInfo.destination?.route) {
                ABOUT_ROUT -> {
                    scope.launch {
                        modalBottomSheetState.show()
                    }
                }
                else -> navigator?.navigate(destinationInfo.destination ?: return@SurfaceCard)
            }
        }) {
        Column(
            Modifier
                .padding(10.dp)
                .padding(top = 10.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            val name = stringResource(id = destinationInfo.name)
            Icon(
                painter = painterResource(id = destinationInfo.icon),
                contentDescription = name,
                modifier = Modifier.size(40.dp),
                tint = Color.Unspecified
            )
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(text = name, textAlign = TextAlign.Center)
            }
        }
    }
}

fun LazyGridScope.header(
    key: Any? = null,
    content: @Composable LazyGridItemScope.() -> Unit
) {
    item(key = key, span = { GridItemSpan(this.maxLineSpan) }, content = content)
}