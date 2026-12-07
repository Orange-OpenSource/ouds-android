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

import android.widget.Toast
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.KeyboardActionHandler
import androidx.compose.foundation.text.input.clearText
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.CustomAccessibilityAction
import androidx.compose.ui.semantics.customActions
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.tooling.preview.PreviewLightDark
import com.orange.ouds.app.R
import com.orange.ouds.app.ui.components.Component
import com.orange.ouds.app.ui.components.chatinput.ChatInputDemoState.Companion.maxLinesDemoValues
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
import com.orange.ouds.app.ui.utilities.Code
import com.orange.ouds.app.ui.utilities.LocalThemeDrawableResources
import com.orange.ouds.app.ui.utilities.ThemeDrawableResources
import com.orange.ouds.app.ui.utilities.appendHtml
import com.orange.ouds.app.ui.utilities.composable.AccessibilityAnnouncementLaunchedEffect
import com.orange.ouds.app.ui.utilities.composable.AppPreview
import com.orange.ouds.app.ui.utilities.composable.CustomContentDemo
import com.orange.ouds.app.ui.utilities.composable.CustomizationFilterChip
import com.orange.ouds.app.ui.utilities.composable.CustomizationFilterChips
import com.orange.ouds.app.ui.utilities.composable.CustomizationSwitchItem
import com.orange.ouds.app.ui.utilities.composable.CustomizationTextInput
import com.orange.ouds.app.ui.utilities.composable.DemoScreen
import com.orange.ouds.app.ui.utilities.rememberUntintedIconPainter
import com.orange.ouds.core.component.OudsChatInput
import com.orange.ouds.core.component.OudsChatInputBottomIconButton
import com.orange.ouds.core.component.OudsChatInputMaxLines
import com.orange.ouds.core.component.OudsChatInputScope
import com.orange.ouds.core.component.OudsChatInputState
import com.orange.ouds.core.component.OudsSkeleton
import com.orange.ouds.core.component.OudsTextInputHelperLink
import com.orange.ouds.core.component.OudsTextInputLoader
import com.orange.ouds.core.component.common.OudsError
import com.orange.ouds.core.component.common.text.buildOudsAnnotatedErrorMessage
import com.orange.ouds.core.component.common.text.buildOudsAnnotatedHelperText
import com.orange.ouds.core.component.rememberOudsSkeletonState
import com.orange.ouds.foundation.InternalOudsApi
import com.orange.ouds.foundation.extensions.toSentenceCase
import com.orange.ouds.theme.OudsVersion

@OptIn(InternalOudsApi::class)
@Composable
fun ChatInputDemoScreen() {
    val state = rememberChatInputDemoState()
    val themeDrawableResources = LocalThemeDrawableResources.current
    DemoScreen(
        description = stringResource(id = Component.ChatInput.descriptionRes),
        bottomSheetContent = { ChatInputDemoBottomSheetContent(state = state) },
        codeSnippet = { chatInputDemoCodeSnippet(state = state, themeDrawableResources = themeDrawableResources) },
        demoContent = { ChatInputDemoContent(state = state) },
        version = OudsVersion.Component.ChatInput
    )
}

