package com.earth.testomania.home_screen.domain.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import com.ramcosta.composedestinations.spec.DirectionDestinationSpec

data class HomeDestinationItem(
    @StringRes val name: Int,
    @DrawableRes val icon: Int,
    val destination: DirectionDestinationSpec? = null,
)