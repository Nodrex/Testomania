package com.earth.testomania.quiz_screen.ui_components

import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.platform.SoftwareKeyboardController
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.earth.testomania.R
import com.earth.testomania.common.custom_ui_components.SheetController
import com.earth.testomania.quiz_categories.viewmodel.DestinationViewModel
import kiwi.orbit.compose.ui.OrbitTheme
import kiwi.orbit.compose.ui.controls.SurfaceCard
import kiwi.orbit.compose.ui.controls.Text
import kiwi.orbit.compose.ui.controls.TextField

@Composable
fun FeedbackBottomSheet(
    sheetController: SheetController,
    viewModel: DestinationViewModel,
) {
    var text by rememberSaveable { mutableStateOf("") }
    val keyboardController = LocalSoftwareKeyboardController.current

    fun send() {
        sendFeedbackAndCloseBottomSheet(sheetController, text, viewModel, keyboardController)
        text = ""
    }

    Column(
        Modifier
            .padding(all = 20.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            fontSize = 16.sp,
            text = stringResource(id = R.string.feedback_prompt)
        )
        Spacer(modifier = Modifier.height(20.dp))

        TextField(
            value = text,
            onValueChange = { text = it },
            modifier = Modifier.fillMaxWidth(),
            singleLine = false,
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Send),
            keyboardActions = KeyboardActions(onSend = { send() }),
        )

        Spacer(modifier = Modifier.height(20.dp))

        SurfaceCard(
            modifier = Modifier
                .size(50.dp)
                .background(color = OrbitTheme.colors.primary.strong, shape = CircleShape),
            shape = CircleShape,
            backgroundColor = Color.Transparent,
            elevation = 0.dp,
            enabled = true,
            onClick = { send() }) {
            Box(
                contentAlignment = Alignment.Center
            ) {
                kiwi.orbit.compose.ui.controls.Icon(
                    painter = painterResource(R.drawable.ic_send),
                    contentDescription = "Send feedback",
                    tint = if (isSystemInDarkTheme()) Color.White else Color.Black,
                )
            }
        }
    }
}

private fun sendFeedbackAndCloseBottomSheet(
    sheetController: SheetController,
    text: String,
    viewModel: DestinationViewModel,
    keyboardController: SoftwareKeyboardController?
) {
    viewModel.sendFeedback(text)
    keyboardController?.hide()
    sheetController.hide()
}