@Composable
private fun ChatInputDemoBottomSheetContent(state: ChatInputDemoState) {
    with(state) {
        CustomizationFilterChips(
            applyTopPadding = true,
            label = stringResource(R.string.app_components_chatInput_maxLines_tech),
            chipLabels = maxLinesDemoValues.map { it.toString() },
            selectedChipIndex = maxLinesDemoValues.indexOf(maxLines),
            onSelectionChange = { index -> maxLines = maxLinesDemoValues[index] }
        )
        val bottomActionCountOptions = (ChatInputDemoState.MinBottomIconButtonCount..ChatInputDemoState.MaxBottomIconButtonCount).toList()
        CustomizationFilterChips(
            applyTopPadding = true,
            label = stringResource(R.string.app_components_chatInput_bottomIconButtonCount_tech),
            chipLabels = bottomActionCountOptions.map { it.toString() },
            selectedChipIndex = bottomActionCountOptions.indexOf(bottomIconButtonCount),
            onSelectionChange = { index -> bottomIconButtonCount = bottomActionCountOptions[index] }
        )
        CustomizationSwitchItem(
            label = stringResource(R.string.app_components_common_bottomContent_tech),
            checked = bottomContent,
            onCheckedChange = { bottomContent = it }
        )
        CustomizationSwitchItem(
            label = stringResource(R.string.app_components_common_outlined_tech),
            checked = outlined,
            onCheckedChange = { outlined = it },
        )
        CustomizationSwitchItem(
            label = stringResource(R.string.app_components_common_loader_tech),
            checked = hasLoader,
            onCheckedChange = { hasLoader = it },
            enabled = loaderSwitchEnabled
        )
        CustomizationSwitchItem(
            label = stringResource(R.string.app_common_enabled_tech),
            checked = enabled,
            onCheckedChange = { enabled = it },
            enabled = enabledSwitchEnabled
        )
        CustomizationSwitchItem(
            label = stringResource(R.string.app_components_common_readOnly_tech),
            checked = readOnly,
            onCheckedChange = { readOnly = it },
            enabled = readOnlySwitchEnabled
        )
        CustomizationFilterChips(
            applyTopPadding = true,
            label = stringResource(R.string.app_components_chatInput_lastBottomIconAction_tech),
            chips = ChatInputDemoState.IconAppearance.entries.map {
                CustomizationFilterChip(
                    label = it.name.toSentenceCase(),
                    enabled = lastBottomIconButtonSettingsEnabled
                )
            },
            selectedChipIndex = ChatInputDemoState.IconAppearance.entries.indexOf(lastBottomIconAppearance),
            onSelectionChange = { index -> lastBottomIconAppearance = ChatInputDemoState.IconAppearance.entries[index] }
        )
        CustomizationSwitchItem(
            label = stringResource(R.string.app_components_common_error_tech),
            checked = error,
            onCheckedChange = { error = it },
            enabled = errorSwitchEnabled
        )
        CustomizationTextInput(
            applyTopPadding = true,
            label = stringResource(R.string.app_components_common_errorMessage_tech),
            value = errorMessage,
            onValueChange = { value -> errorMessage = value },
            enabled = errorMessageTextInputEnabled,
            helperText = stringResource(id = R.string.app_components_common_annotatedTextHelperText_tech)
        )
        CustomizationTextInput(
            applyTopPadding = true,
            label = stringResource(R.string.app_components_common_label_tech),
            value = label,
            onValueChange = { value -> label = value }
        )
        CustomizationTextInput(
            applyTopPadding = true,
            label = stringResource(R.string.app_components_common_placeholder_tech),
            value = placeholder,
            onValueChange = { value -> placeholder = value }
        )
        CustomizationTextInput(
            applyTopPadding = true,
            label = stringResource(R.string.app_components_common_helperText_tech),
            value = helperText,
            onValueChange = { value -> helperText = value },
            enabled = helperTextTextInputEnabled,
            helperText = stringResource(id = R.string.app_components_common_annotatedTextHelperText_tech)
        )
        CustomizationTextInput(
            applyTopPadding = true,
            label = stringResource(R.string.app_components_common_helperLink_tech),
            value = helperLink,
            onValueChange = { value -> helperLink = value }
        )
        CustomizationSwitchItem(
            label = stringResource(R.string.app_components_common_constrainedMaxWidth_tech),
            checked = constrainedMaxWidth,
            onCheckedChange = { constrainedMaxWidth = it },
        )
        CustomizationSwitchItem(
            label = stringResource(id = R.string.app_components_common_annotatedText_tech),
            checked = annotatedText,
            onCheckedChange = { annotatedText = it }
        )
        CustomizationSwitchItem(
            label = stringResource(R.string.app_components_common_skeleton_tech),
            checked = skeleton,
            onCheckedChange = { skeleton = it }
        )
    }
}

