/*
 * Software Name: OUDS Android
 * SPDX-FileCopyrightText: Copyright (c) Orange SA
 * SPDX-License-Identifier: MIT
 *
 * This software is distributed under the MIT license,
 * the text of which is available at https://opensource.org/license/MIT/
 * or see the "LICENSE" file for more details.
 *
 * Software description: Android library of reusable graphical components
 */

package com.orange.ouds.core.component.samples

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Place
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import com.orange.ouds.core.component.OudsChatInput
import com.orange.ouds.core.component.OudsChatInputBottomIconButton
import com.orange.ouds.core.component.OudsLink
import com.orange.ouds.core.component.OudsLinkIndicator
import com.orange.ouds.core.component.OudsLinkSize
import com.orange.ouds.core.component.OudsTextInputHelperLink
import com.orange.ouds.core.component.common.OudsError
import com.orange.ouds.core.component.common.text.buildOudsAnnotatedErrorMessage
import com.orange.ouds.core.component.common.text.buildOudsAnnotatedHelperText
import com.orange.ouds.core.component.common.text.withStrong
import com.orange.ouds.core.utilities.OudsPreview

@Composable
internal fun OudsChatInputStateBasedSample() {
    OudsChatInput(
        textFieldState = rememberTextFieldState("Hello! How can I help you today?"),
        onSend = { /* Handle send action */ },
        label = "Message",
        placeholder = "Type your message here...",
        helperText = "Press send to submit your message",
        helperLink = OudsTextInputHelperLink(text = "Guidelines", onClick = { /* Open guidelines */ })
    )
}

@Composable
internal fun OudsChatInputValueBasedSample() {
    var value by remember { mutableStateOf("Hello! How can I help you today?") }
    OudsChatInput(
        value = value,
        onValueChange = { value = it },
        onSend = { /* Handle send action */ },
        label = "Message",
        placeholder = "Type your message here...",
        helperText = "Press send to submit your message",
        helperLink = OudsTextInputHelperLink(text = "Guidelines", onClick = { /* Open guidelines */ })
    )
}

@Composable
internal fun OudsChatInputStateBasedErrorSample() {
    OudsChatInput(
        textFieldState = rememberTextFieldState(),
        onSend = { /* Handle send action */ },
        label = "Message",
        placeholder = "Type your message...",
        outlined = true,
        error = OudsError(message = "Message cannot be empty")
    )
}

@Composable
internal fun OudsChatInputValueBasedErrorSample() {
    var value by remember { mutableStateOf("") }
    OudsChatInput(
        value = value,
        onValueChange = { value = it },
        onSend = { /* Handle send action */ },
        label = "Message",
        placeholder = "Type your message...",
        outlined = true,
        error = OudsError(message = "Message cannot be empty")
    )
}

@Composable
internal fun OudsChatInputStateBasedWithAnnotatedHelperTextSample() {
    val helperText = buildOudsAnnotatedHelperText {
        append("Messages must be ")
        withStrong { append("at least 5 characters") }
        append(" long.")
    }

    OudsChatInput(
        textFieldState = rememberTextFieldState(),
        onSend = { /* Handle send action */ },
        label = "Message",
        placeholder = "Type your message...",
        helperText = helperText,
        outlined = true
    )
}

@Composable
internal fun OudsChatInputStateBasedWithAnnotatedErrorMessageSample() {
    val error = OudsError(
        annotatedMessage = buildOudsAnnotatedErrorMessage {
            append("This message ")
            withStrong { append("violates") }
            append(" community guidelines.")
        }
    )

    OudsChatInput(
        textFieldState = rememberTextFieldState(),
        onSend = { /* Handle send action */ },
        label = "Message",
        placeholder = "Type your message...",
        error = error,
        outlined = true
    )
}

@Composable
internal fun OudsChatInputValueBasedWithAnnotatedHelperTextSample() {
    var value by remember { mutableStateOf("") }

    val helperText = buildOudsAnnotatedHelperText {
        append("Messages must be ")
        withStrong { append("at least 5 characters") }
        append(" long.")
    }

    OudsChatInput(
        value = value,
        onValueChange = { value = it },
        onSend = { /* Handle send action */ },
        label = "Message",
        placeholder = "Type your message...",
        helperText = helperText,
        outlined = true
    )
}

