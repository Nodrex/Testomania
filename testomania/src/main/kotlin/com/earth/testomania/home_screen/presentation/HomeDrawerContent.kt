package com.earth.testomania.home_screen.presentation

import androidx.compose.foundation.layout.*
import kiwi.orbit.compose.ui.controls.Separator
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.earth.testomania.BuildConfig
import com.earth.testomania.R
import kiwi.orbit.compose.ui.OrbitTheme
import kiwi.orbit.compose.ui.controls.Icon
import kiwi.orbit.compose.ui.controls.Text

private val ItemPadding = Modifier.padding(horizontal = 12.dp)

@Composable
fun HomeDrawerContent(
    selected: HomeCategory,
    onCategoryClick: (HomeCategory) -> Unit,
    onAboutClick: () -> Unit,
) {
    ModalDrawerSheet {
        Column(Modifier.fillMaxSize()) {
            // Header: information high
            Text(
                text = stringResource(R.string.app_name),
                style = OrbitTheme.typography.title2,
                modifier = Modifier.statusBarsPadding().padding(start = 28.dp, top = 24.dp),
            )
            Text(
                text = stringResource(R.string.drawer_tagline),
                modifier = Modifier.padding(start = 28.dp, top = 4.dp, end = 16.dp),
            )

            // Controls: low, within thumb reach
            Spacer(Modifier.weight(1f))

            SectionLabel(stringResource(R.string.drawer_section_categories))
            DrawerItem(R.string.all_tests, kiwi.orbit.compose.icons.R.drawable.ic_orbit_grid, false,
                selected == HomeCategory.All) { onCategoryClick(HomeCategory.All) }
            DrawerItem(R.string.driving_license_tests, R.drawable.ic_driver_license, true,
                selected == HomeCategory.DrivingLicence) { onCategoryClick(HomeCategory.DrivingLicence) }
            DrawerItem(R.string.general_tests, R.drawable.knowelage, true,
                selected == HomeCategory.General) { onCategoryClick(HomeCategory.General) }
            NavigationDrawerItem(
                label = { Text(stringResource(R.string.tech_tests)) },
                icon = { Icon(painterResource(R.drawable.it), null, tint = Color.Unspecified) },
                badge = { Text(stringResource(R.string.drawer_badge_soon)) },
                selected = false,
                onClick = {},
                modifier = ItemPadding.alpha(0.5f),
            )

            Separator(Modifier.padding(horizontal = 28.dp, vertical = 8.dp))

            SectionLabel(stringResource(R.string.drawer_section_app))
            DrawerItem(R.string.about, kiwi.orbit.compose.icons.R.drawable.ic_orbit_information_circle,
                false, false, onAboutClick)

            Text(
                text = stringResource(R.string.version, BuildConfig.VERSION_NAME),
                modifier = Modifier
                    .padding(start = 28.dp, top = 8.dp, bottom = 16.dp)
                    .navigationBarsPadding(),
            )
        }
    }
}

@Composable
private fun SectionLabel(text: String) {
    Text(
        text = text,
        style = OrbitTheme.typography.title4,
        modifier = Modifier.padding(start = 28.dp, top = 8.dp, bottom = 4.dp),
    )
}

@Composable
private fun DrawerItem(
    label: Int,
    icon: Int,
    colorIcon: Boolean,
    selected: Boolean,
    onClick: () -> Unit,
) {
    NavigationDrawerItem(
        label = { Text(stringResource(label)) },
        icon = {
            Icon(
                painterResource(icon), null,
                tint = if (colorIcon) Color.Unspecified else OrbitTheme.colors.primary.normal,
            )
        },
        selected = selected,
        onClick = onClick,
        modifier = ItemPadding,
    )
}
