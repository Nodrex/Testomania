package com.earth.testomania.common.custom_ui_components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.earth.testomania.R
import kiwi.orbit.compose.ui.controls.Icon

@Composable
fun DialogCloseAngle(sheetController: SheetController) {
    Icon(
        modifier = Modifier
            .height(40.dp)
            .padding(bottom = 10.dp, start = 100.dp, end = 100.dp)
            .fillMaxWidth()
            .clickable(
                indication = null,
                interactionSource = remember { MutableInteractionSource() }
            )
            {
                sheetController.hide()
            },
        painter = painterResource(id = kiwi.orbit.compose.icons.R.drawable.ic_orbit_chevron_down),
        contentDescription = "",
    )
}