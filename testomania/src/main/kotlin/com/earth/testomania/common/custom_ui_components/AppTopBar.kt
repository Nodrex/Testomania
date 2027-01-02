package com.earth.testomania.common.custom_ui_components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import kiwi.orbit.compose.ui.OrbitTheme
import kiwi.orbit.compose.ui.controls.Icon
import kiwi.orbit.compose.ui.controls.Text

/** Shared top bar: a 48dp leading icon button (menu / back) followed by a heading title. */
@Composable
fun AppTopBar(
    title: String,
    @DrawableRes icon: Int,
    iconDescription: String,
    onIconClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(56.dp)
            .padding(horizontal = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(
            modifier = Modifier
                .size(48.dp)
                .clip(CircleShape)
                .clickable(role = Role.Button, onClick = onIconClick),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                painter = painterResource(icon),
                contentDescription = iconDescription,
                modifier = Modifier.size(24.dp),
                tint = OrbitTheme.colors.content.normal,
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
