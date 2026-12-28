package com.earth.testomania.common.custom_ui_components

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.SheetState
import androidx.compose.material3.SheetValue
import androidx.compose.material3.rememberBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import com.earth.testomania.ui.theme.DialogBkgDark
import com.earth.testomania.ui.theme.DialogBkgLight
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

/** Controls visibility of a [ModalBottomSheet]; the sheet is only composed while [visible]. */
@OptIn(ExperimentalMaterial3Api::class)
@Stable
class SheetController(
    val sheetState: SheetState,
    private val scope: CoroutineScope,
) {
    var visible by mutableStateOf(false)
        private set

    fun show() {
        visible = true
    }

    fun hide() {
        scope.launch { sheetState.hide() }.invokeOnCompletion { visible = false }
    }

    internal fun onDismissed() {
        visible = false
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun rememberSheetController(): SheetController {
    val sheetState = rememberBottomSheetState(initialValue = SheetValue.Hidden)
    val scope = rememberCoroutineScope()
    return remember(sheetState, scope) { SheetController(sheetState, scope) }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppModalSheet(controller: SheetController, content: @Composable ColumnScope.() -> Unit) {
    if (!controller.visible) return
    ModalBottomSheet(
        onDismissRequest = controller::onDismissed,
        sheetState = controller.sheetState,
        containerColor = if (isSystemInDarkTheme()) DialogBkgDark else DialogBkgLight,
        scrimColor = Color.Transparent,
        content = content,
    )
}
