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
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.text.input.KeyboardActionHandler
import androidx.compose.foundation.text.input.clearText
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.CustomAccessibilityAction
import androidx.compose.ui.semantics.customActions
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import com.orange.ouds.app.R
import com.orange.ouds.app.ui.components.Variant
import com.orange.ouds.app.ui.utilities.Code
import com.orange.ouds.app.ui.utilities.LocalThemeDrawableResources
import com.orange.ouds.app.ui.utilities.ThemeDrawableResources
import com.orange.ouds.app.ui.utilities.appendHtml
import com.orange.ouds.app.ui.utilities.composable.AccessibilityAnnouncementLaunchedEffect
import com.orange.ouds.app.ui.utilities.composable.AppPreview
import com.orange.ouds.app.ui.utilities.composable.CustomContentDemo
import com.orange.ouds.app.ui.utilities.composable.CustomizationSwitchItem
import com.orange.ouds.app.ui.utilities.composable.CustomizationTextInput
import com.orange.ouds.app.ui.utilities.composable.DemoScreen
import com.orange.ouds.core.component.OudsAssistantChatInput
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
import com.orange.ouds.theme.OudsVersion

@OptIn(InternalOudsApi::class)
@Composable
fun AssistantChatInputDemoScreen() {
    val state = rememberAssistantChatInputDemoState()
    val themeDrawableResources = LocalThemeDrawableResources.current
    DemoScreen(
        description = stringResource(id = Variant.AssistantChatInput.descriptionRes),
        bottomSheetContent = { AssistantChatInputDemoBottomSheetContent(state = state) },
        codeSnippet = { assistantChatInputDemoCodeSnippet(state = state, themeDrawableResources = themeDrawableResources) },
        demoContent = { AssistantChatInputDemoContent(state = state) },
        version = OudsVersion.Component.AssistantChatInput
    )
}

@Composable
private fun AssistantChatInputDemoBottomSheetContent(state: AssistantChatInputDemoState) {
    with(state) {
        val extraCustomizations = listOf(
            chatInputCustomization(1) {
                CustomizationSwitchItem(
                    label = stringResource(R.string.app_components_chatInput_assistantChatInput_aboveTextFieldContent_tech),
                    checked = aboveTextFieldContent,
                    onCheckedChange = { aboveTextFieldContent = it }
                )
            },
            chatInputCustomization(10) {
                CustomizationTextInput(
                    applyTopPadding = true,
                    label = stringResource(R.string.app_components_chatInput_assistantChatInput_aiLegalNotice_tech),
                    value = aiLegalNotice,
                    onValueChange = { value -> aiLegalNotice = value }
                )
            }
        )
        BaseChatInputDemoBottomSheetContent(state = state, extraCustomizations = extraCustomizations)
    }
}

@Composable
private fun AssistantChatInputDemoContent(state: AssistantChatInputDemoState) {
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
        val bottomIconButtons = buildBottomIconButtons(state, themeDrawableResources)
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
        val onKeyboardAction: KeyboardActionHandler = { focusManager.clearFocus() }
        val chatInputSkeleton = if (skeleton) OudsSkeleton(rememberOudsSkeletonState()) else null
        val aboveTextFieldContentComposable = getAssistantChatInputContentOrNull(aboveTextFieldContent)

        if (annotatedText) {
            val helperTextHtml = stringResource(R.string.app_components_chatInput_annotatedHelperText_text)
            val annotatedHelperText = buildOudsAnnotatedHelperText {
                appendHtml(helperTextHtml)
            }
            OudsAssistantChatInput(
                modifier = modifier,
                textFieldState = textFieldState,
                onSend = onSend,
                label = label,
                placeholder = placeholder,
                maxLines = maxLines,
                aboveTextFieldContent = aboveTextFieldContentComposable,
                bottomIconButtons = bottomIconButtons,
                bottomContent = getChatInputContentOrNull(bottomContent),
                outlined = outlined,
                aiLegalNotice = aiLegalNotice.ifEmpty { null },
                loader = loader,
                enabled = enabled,
                readOnly = readOnly,
                error = chatInputError,
                helperText = annotatedHelperText,
                helperLink = chatInputHelperLink,
                constrainedMaxWidth = constrainedMaxWidth,
                onKeyboardAction = onKeyboardAction,
                skeleton = chatInputSkeleton
            )
        } else {
            OudsAssistantChatInput(
                modifier = modifier,
                textFieldState = textFieldState,
                onSend = onSend,
                label = label,
                placeholder = placeholder,
                maxLines = maxLines,
                aboveTextFieldContent = aboveTextFieldContentComposable,
                bottomIconButtons = bottomIconButtons,
                bottomContent = getChatInputContentOrNull(bottomContent),
                outlined = outlined,
                aiLegalNotice = aiLegalNotice.ifEmpty { null },
                loader = loader,
                enabled = enabled,
                readOnly = readOnly,
                error = chatInputError,
                helperText = helperText,
                helperLink = chatInputHelperLink,
                constrainedMaxWidth = constrainedMaxWidth,
                onKeyboardAction = onKeyboardAction,
                skeleton = chatInputSkeleton
            )
        }
    }
}

private fun getAssistantChatInputContentOrNull(contentActivated: Boolean): @Composable (OudsChatInputScope.() -> Unit)? =
    if (contentActivated) getAssistantChatInputContent() else null

private fun getAssistantChatInputContent(): @Composable (OudsChatInputScope.() -> Unit) = {
    CustomContentDemo(modifier = Modifier.height(40.dp), enabled = state != OudsChatInputState.Disabled)
}

private fun Code.Builder.assistantChatInputDemoCodeSnippet(state: AssistantChatInputDemoState, themeDrawableResources: ThemeDrawableResources) {
    with(state) {
        functionCall("OudsAssistantChatInput") {
            baseChatInputCodeSnippetArguments(state, themeDrawableResources)
            if (aiLegalNotice.isNotEmpty()) {
                typedArgument("aiLegalNotice", aiLegalNotice)
            }
            if (aboveTextFieldContent) {
                lambdaArgument("aboveTextFieldContent") {
                    comment("Custom content")
                }
            }
        }
    }
}

@PreviewLightDark
@Composable
private fun PreviewAssistantChatInputDemoScreen() = AppPreview {
    AssistantChatInputDemoScreen()
}
