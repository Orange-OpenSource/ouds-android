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

import androidx.annotation.StringRes
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import com.orange.ouds.app.R
import com.orange.ouds.app.ui.components.chatinput.BaseChatInputDemoState.Companion.maxLinesDemoValues
import com.orange.ouds.app.ui.components.constrainedMaxWidthArgument
import com.orange.ouds.app.ui.components.contentDescriptionArgument
import com.orange.ouds.app.ui.components.enabledArgument
import com.orange.ouds.app.ui.components.errorArgument
import com.orange.ouds.app.ui.components.helperTextArgument
import com.orange.ouds.app.ui.components.labelArgument
import com.orange.ouds.app.ui.components.onClickArgument
import com.orange.ouds.app.ui.components.painterArgument
import com.orange.ouds.app.ui.components.readOnlyArgument
import com.orange.ouds.app.ui.components.skeletonArgument
import com.orange.ouds.app.ui.components.tintedArgument
import com.orange.ouds.app.ui.utilities.FunctionCall
import com.orange.ouds.app.ui.utilities.ThemeDrawableResources
import com.orange.ouds.app.ui.utilities.composable.CustomizationDropdownMenu
import com.orange.ouds.app.ui.utilities.composable.CustomizationDropdownMenuItem
import com.orange.ouds.app.ui.utilities.composable.CustomizationFilterChip
import com.orange.ouds.app.ui.utilities.composable.CustomizationFilterChips
import com.orange.ouds.app.ui.utilities.composable.CustomizationSwitchItem
import com.orange.ouds.app.ui.utilities.composable.CustomizationTextInput
import com.orange.ouds.app.ui.utilities.rememberUntintedIconPainter
import com.orange.ouds.core.component.OudsChatInputBottomIconButton
import com.orange.ouds.core.component.OudsChatInputMaxLines
import com.orange.ouds.core.component.OudsTextInputHelperLink
import com.orange.ouds.core.component.OudsTextInputLoader
import com.orange.ouds.foundation.extensions.toSentenceCase

data class ChatInputCustomization(val index: Int, val content: @Composable () -> Unit)

fun chatInputCustomization(index: Int, content: @Composable () -> Unit) = ChatInputCustomization(index, content)

@Composable
fun BaseChatInputDemoBottomSheetContent(state: BaseChatInputDemoState, extraCustomizations: List<ChatInputCustomization> = emptyList()) {
    val customizations: MutableList<@Composable () -> Unit> = mutableListOf(
        { ChatInputMaxLinesCustomization(state = state) },
        { ChatInputBottomIconButtonCountCustomization(state = state) },
        { ChatInputBottomContentCustomization(state = state) },
        { ChatInputOutlinedCustomization(state = state) },
        { ChatInputLoaderCustomization(state = state) },
        { ChatInputEnabledCustomization(state = state) },
        { ChatInputReadOnlyCustomization(state = state) },
        { ChatInputLastBottomIconAppearanceCustomization(state = state) },
        { ChatInputErrorCustomization(state = state) },
        { ChatInputErrorMessageCustomization(state = state) },
        { ChatInputLabelCustomization(state = state) },
        { ChatInputPlaceholderCustomization(state = state) },
        { ChatInputHelperTextCustomization(state = state) },
        { ChatInputHelperLinkCustomization(state = state) },
        { ChatInputConstrainedMaxWidthCustomization(state = state) },
        { ChatInputAnnotatedTextCustomization(state = state) },
        { ChatInputSkeletonCustomization(state = state) }
    )
    extraCustomizations.sortedBy { it.index }.forEach { (index, content) ->
        customizations.add(minOf(index, customizations.count()), content)
    }
    customizations.forEach { it() }
}

@Composable
private fun ChatInputMaxLinesCustomization(state: BaseChatInputDemoState) {
    with(state) {
        CustomizationDropdownMenu(
            applyTopPadding = false,
            label = stringResource(id = R.string.app_components_chatInput_maxLines_tech),
            items = maxLinesDemoValues.map {
                CustomizationDropdownMenuItem(label = it.toString())
            },
            selectedItemIndex = maxLinesDemoValues.indexOfFirst { it == maxLines },
            onSelectionChange = { maxLines = maxLinesDemoValues[it] }
        )
    }
}

@Composable
private fun ChatInputBottomIconButtonCountCustomization(state: BaseChatInputDemoState) {
    with(state) {
        val bottomActionCountOptions = (BaseChatInputDemoState.MinBottomIconButtonCount..BaseChatInputDemoState.MaxBottomIconButtonCount).toList()
        CustomizationFilterChips(
            applyTopPadding = true,
            label = stringResource(R.string.app_components_chatInput_bottomIconButtonCount_tech),
            chipLabels = bottomActionCountOptions.map { it.toString() },
            selectedChipIndex = bottomActionCountOptions.indexOf(bottomIconButtonCount),
            onSelectionChange = { index -> bottomIconButtonCount = bottomActionCountOptions[index] }
        )
    }
}