@Composable
internal fun OudsChatInputValueBasedWithAnnotatedErrorMessageSample() {
    var value by remember { mutableStateOf("") }

    val error = OudsError(
        annotatedMessage = buildOudsAnnotatedErrorMessage {
            append("This message ")
            withStrong { append("violates") }
            append(" community guidelines.")
        }
    )

    OudsChatInput(
        value = value,
        onValueChange = { value = it },
        onSend = { /* Handle send action */ },
        label = "Message",
        placeholder = "Type your message...",
        error = error,
        outlined = true
    )
}

@Composable
internal fun OudsChatInputWithBottomIconButtonsSample() {
    OudsChatInput(
        textFieldState = rememberTextFieldState(),
        onSend = { /* Handle send action */ },
        label = "Message",
        placeholder = "Type your message...",
        bottomIconButtons = listOf(
            OudsChatInputBottomIconButton(
                imageVector = Icons.Default.Place,
                contentDescription = "Add location",
                onClick = { /* Handle location */ }
            ),
            OudsChatInputBottomIconButton(
                imageVector = Icons.Default.DateRange,
                contentDescription = "Schedule message",
                onClick = { /* Handle schedule */ }
            ),
            OudsChatInputBottomIconButton(
                imageVector = Icons.Default.Favorite,
                contentDescription = "Add favorite",
                onClick = { /* Handle favorite */ }
            )
        )
    )
}

@Composable
internal fun OudsChatInputWithBottomContentSample() {
    OudsChatInput(
        textFieldState = rememberTextFieldState(),
        onSend = { /* Handle send action */ },
        label = "Message",
        placeholder = "Type your message...",
        bottomContent = {
            OudsLink(
                modifier = Modifier.padding(horizontal = 10.dp),
                label = "View conversation policy",
                onClick = { /* Open policy */ },
                size = OudsLinkSize.Small,
                indicator = OudsLinkIndicator.Next
            )
        }
    )
}

@PreviewLightDark
@Composable
private fun PreviewOudsChatInputStateBasedSample() = OudsPreview {
    OudsChatInputStateBasedSample()
}

@PreviewLightDark
@Composable
private fun PreviewOudsChatInputValueBasedSample() = OudsPreview {
    OudsChatInputValueBasedSample()
}

@PreviewLightDark
@Composable
private fun PreviewOudsChatInputStateBasedErrorSample() = OudsPreview {
    OudsChatInputStateBasedErrorSample()
}

@PreviewLightDark
@Composable
private fun PreviewOudsChatInputValueBasedErrorSample() = OudsPreview {
    OudsChatInputValueBasedErrorSample()
}

@PreviewLightDark
@Composable
private fun PreviewOudsChatInputStateBasedWithAnnotatedHelperTextSample() = OudsPreview {
    OudsChatInputStateBasedWithAnnotatedHelperTextSample()
}

@PreviewLightDark
@Composable
private fun PreviewOudsChatInputStateBasedWithAnnotatedErrorMessageSample() = OudsPreview {
    OudsChatInputStateBasedWithAnnotatedErrorMessageSample()
}

@PreviewLightDark
@Composable
private fun PreviewOudsChatInputValueBasedWithAnnotatedHelperTextSample() = OudsPreview {
    OudsChatInputValueBasedWithAnnotatedHelperTextSample()
}

@PreviewLightDark
@Composable
private fun PreviewOudsChatInputValueBasedWithAnnotatedErrorMessageSample() = OudsPreview {
    OudsChatInputValueBasedWithAnnotatedErrorMessageSample()
}

@PreviewLightDark
@Composable
private fun PreviewOudsChatInputWithBottomIconButtonsSample() = OudsPreview {
    OudsChatInputWithBottomIconButtonsSample()
}

@PreviewLightDark
@Composable
private fun PreviewOudsChatInputWithBottomContentSample() = OudsPreview {
    OudsChatInputWithBottomContentSample()
}
