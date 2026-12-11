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
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import com.orange.ouds.core.component.OudsAssistantChatInput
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
internal fun OudsAssistantChatInputStateBasedSample() {
    OudsAssistantChatInput(
        textFieldState = rememberTextFieldState("Hello! How can I help you today?"),
        onSend = { /* Handle send action */ },
        label = "Message",
        placeholder = "Type your message here...",
        aiLegalNotice = "AI-generated answers",
        helperText = "Press send to submit your message",
        helperLink = OudsTextInputHelperLink(text = "Guidelines", onClick = { /* Open guidelines */ })
    )
}

@Composable
internal fun OudsAssistantChatInputValueBasedSample() {
    var value by remember { mutableStateOf("Hello! How can I help you today?") }
    OudsAssistantChatInput(
        value = value,
        onValueChange = { value = it },
        onSend = { /* Handle send action */ },
        label = "Message",
        placeholder = "Type your message here...",
        aiLegalNotice = "AI-generated answers",
        helperText = "Press send to submit your message",
        helperLink = OudsTextInputHelperLink(text = "Guidelines", onClick = { /* Open guidelines */ })
    )
}

@Composable
internal fun OudsAssistantChatInputStateBasedErrorSample() {
    OudsAssistantChatInput(
        textFieldState = rememberTextFieldState(),
        onSend = { /* Handle send action */ },
        label = "Message",
        placeholder = "Type your message...",
        aiLegalNotice = "AI-generated answers",
        outlined = true,
        error = OudsError(message = "Message cannot be empty")
    )
}

@Composable
internal fun OudsAssistantChatInputValueBasedErrorSample() {
    var value by remember { mutableStateOf("") }
    OudsAssistantChatInput(
        value = value,
        onValueChange = { value = it },
        onSend = { /* Handle send action */ },
        label = "Message",
        placeholder = "Type your message...",
        aiLegalNotice = "AI-generated answers",
        outlined = true,
        error = OudsError(message = "Message cannot be empty")
    )
}

@Composable
internal fun OudsAssistantChatInputStateBasedWithAnnotatedHelperTextSample() {
    val helperText = buildOudsAnnotatedHelperText {
        append("Messages must be ")
        withStrong { append("at least 5 characters") }
        append(" long.")
    }

    OudsAssistantChatInput(
        textFieldState = rememberTextFieldState(),
        onSend = { /* Handle send action */ },
        label = "Message",
        placeholder = "Type your message...",
        aiLegalNotice = "AI-generated answers",
        helperText = helperText,
        outlined = true
    )
}

@Composable
internal fun OudsAssistantChatInputStateBasedWithAnnotatedErrorMessageSample() {
    val error = OudsError(
        annotatedMessage = buildOudsAnnotatedErrorMessage {
            append("This message ")
            withStrong { append("violates") }
            append(" community guidelines.")
        }
    )

    OudsAssistantChatInput(
        textFieldState = rememberTextFieldState(),
        onSend = { /* Handle send action */ },
        label = "Message",
        placeholder = "Type your message...",
        aiLegalNotice = "AI-generated answers",
        error = error,
        outlined = true
    )
}

@Composable
internal fun OudsAssistantChatInputValueBasedWithAnnotatedHelperTextSample() {
    var value by remember { mutableStateOf("") }

    val helperText = buildOudsAnnotatedHelperText {
        append("Messages must be ")
        withStrong { append("at least 5 characters") }
        append(" long.")
    }

    OudsAssistantChatInput(
        value = value,
        onValueChange = { value = it },
        onSend = { /* Handle send action */ },
        label = "Message",
        placeholder = "Type your message...",
        aiLegalNotice = "AI-generated answers",
        helperText = helperText,
        outlined = true
    )
}

@Composable
internal fun OudsAssistantChatInputValueBasedWithAnnotatedErrorMessageSample() {
    var value by remember { mutableStateOf("") }

    val error = OudsError(
        annotatedMessage = buildOudsAnnotatedErrorMessage {
            append("This message ")
            withStrong { append("violates") }
            append(" community guidelines.")
        }
    )

    OudsAssistantChatInput(
        value = value,
        onValueChange = { value = it },
        onSend = { /* Handle send action */ },
        label = "Message",
        placeholder = "Type your message...",
        aiLegalNotice = "AI-generated answers",
        error = error,
        outlined = true
    )
}

@Composable
internal fun OudsAssistantChatInputWithBottomIconButtonsSample() {
    OudsAssistantChatInput(
        textFieldState = rememberTextFieldState(),
        onSend = { /* Handle send action */ },
        label = "Message",
        placeholder = "Type your message...",
        aiLegalNotice = "AI-generated answers",
        bottomIconButtons = listOf(
            OudsChatInputBottomIconButton(
                imageVector = Icons.Default.MoreVert,
                contentDescription = "More options",
                onClick = { /* Handle location */ }
            ),
            OudsChatInputBottomIconButton(
                imageVector = Icons.Default.DateRange,
                contentDescription = "Schedule message",
                onClick = { /* Handle schedule */ }
            )
        )
    )
}

@Composable
internal fun OudsAssistantChatInputWithBottomContentSample() {
    OudsAssistantChatInput(
        textFieldState = rememberTextFieldState(),
        onSend = { /* Handle send action */ },
        label = "Message",
        placeholder = "Type your message...",
        aiLegalNotice = "AI-generated answers",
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
private fun PreviewOudsAssistantChatInputStateBasedSample() = OudsPreview {
    OudsAssistantChatInputStateBasedSample()
}

@PreviewLightDark
@Composable
private fun PreviewOudsAssistantChatInputValueBasedSample() = OudsPreview {
    OudsAssistantChatInputValueBasedSample()
}

@PreviewLightDark
@Composable
private fun PreviewOudsAssistantChatInputStateBasedErrorSample() = OudsPreview {
    OudsAssistantChatInputStateBasedErrorSample()
}

@PreviewLightDark
@Composable
private fun PreviewOudsAssistantChatInputValueBasedErrorSample() = OudsPreview {
    OudsAssistantChatInputValueBasedErrorSample()
}

@PreviewLightDark
@Composable
private fun PreviewOudsAssistantChatInputStateBasedWithAnnotatedHelperTextSample() = OudsPreview {
    OudsAssistantChatInputStateBasedWithAnnotatedHelperTextSample()
}

@PreviewLightDark
@Composable
private fun PreviewOudsAssistantChatInputStateBasedWithAnnotatedErrorMessageSample() = OudsPreview {
    OudsAssistantChatInputStateBasedWithAnnotatedErrorMessageSample()
}

@PreviewLightDark
@Composable
private fun PreviewOudsAssistantChatInputValueBasedWithAnnotatedHelperTextSample() = OudsPreview {
    OudsAssistantChatInputValueBasedWithAnnotatedHelperTextSample()
}

@PreviewLightDark
@Composable
private fun PreviewOudsAssistantChatInputValueBasedWithAnnotatedErrorMessageSample() = OudsPreview {
    OudsAssistantChatInputValueBasedWithAnnotatedErrorMessageSample()
}

@PreviewLightDark
@Composable
private fun PreviewOudsAssistantChatInputWithBottomIconButtonsSample() = OudsPreview {
    OudsAssistantChatInputWithBottomIconButtonsSample()
}

@PreviewLightDark
@Composable
private fun PreviewOudsAssistantChatInputWithBottomContentSample() = OudsPreview {
    OudsAssistantChatInputWithBottomContentSample()
}
