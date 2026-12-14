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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.listSaver
import androidx.compose.runtime.setValue
import com.orange.ouds.core.component.OudsChatInputMaxLines

open class BaseChatInputDemoState(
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
    skeleton: Boolean
) {

    companion object {

        const val MinBottomIconButtonCount = 0
        const val MaxBottomIconButtonCount = 3

        val maxLinesDemoValues = (2..OudsChatInputMaxLines).toList()

        val Saver = listSaver(
            save = { state ->
                with(state) {
                    listOf(
                        with(TextFieldState.Saver) { save(textFieldState) },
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
                    )
                }
            },
            restore = { list: List<Any?> ->
                val textFieldState = list[0]?.let { TextFieldState.Saver.restore(it) }
                BaseChatInputDemoState(
                    textFieldState as TextFieldState,
                    list[1] as String,
                    list[2] as String,
                    list[3] as Int,
                    list[4] as Int,
                    list[5] as Boolean,
                    list[6] as Boolean,
                    list[7] as Boolean,
                    list[8] as Boolean,
                    list[9] as Boolean,
                    list[10] as IconAppearance,
                    list[11] as Boolean,
                    list[12] as String,
                    list[13] as String,
                    list[14] as String,
                    list[15] as Boolean,
                    list[16] as Boolean,
                    list[17] as Boolean
                )
            }
        )
    }

    var textFieldState: TextFieldState by mutableStateOf(textFieldState)

    var label: String by mutableStateOf(label)

    var maxLines: Int by mutableIntStateOf(maxLines)

    var placeholder: String by mutableStateOf(placeholder)

    var bottomIconButtonCount: Int by mutableIntStateOf(bottomIconButtonCount)

    var bottomContent: Boolean by mutableStateOf(bottomContent)

    var outlined: Boolean by mutableStateOf(outlined)

    var lastBottomIconAppearance: IconAppearance by mutableStateOf(lastBottomIconAppearance)

    val lastBottomIconButtonSettingsEnabled: Boolean
        get() = bottomIconButtonCount > 0

    var error: Boolean by mutableStateOf(error)

    var errorMessage: String by mutableStateOf(errorMessage)

    var hasLoader: Boolean by mutableStateOf(hasLoader)

    var enabled: Boolean by mutableStateOf(enabled)

    var readOnly: Boolean by mutableStateOf(readOnly)

    var helperText: String by mutableStateOf(helperText)

    var helperLink: String by mutableStateOf(helperLink)

    var constrainedMaxWidth: Boolean by mutableStateOf(constrainedMaxWidth)

    var annotatedText: Boolean by mutableStateOf(annotatedText)

    var skeleton: Boolean by mutableStateOf(skeleton)

    val enabledSwitchEnabled: Boolean
        get() = !error && !hasLoader

    val errorSwitchEnabled: Boolean
        get() = !readOnly && !hasLoader && enabled

    val errorMessageTextInputEnabled: Boolean
        get() = error && !annotatedText

    val readOnlySwitchEnabled: Boolean
        get() = !error && !hasLoader

    val loaderSwitchEnabled: Boolean
        get() = enabled && !readOnly && !error && textFieldState.text.isNotEmpty()

    val helperTextTextInputEnabled: Boolean
        get() = !annotatedText

    enum class IconAppearance {
        Tinted, Untinted
    }
}
