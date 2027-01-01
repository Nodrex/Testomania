package com.earth.testomania.common.custom_ui_components

import kiwi.orbit.compose.ui.controls.ToastHostState

fun showToast(
    toastHostState: ToastHostState,
    message: String,
    actionLabel: String? = null,
) {
    toastHostState.showToast(message = message, actionLabel = actionLabel)
}
