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

package com.orange.ouds.app.ui.components.chatinput

import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.listSaver
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.res.stringResource
import com.orange.ouds.app.R
import com.orange.ouds.core.component.OudsChatInputMaxLines

@Composable
fun rememberAssistantChatInputDemoState(
    textFieldState: TextFieldState = rememberTextFieldState(),
    label: String = stringResource(id = R.string.app_components_common_label_label),
    placeholder: String = "",
    maxLines: Int = OudsChatInputMaxLines,
    bottomIconButtonCount: Int = BaseChatInputDemoState.MinBottomIconButtonCount,
    bottomContent: Boolean = false,
    outlined: Boolean = false,
    hasLoader: Boolean = false,
    enabled: Boolean = true,
    readOnly: Boolean = false,
    lastBottomIconAppearance: BaseChatInputDemoState.IconAppearance = BaseChatInputDemoState.IconAppearance.Tinted,
    error: Boolean = false,
    errorMessage: String = stringResource(id = R.string.app_components_common_errorMessage_label),
    helperText: String = "",
    helperLink: String = "",
    constrainedMaxWidth: Boolean = false,
    annotatedText: Boolean = false,
    skeleton: Boolean = false,
    aiLegalNotice: String = stringResource(id = R.string.app_components_chatInput_assistantChatInput_aiLegalNotice_tech),
    aboveTextFieldContent: Boolean = false
) = rememberSaveable(
    textFieldState,
    label,
    placeholder,
    maxLines,
    bottomIconButtonCount,
    bottomContent,
    outlined,
    enabled,
    readOnly,
    hasLoader,
    lastBottomIconAppearance,
    error,
    errorMessage,
    helperText,
    helperLink,
    constrainedMaxWidth,
    annotatedText,
    skeleton,
    aiLegalNotice,
    aboveTextFieldContent,
    saver = AssistantChatInputDemoState.Saver
) {
    AssistantChatInputDemoState(
        textFieldState,
        label,
        placeholder,
        maxLines,
        bottomIconButtonCount,
        bottomContent,
        outlined,
        hasLoader,
        enabled,
        readOnly,
        lastBottomIconAppearance,
        error,
        errorMessage,
        helperText,
        helperLink,
        constrainedMaxWidth,
        annotatedText,
        skeleton,
        aiLegalNotice,
        aboveTextFieldContent
    )
}

class AssistantChatInputDemoState(
    textFieldState: TextFieldState,
    label: String,
    placeholder: String,
    maxLines: Int,
    bottomIconButtonCount: Int,
    bottomContent: Boolean,
    outlined: Boolean,
    hasLoader: Boolean,
    enabled: Boolean,
    readOnly: Boolean,
    lastBottomIconAppearance: IconAppearance,
    error: Boolean,
    errorMessage: String,
    helperText: String,
    helperLink: String,
    constrainedMaxWidth: Boolean,
    annotatedText: Boolean,
    skeleton: Boolean,
    aiLegalNotice: String,
    aboveTextFieldContent: Boolean
) : BaseChatInputDemoState(
    textFieldState,
    label,
    placeholder,
    maxLines,
    bottomIconButtonCount,
    bottomContent,
    outlined,
    hasLoader,
    enabled,
    readOnly,
    lastBottomIconAppearance,
    error,
    errorMessage,
    helperText,
    helperLink,
    constrainedMaxWidth,
    annotatedText,
    skeleton
) {

    companion object {
        @Suppress("UNCHECKED_CAST")
        val Saver = listSaver(
            save = { state ->
                with(state) {
                    listOf(
                        aiLegalNotice,
                        aboveTextFieldContent,
                        with(BaseChatInputDemoState.Saver) { save(state) }
                    )
                }
            },
            restore = { list: List<Any?> ->
                val baseChatInputDemoState = list[2]?.let { BaseChatInputDemoState.Saver.restore(it) }
                baseChatInputDemoState?.run {
                    AssistantChatInputDemoState(
                        textFieldState,
                        label,
                        placeholder,
                        maxLines,
                        bottomIconButtonCount,
                        bottomContent,
                        outlined,
                        hasLoader,
                        enabled,
                        readOnly,
                        lastBottomIconAppearance,
                        error,
                        errorMessage,
                        helperText,
                        helperLink,
                        constrainedMaxWidth,
                        annotatedText,
                        skeleton,
                        list[0] as String,
                        list[1] as Boolean
                    )
                }
            }
        )
    }

    var aiLegalNotice: String by mutableStateOf(aiLegalNotice)

    var aboveTextFieldContent: Boolean by mutableStateOf(aboveTextFieldContent)
}