@Composable
private fun ChatInputDemoContent(state: ChatInputDemoState) {
    with(state) {
        val context = LocalContext.current
        val accessibilityActionLabel = stringResource(R.string.app_components_chatInput_sendTheMessage_a11y)
        val toastText = stringResource(R.string.app_components_chatInput_messageSent_a11y)
        val onSend = {
            Toast.makeText(context, toastText, Toast.LENGTH_SHORT).show()
            textFieldState.clearText()
        }
        val modifier = Modifier.semantics {
            if (textFieldState.text.isNotBlank()) {
                customActions = listOf(
                    CustomAccessibilityAction(label = accessibilityActionLabel) {
                        onSend()
                        true
                    }
                )
            }
        }
        val themeDrawableResources = LocalThemeDrawableResources.current
        val focusManager = LocalFocusManager.current
        val bottomIconButtons = mutableListOf<OudsChatInputBottomIconButton>().apply {
            for (i in ChatInputDemoState.MinBottomIconButtonCount until bottomIconButtonCount) {
                val tinted = i != bottomIconButtonCount - 1 || lastBottomIconAppearance == ChatInputDemoState.IconAppearance.Tinted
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
        val loader = if (hasLoader) OudsTextInputLoader(null) else null
        val chatInputError = when {
            error && annotatedText -> {
                val errorHtml = stringResource(R.string.app_components_chatInput_annotatedErrorMessage_text)
                OudsError(buildOudsAnnotatedErrorMessage {
                    appendHtml(errorHtml)
                })
            }
            error -> OudsError(errorMessage)
            else -> null
        }

        AccessibilityAnnouncementLaunchedEffect(chatInputError)

        val chatInputHelperLink = if (helperLink.isNotEmpty()) OudsTextInputHelperLink(text = helperLink, onClick = { }) else null
        val keyboardOptions = KeyboardOptions(
            imeAction = ImeAction.Send
        )
        val onKeyboardAction: KeyboardActionHandler = { _ ->
            focusManager.clearFocus()
            if (textFieldState.text.isNotBlank()) {
                onSend()
            }
        }
        val chatInputSkeleton = if (skeleton) OudsSkeleton(rememberOudsSkeletonState()) else null
        if (annotatedText) {
            val helperTextHtml = stringResource(R.string.app_components_chatInput_annotatedHelperText_text)
            val annotatedHelperText = buildOudsAnnotatedHelperText {
                appendHtml(helperTextHtml)
            }
            OudsChatInput(
                modifier = modifier,
                textFieldState = textFieldState,
                onSend = onSend,
                label = label,
                placeholder = placeholder,
                maxLines = maxLines,
                bottomIconButtons = bottomIconButtons,
                bottomContent = getChatInputContentOrNull(bottomContent),
                outlined = outlined,
                loader = loader,
                enabled = enabled,
                readOnly = readOnly,
                error = chatInputError,
                helperText = annotatedHelperText,
                helperLink = chatInputHelperLink,
                constrainedMaxWidth = constrainedMaxWidth,
                keyboardOptions = keyboardOptions,
                onKeyboardAction = onKeyboardAction,
                skeleton = chatInputSkeleton
            )
        } else {
            OudsChatInput(
                modifier = modifier,
                textFieldState = textFieldState,
                onSend = onSend,
                label = label,
                placeholder = placeholder,
                maxLines = maxLines,
                bottomIconButtons = bottomIconButtons,
                bottomContent = getChatInputContentOrNull(bottomContent),
                outlined = outlined,
                loader = loader,
                enabled = enabled,
                readOnly = readOnly,
                error = chatInputError,
                helperText = helperText,
                helperLink = chatInputHelperLink,
                constrainedMaxWidth = constrainedMaxWidth,
                keyboardOptions = keyboardOptions,
                onKeyboardAction = onKeyboardAction,
                skeleton = chatInputSkeleton
            )
        }
    }
}

fun getChatInputContentOrNull(contentActivated: Boolean): @Composable (OudsChatInputScope.() -> Unit)? =
    if (contentActivated) getChatInputContent() else null

fun getChatInputContent(): @Composable (OudsChatInputScope.() -> Unit) = {
    CustomContentDemo(enabled = state != OudsChatInputState.Disabled)
}

private fun getBottomIconButtonContentDescriptionResId(index: Int): Int? {
    return when (index) {
        0 -> R.string.app_components_chatInput_firstBottomIconButton_a11y
        1 -> R.string.app_components_chatInput_secondBottomIconButton_a11y
        2 -> R.string.app_components_chatInput_thirdBottomIconButton_a11y
        else -> null
    }
}

private fun Code.Builder.chatInputDemoCodeSnippet(state: ChatInputDemoState, themeDrawableResources: ThemeDrawableResources) {
    with(state) {
        functionCall("OudsChatInput") {
            functionCallArgument("textFieldState", "rememberTextFieldState")
            lambdaArgument("onSend") {
                comment("Handle send action")
            }
            if (label.isNotEmpty()) labelArgument(label)
            if (placeholder.isNotEmpty()) typedArgument("placeholder", placeholder)
            if (maxLines != OudsChatInputMaxLines) typedArgument("maxLines", maxLines)
            if (bottomIconButtonCount > 0) {
                functionCallArgument("bottomIconButtons", "listOf") {
                    for (i in ChatInputDemoState.MinBottomIconButtonCount until bottomIconButtonCount) {
                        val tinted = i != bottomIconButtonCount - 1 || lastBottomIconAppearance == ChatInputDemoState.IconAppearance.Tinted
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
}

@PreviewLightDark
@Composable
private fun PreviewChatInputDemoScreen() = AppPreview {
    ChatInputDemoScreen()
}