@Composable
private fun ChatInputBottomContentCustomization(state: BaseChatInputDemoState) {
    with(state) {
        CustomizationSwitchItem(
            label = stringResource(R.string.app_components_common_bottomContent_tech),
            checked = bottomContent,
            onCheckedChange = { bottomContent = it }
        )
    }
}

@Composable
private fun ChatInputOutlinedCustomization(state: BaseChatInputDemoState) {
    with(state) {
        CustomizationSwitchItem(
            label = stringResource(R.string.app_components_common_outlined_tech),
            checked = outlined,
            onCheckedChange = { outlined = it },
        )
    }
}

@Composable
private fun ChatInputLoaderCustomization(state: BaseChatInputDemoState) {
    with(state) {
        CustomizationSwitchItem(
            label = stringResource(R.string.app_components_common_loader_tech),
            checked = hasLoader,
            onCheckedChange = { hasLoader = it },
            enabled = loaderSwitchEnabled
        )
    }
}

@Composable
private fun ChatInputEnabledCustomization(state: BaseChatInputDemoState) {
    with(state) {
        CustomizationSwitchItem(
            label = stringResource(R.string.app_common_enabled_tech),
            checked = enabled,
            onCheckedChange = { enabled = it },
            enabled = enabledSwitchEnabled
        )
    }
}

@Composable
private fun ChatInputReadOnlyCustomization(state: BaseChatInputDemoState) {
    with(state) {
        CustomizationSwitchItem(
            label = stringResource(R.string.app_components_common_readOnly_tech),
            checked = readOnly,
            onCheckedChange = { readOnly = it },
            enabled = readOnlySwitchEnabled
        )
    }
}

@Composable
private fun ChatInputLastBottomIconAppearanceCustomization(state: BaseChatInputDemoState) {
    with(state) {
        CustomizationFilterChips(
            applyTopPadding = true,
            label = stringResource(R.string.app_components_chatInput_lastBottomIconAction_tech),
            chips = BaseChatInputDemoState.IconAppearance.entries.map {
                CustomizationFilterChip(
                    label = it.name.toSentenceCase(),
                    enabled = lastBottomIconButtonSettingsEnabled
                )
            },
            selectedChipIndex = BaseChatInputDemoState.IconAppearance.entries.indexOf(lastBottomIconAppearance),
            onSelectionChange = { index -> lastBottomIconAppearance = BaseChatInputDemoState.IconAppearance.entries[index] }
        )
    }
}

@Composable
private fun ChatInputErrorCustomization(state: BaseChatInputDemoState) {
    with(state) {
        CustomizationSwitchItem(
            label = stringResource(R.string.app_components_common_error_tech),
            checked = error,
            onCheckedChange = { error = it },
            enabled = errorSwitchEnabled
        )
    }
}

@Composable
private fun ChatInputErrorMessageCustomization(state: BaseChatInputDemoState) {
    with(state) {
        CustomizationTextInput(
            applyTopPadding = true,
            label = stringResource(R.string.app_components_common_errorMessage_tech),
            value = errorMessage,
            onValueChange = { value -> errorMessage = value },
            enabled = errorMessageTextInputEnabled,
            helperText = stringResource(id = R.string.app_components_common_annotatedTextHelperText_tech)
        )
    }
}

@Composable
private fun ChatInputLabelCustomization(state: BaseChatInputDemoState) {
    with(state) {
        CustomizationTextInput(
            applyTopPadding = true,
            label = stringResource(R.string.app_components_common_label_tech),
            value = label,
            onValueChange = { value -> label = value }
        )
    }
}

@Composable
private fun ChatInputPlaceholderCustomization(state: BaseChatInputDemoState) {
    with(state) {
        CustomizationTextInput(
            applyTopPadding = true,
            label = stringResource(R.string.app_components_common_placeholder_tech),
            value = placeholder,
            onValueChange = { value -> placeholder = value }
        )
    }
}

@Composable
private fun ChatInputHelperTextCustomization(state: BaseChatInputDemoState) {
    with(state) {
        CustomizationTextInput(
            applyTopPadding = true,
            label = stringResource(R.string.app_components_common_helperText_tech),
            value = helperText,
            onValueChange = { value -> helperText = value },
            enabled = helperTextTextInputEnabled,
            helperText = stringResource(id = R.string.app_components_common_annotatedTextHelperText_tech)
        )
    }
}

@Composable
private fun ChatInputHelperLinkCustomization(state: BaseChatInputDemoState) {
    with(state) {
        CustomizationTextInput(
            applyTopPadding = true,
            label = stringResource(R.string.app_components_common_helperLink_tech),
            value = helperLink,
            onValueChange = { value -> helperLink = value }
        )
    }
}

@Composable
private fun ChatInputConstrainedMaxWidthCustomization(state: BaseChatInputDemoState) {
    with(state) {
        CustomizationSwitchItem(
            label = stringResource(R.string.app_components_common_constrainedMaxWidth_tech),
            checked = constrainedMaxWidth,
            onCheckedChange = { constrainedMaxWidth = it },
        )
    }
}

@Composable
private fun ChatInputAnnotatedTextCustomization(state: BaseChatInputDemoState) {
    with(state) {
        CustomizationSwitchItem(
            label = stringResource(id = R.string.app_components_common_annotatedText_tech),
            checked = annotatedText,
            onCheckedChange = { annotatedText = it }
        )
    }
}

@Composable
private fun ChatInputSkeletonCustomization(state: BaseChatInputDemoState) {
    with(state) {
        CustomizationSwitchItem(
            label = stringResource(R.string.app_components_common_skeleton_tech),
            checked = skeleton,
            onCheckedChange = { skeleton = it }
        )
    }
}

@Composable
fun buildBottomIconButtons(
    state: BaseChatInputDemoState,
    themeDrawableResources: ThemeDrawableResources
): List<OudsChatInputBottomIconButton> {
    return mutableListOf<OudsChatInputBottomIconButton>().apply {
        for (i in BaseChatInputDemoState.MinBottomIconButtonCount until state.bottomIconButtonCount) {
            val tinted = i != state.bottomIconButtonCount - 1 || state.lastBottomIconAppearance == BaseChatInputDemoState.IconAppearance.Tinted
            add(
                OudsChatInputBottomIconButton(
                    painter = if (tinted) painterResource(id = themeDrawableResources.tipsAndTricks) else rememberUntintedIconPainter(),
                    contentDescription = getBottomIconButtonContentDescriptionResId(i)?.let { stringResource(it) }.orEmpty(),
                    onClick = {},
                    tinted = tinted
                )
            )
        }
    }
}

@StringRes
fun getBottomIconButtonContentDescriptionResId(index: Int): Int? {
    return when (index) {
        0 -> R.string.app_components_chatInput_firstBottomIconButton_a11y
        1 -> R.string.app_components_chatInput_secondBottomIconButton_a11y
        2 -> R.string.app_components_chatInput_thirdBottomIconButton_a11y
        else -> null
    }
}

fun FunctionCall.Builder.baseChatInputCodeSnippetArguments(state: BaseChatInputDemoState, themeDrawableResources: ThemeDrawableResources) {
    with(state) {
        functionCallArgument("textFieldState", "rememberTextFieldState")
        lambdaArgument("onSend") {
            comment("Handle send action")
        }
        if (label.isNotEmpty()) labelArgument(label)
        if (placeholder.isNotEmpty()) typedArgument("placeholder", placeholder)
        if (maxLines != OudsChatInputMaxLines) typedArgument("maxLines", maxLines)
        if (bottomIconButtonCount > 0) {
            functionCallArgument("bottomIconButtons", "listOf") {
                for (i in BaseChatInputDemoState.MinBottomIconButtonCount until bottomIconButtonCount) {
                    val tinted = i != bottomIconButtonCount - 1 || lastBottomIconAppearance == BaseChatInputDemoState.IconAppearance.Tinted
                    val contentDescriptionResId = getBottomIconButtonContentDescriptionResId(i)
                    functionCallArgument(null, "OudsChatInputBottomIconButton") {
                        painterArgument(if (tinted) themeDrawableResources.tipsAndTricks else R.drawable.ic_untinted_square)
                        contentDescriptionResId?.let { contentDescriptionArgument(contentDescriptionResId) }
                        onClickArgument()
                        if (!tinted) tintedArgument(false)
                    }
                }
            }
        }
        if (bottomContent) {
            lambdaArgument("bottomContent") {
                comment("Custom bottom content")
            }
        }
        typedArgument("outlined", outlined)
        if (hasLoader) {
            constructorCallArgument<OudsTextInputLoader>("loader") {
                typedArgument("progress", null)
            }
        }
        if (!enabled) enabledArgument(false)
        if (readOnly) readOnlyArgument(true)
        if (error) errorArgument(errorMessage, annotatedText)
        helperTextArgument(helperText, annotatedText)
        if (helperLink.isNotEmpty()) {
            constructorCallArgument<OudsTextInputHelperLink>("helperLink") {
                typedArgument("text", helperLink)
                onClickArgument {
                    comment("Do something")
                }
            }
        }
        if (constrainedMaxWidth) constrainedMaxWidthArgument(true)
        lambdaArgument("onKeyboardAction") {
            functionCall("focusManager.clearFocus")
        }
        if (skeleton) skeletonArgument()
    }
}
