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

package com.orange.ouds.core.component

import android.content.res.Configuration.UI_MODE_NIGHT_YES
import android.content.res.Configuration.UI_MODE_TYPE_NORMAL
import androidx.compose.foundation.interaction.Interaction
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.InputTransformation
import androidx.compose.foundation.text.input.KeyboardActionHandler
import androidx.compose.foundation.text.input.OutputTransformation
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.text.TextLayoutResult
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.Dp
import com.orange.ouds.core.component.common.OudsError
import com.orange.ouds.core.component.common.aiBorder
import com.orange.ouds.core.component.common.text.OudsAnnotatedHelperText
import com.orange.ouds.core.extensions.collectInteractionStateAsState
import com.orange.ouds.core.theme.LocalSkeleton
import com.orange.ouds.core.theme.OudsTheme
import com.orange.ouds.core.utilities.OudsPreview
import com.orange.ouds.core.utilities.OudsPreviewDevice
import com.orange.ouds.core.utilities.OudsPreviewLightDark
import com.orange.ouds.core.utilities.OudsPreviewableComponent
import com.orange.ouds.core.utilities.PreviewCustomContent
import com.orange.ouds.core.utilities.PreviewEnumEntries
import com.orange.ouds.core.utilities.PreviewPaddingDefault
import com.orange.ouds.core.utilities.buildPreviewAnnotatedErrorMessage
import com.orange.ouds.core.utilities.buildPreviewAnnotatedHelperText
import com.orange.ouds.core.utilities.getPreviewTheme
import com.orange.ouds.core.utilities.mapSettings
import com.orange.ouds.core.utilities.rememberRainbowHeartPainter
import com.orange.ouds.foundation.utilities.BasicPreviewParameterProvider
import com.orange.ouds.theme.OudsThemeContract
import com.orange.ouds.theme.OudsThemeSettings

private const val ComponentName = "OudsAssistantChatInput"

// TODO Add design guideline link when available
/**
 * Assistant chat input is a UI element designed for interacting with AI assistants through a conversational interface. It combines a text entry area with
 * multiple contextual actions, such as voice input, audio recording, and additional options, allowing users to interact with the AI through multiple input
 * methods and functionalities.
 *
 * Rounded corners can be enabled or disabled using [OudsThemeSettings.roundedCornerChatInputs] property in the settings of the theme provided when calling
 * the [com.orange.ouds.core.theme.OudsTheme] method.
 *
 * An overload accepting annotated types is available for rich text formatting.
 *
 * > Design name: Assistant Chat Input
 *
 * > Design version: 1.0.0
 *
 * @param textFieldState The editable text state of the assistant chat input, including both the text itself and position of the cursor or selection.
 * @param onSend Callback invoked when the send button is clicked.
 * @param modifier [Modifier] applied to the assistant chat input.
 * @param label Label of the assistant chat input. It describes the purpose of the input.
 * @param placeholder Text displayed when the assistant chat input is empty. It provides a hint or guidance inside the field to suggest expected input.
 * @param maxLines The maximum height in terms of maximum number of visible lines. Must be between 2 and [OudsChatInputMaxLines] (inclusive). Values greater
 *   than [OudsChatInputMaxLines] will be capped at [OudsChatInputMaxLines].
 * @param aboveTextFieldContent Optional custom content displayed above the entry area.
 * @param bottomIconButtons The [OudsChatInputBottomIconButton] displayed at the bottom of the assistant chat input for additional customizable options.
 *   These actions are limited to three.
 * @param bottomContent Optional custom content displayed at the bottom of the assistant chat input. It will appear between bottom icon buttons and the send
 *   action button.
 * @param enabled Controls the enabled state of the assistant chat input. When `false`, this assistant chat input will not be focusable and will not react to
 *   input events. True by default.
 * @param readOnly Controls the read-only state of the assistant chat input. When `true`, the text is visible but not editable.
 *   False by default.
 * @param loader An optional loading progress indicator displayed in the assistant chat input to indicate an ongoing operation.
 * @param outlined Controls the style of the assistant chat input. When `true`, it displays a minimalist input with a transparent background and a visible
 *   stroke outlining the field.
 * @param aiLegalNotice An optional legal notice displayed above the assistant chat input. Use it to communicate relevant information about the assistant.
 *   Keep the copy concise: the supplied notice is a single-line, truncated text layer. Longer legal information should be available elsewhere in the experience.
 * @param error Optional [OudsError] to indicate that the user input does not meet validation rules or expected formatting. Pass `null` if there is no error.
 * @param helperText An annotated helper text displayed below the assistant chat input. It conveys additional information about the input field, such as how
 *   it will be used. It should ideally only take up a single line, though it may wrap to multiple lines if required.
 * @param helperLink An optional helper link displayed below or in place of the helper text.
 * @param constrainedMaxWidth When `true`, the assistant chat input width is constrained to a maximum value defined by the design system.
 *   When `false`, no specific width constraint is applied, allowing the component to size itself or follow external modifiers.
 *   Defaults to `false`.
 * @param keyboardOptions Software keyboard options that contain configurations such as [KeyboardType] and [ImeAction].
 * @param onKeyboardAction Called when the user presses the action button in the input method editor (IME), or by pressing the enter key on a hardware keyboard.
 *   By default, this parameter is null, and would execute the default behavior for a received IME Action e.g., [ImeAction.Done] would close the keyboard,
 *   [ImeAction.Next] would switch the focus to the next focusable item on the screen.
 * @param onTextLayout Callback that is executed when the text layout becomes queryable. The callback receives a function that returns a [TextLayoutResult] if
 *   the layout can be calculated, or null if it cannot. The function reads the layout result from a snapshot state object, and will invalidate its caller when
 *   the layout result changes. A [TextLayoutResult] object contains paragraph information, size of the text, baselines and other details. The callback can be
 *   used to add additional decoration or functionality to the text. For example, to draw a cursor or selection around the text. [Density] scope is the one that
 *   was used while creating the given text layout.
 * @param inputTransformation An optional [InputTransformation] that will be used to transform changes to the [TextFieldState] made by the user. The transformation
 *   will be applied to changes made by hardware and software keyboard events, pasting or dropping text, accessibility services, and tests. The transformation
 *   will _not_ be applied when changing the [textFieldState] programmatically, or when the transformation is changed. If the transformation is changed on an
 *   existing text field, it will be applied to the next user edit. The transformation will not immediately affect the current [textFieldState].
 * @param outputTransformation An optional [OutputTransformation] that transforms how the contents of the text field are presented.
 * @param interactionSource An optional hoisted [MutableInteractionSource] for observing and emitting [Interaction]s for this assistant chat input. Note that
 *   if `null` is provided, interactions will still happen internally.
 * @param skeleton A placeholder state of the component used when the content is not yet available (while loading). The component shows the correct visual
 *   structure but with placeholder elements (grey or shimmering blocks) instead of actual content.
 *   Can be set directly or inherited from [OudsSkeletonProvider]. See [OudsSkeleton] class documentation for all approaches.
 *
 * @sample com.orange.ouds.core.component.samples.OudsAssistantChatInputStateBasedSample
 * @sample com.orange.ouds.core.component.samples.OudsAssistantChatInputStateBasedErrorSample
 */
@Composable
fun OudsAssistantChatInput(
    textFieldState: TextFieldState,
    onSend: () -> Unit,
    modifier: Modifier = Modifier,
    label: String? = null,
    placeholder: String? = null,
    maxLines: Int = OudsChatInputMaxLines,
    aboveTextFieldContent: @Composable (OudsChatInputScope.() -> Unit)? = null,
    bottomIconButtons: List<OudsChatInputBottomIconButton> = emptyList(),
    bottomContent: @Composable (OudsChatInputScope.() -> Unit)? = null,
    enabled: Boolean = true,
    readOnly: Boolean = false,
    loader: OudsTextInputLoader? = null,
    outlined: Boolean = false,
    aiLegalNotice: String? = null,
    error: OudsError? = null,
    helperText: String? = null,
    helperLink: OudsTextInputHelperLink? = null,
    constrainedMaxWidth: Boolean = false,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    onKeyboardAction: KeyboardActionHandler? = null,
    onTextLayout: (Density.(getResult: () -> TextLayoutResult?) -> Unit)? = null,
    inputTransformation: InputTransformation? = null,
    outputTransformation: OutputTransformation? = null,
    interactionSource: MutableInteractionSource? = null,
    skeleton: OudsSkeleton? = LocalSkeleton.current
) {
    OudsAssistantChatInput(
        textFieldState = textFieldState,
        onSend = onSend,
        modifier = modifier,
        label = label,
        placeholder = placeholder,
        maxLines = maxLines,
        aboveTextFieldContent = aboveTextFieldContent,
        bottomIconButtons = bottomIconButtons,
        bottomContent = bottomContent,
        enabled = enabled,
        readOnly = readOnly,
        loader = loader,
        outlined = outlined,
        aiLegalNotice = aiLegalNotice,
        error = error,
        helperText = helperText,
        annotatedHelperText = null,
        helperLink = helperLink,
        constrainedMaxWidth = constrainedMaxWidth,
        keyboardOptions = keyboardOptions,
        onKeyboardAction = onKeyboardAction,
        onTextLayout = onTextLayout,
        inputTransformation = inputTransformation,
        outputTransformation = outputTransformation,
        interactionSource = interactionSource,
        skeleton = skeleton
    )
}

// TODO Add design guideline link when available
/**
 * Assistant chat input is a UI element designed for interacting with AI assistants through a conversational interface. It combines a text entry area with
 * multiple contextual actions, such as voice input, audio recording, and additional options, allowing users to interact with the AI through multiple input
 * methods and functionalities.
 *
 * Rounded corners can be enabled or disabled using [OudsThemeSettings.roundedCornerChatInputs] property in the settings of the theme provided when calling
 * the [com.orange.ouds.core.theme.OudsTheme] method.
 *
 * An overload accepting plain types is available for simple text without formatting.
 *
 * > Design name: Assistant Chat Input
 *
 * > Design version: 1.0.0
 *
 * @param textFieldState The editable text state of the assistant chat input, including both the text itself and position of the cursor or selection.
 * @param onSend Callback invoked when the send button is clicked.
 * @param modifier [Modifier] applied to the assistant chat input.
 * @param label Label of the assistant chat input. It describes the purpose of the input.
 * @param placeholder Text displayed when the assistant chat input is empty. It provides a hint or guidance inside the field to suggest expected input.
 * @param maxLines The maximum height in terms of maximum number of visible lines. Must be between 2 and [OudsChatInputMaxLines] (inclusive). Values greater
 *   than [OudsChatInputMaxLines] will be capped at [OudsChatInputMaxLines].
 * @param aboveTextFieldContent Optional custom content displayed above the entry area.
 * @param bottomIconButtons The [OudsChatInputBottomIconButton] displayed at the bottom of the assistant chat input for additional customizable options.
 *   These actions are limited to three.
 * @param bottomContent Optional custom content displayed at the bottom of the assistant chat input. It will appear between bottom icon buttons and the send
 *   action button.
 * @param enabled Controls the enabled state of the assistant chat input. When `false`, this assistant chat input will not be focusable and will not react
 *   to input events. True by default.
 * @param readOnly Controls the read-only state of the assistant chat input. When `true`, the text is visible but not editable.
 *   False by default.
 * @param loader An optional loading progress indicator displayed in the assistant chat input to indicate an ongoing operation.
 * @param outlined Controls the style of the assistant chat input. When `true`, it displays a minimalist input with a transparent background and a visible
 *   stroke outlining the field.
 * @param aiLegalNotice An optional legal notice displayed above the assistant chat input. Use it to communicate relevant information about the assistant.
 *   Keep the copy concise: the supplied notice is a single-line, truncated text layer. Longer legal information should be available elsewhere in the experience.
 * @param error Optional [OudsError] to indicate that the user input does not meet validation rules or expected formatting. Pass `null` if there is no error.
 * @param helperText An annotated helper text displayed below the assistant chat input. It conveys additional information about the input field, such as how it
 *   will be used. It should ideally only take up a single line, though it may wrap to multiple lines if required.
 * @param helperLink An optional helper link displayed below or in place of the helper text.
 * @param constrainedMaxWidth When `true`, the assistant chat input width is constrained to a maximum value defined by the design system.
 *   When `false`, no specific width constraint is applied, allowing the component to size itself or follow external modifiers.
 *   Defaults to `false`.
 * @param keyboardOptions Software keyboard options that contain configurations such as [KeyboardType] and [ImeAction].
 * @param onKeyboardAction Called when the user presses the action button in the input method editor (IME), or by pressing the enter key on a hardware keyboard.
 *   By default, this parameter is null, and would execute the default behavior for a received IME Action e.g., [ImeAction.Done] would close the keyboard,
 *   [ImeAction.Next] would switch the focus to the next focusable item on the screen.
 * @param onTextLayout Callback that is executed when the text layout becomes queryable. The callback receives a function that returns a [TextLayoutResult] if
 *   the layout can be calculated, or null if it cannot. The function reads the layout result from a snapshot state object, and will invalidate its caller when
 *   the layout result changes. A [TextLayoutResult] object contains paragraph information, size of the text, baselines and other details. The callback can be
 *   used to add additional decoration or functionality to the text. For example, to draw a cursor or selection around the text. [Density] scope is the one that
 *   was used while creating the given text layout.
 * @param inputTransformation An optional [InputTransformation] that will be used to transform changes to the [TextFieldState] made by the user. The transformation
 *   will be applied to changes made by hardware and software keyboard events, pasting or dropping text, accessibility services, and tests. The transformation
 *   will _not_ be applied when changing the [textFieldState] programmatically, or when the transformation is changed. If the transformation is changed on an
 *   existing text field, it will be applied to the next user edit. The transformation will not immediately affect the current [textFieldState].
 * @param outputTransformation An optional [OutputTransformation] that transforms how the contents of the text field are presented.
 * @param interactionSource An optional hoisted [MutableInteractionSource] for observing and emitting [Interaction]s for this assistant chat input. Note that
 *   if `null` is provided, interactions will still happen internally.
 * @param skeleton A placeholder state of the component used when the content is not yet available (while loading). The component shows the correct visual
 *   structure but with placeholder elements (grey or shimmering blocks) instead of actual content.
 *   Can be set directly or inherited from [OudsSkeletonProvider]. See [OudsSkeleton] class documentation for all approaches.
 *
 * @sample com.orange.ouds.core.component.samples.OudsAssistantChatInputStateBasedSample
 * @sample com.orange.ouds.core.component.samples.OudsAssistantChatInputStateBasedWithAnnotatedErrorMessageSample
 * @sample com.orange.ouds.core.component.samples.OudsAssistantChatInputStateBasedWithAnnotatedHelperTextSample
 */
@Composable
fun OudsAssistantChatInput(
    textFieldState: TextFieldState,
    onSend: () -> Unit,
    modifier: Modifier = Modifier,
    label: String? = null,
    placeholder: String? = null,
    maxLines: Int = OudsChatInputMaxLines,
    aboveTextFieldContent: @Composable (OudsChatInputScope.() -> Unit)? = null,
    bottomIconButtons: List<OudsChatInputBottomIconButton> = emptyList(),
    bottomContent: @Composable (OudsChatInputScope.() -> Unit)? = null,
    enabled: Boolean = true,
    readOnly: Boolean = false,
    loader: OudsTextInputLoader? = null,
    outlined: Boolean = false,
    aiLegalNotice: String? = null,
    error: OudsError? = null,
    helperText: OudsAnnotatedHelperText,
    helperLink: OudsTextInputHelperLink? = null,
    constrainedMaxWidth: Boolean = false,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    onKeyboardAction: KeyboardActionHandler? = null,
    onTextLayout: (Density.(getResult: () -> TextLayoutResult?) -> Unit)? = null,
    inputTransformation: InputTransformation? = null,
    outputTransformation: OutputTransformation? = null,
    interactionSource: MutableInteractionSource? = null,
    skeleton: OudsSkeleton? = LocalSkeleton.current
) {
    OudsAssistantChatInput(
        textFieldState = textFieldState,
        onSend = onSend,
        modifier = modifier,
        label = label,
        placeholder = placeholder,
        maxLines = maxLines,
        aboveTextFieldContent = aboveTextFieldContent,
        bottomIconButtons = bottomIconButtons,
        bottomContent = bottomContent,
        enabled = enabled,
        readOnly = readOnly,
        loader = loader,
        outlined = outlined,
        aiLegalNotice = aiLegalNotice,
        error = error,
        helperText = null,
        annotatedHelperText = helperText,
        helperLink = helperLink,
        constrainedMaxWidth = constrainedMaxWidth,
        keyboardOptions = keyboardOptions,
        onKeyboardAction = onKeyboardAction,
        onTextLayout = onTextLayout,
        inputTransformation = inputTransformation,
        outputTransformation = outputTransformation,
        interactionSource = interactionSource,
        skeleton = skeleton
    )
}

@Composable
private fun OudsAssistantChatInput(
    textFieldState: TextFieldState,
    onSend: () -> Unit,
    modifier: Modifier = Modifier,
    label: String? = null,
    placeholder: String? = null,
    maxLines: Int = OudsChatInputMaxLines,
    aboveTextFieldContent: @Composable (OudsChatInputScope.() -> Unit)? = null,
    bottomIconButtons: List<OudsChatInputBottomIconButton> = emptyList(),
    bottomContent: @Composable (OudsChatInputScope.() -> Unit)? = null,
    enabled: Boolean = true,
    readOnly: Boolean = false,
    loader: OudsTextInputLoader? = null,
    outlined: Boolean = false,
    aiLegalNotice: String? = null,
    error: OudsError? = null,
    helperText: String? = null,
    annotatedHelperText: OudsAnnotatedHelperText? = null,
    helperLink: OudsTextInputHelperLink? = null,
    constrainedMaxWidth: Boolean = false,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    onKeyboardAction: KeyboardActionHandler? = null,
    onTextLayout: (Density.(getResult: () -> TextLayoutResult?) -> Unit)? = null,
    inputTransformation: InputTransformation? = null,
    outputTransformation: OutputTransformation? = null,
    interactionSource: MutableInteractionSource? = null,
    skeleton: OudsSkeleton? = LocalSkeleton.current
) {
    @Suppress("NAME_SHADOWING") val interactionSource = interactionSource ?: remember { MutableInteractionSource() }
    val interactionState by interactionSource.collectInteractionStateAsState()
    val state = getTextInputState(enabled = enabled, readOnly = readOnly, loader = loader, skeleton = skeleton, interactionState = interactionState)
    val emptyText = textFieldState.text.isEmpty()
    val scrollState = rememberScrollState()

    CheckedTextInput(
        componentName = ComponentName,
        state = state,
        emptyText = emptyText,
        readOnly = readOnly,
        error = error,
        basicTextField = {
            SkeletonLayout(
                modifier = modifier,
                componentState = state,
                state = skeleton?.state,
                securityMargin = false
            ) { contentModifier ->
                val value = textFieldState.text.toString()
                val visibleContent = getVisibleTextInputContent(
                    value,
                    label,
                    placeholder,
                    null,
                    null,
                    null,
                    null,
                    error,
                    helperText,
                    annotatedHelperText,
                    helperLink,
                    state,
                    aiLegalNotice
                )
                BasicTextField(
                    modifier = contentModifier.textInputSemantics(value, label, placeholder, null, null, visibleContent, aiLegalNotice),
                    state = textFieldState,
                    enabled = state.areInteractionsEnabled,
                    readOnly = readOnly,
                    textStyle = textInputTextStyle(state = state),
                    lineLimits = TextFieldLineLimits.MultiLine(
                        minHeightInLines = ChatInputMinLines,
                        maxHeightInLines = getChatInputEffectiveMaxLines(maxLines)
                    ),
                    cursorBrush = textInputCursorBrush(state = state, error = error != null),
                    keyboardOptions = keyboardOptions,
                    onKeyboardAction = onKeyboardAction,
                    onTextLayout = onTextLayout,
                    inputTransformation = inputTransformation,
                    outputTransformation = outputTransformation,
                    interactionSource = interactionSource,
                    decorator = { innerTextField ->
                        OudsChatInputDecorator(
                            innerTextField = innerTextField,
                            onSend = onSend,
                            state = state,
                            label = label,
                            placeholder = placeholder,
                            aboveTextFieldContent = aboveTextFieldContent,
                            bottomIconButtons = bottomIconButtons,
                            bottomContent = bottomContent,
                            loader = loader,
                            outlined = outlined,
                            error = error,
                            helperText = helperText,
                            annotatedHelperText = annotatedHelperText,
                            helperLink = helperLink,
                            constrainedMaxWidth = constrainedMaxWidth,
                            scrollState = scrollState,
                            visibleContent = visibleContent,
                            assistant = true,
                            aiLegalNotice = aiLegalNotice
                        )
                    },
                    scrollState = scrollState
                )
            }
        }
    )
}

// TODO Add design guideline link when available
/**
 * Assistant chat input is a UI element designed for interacting with AI assistants through a conversational interface. It combines a text entry area with
 * multiple contextual actions, such as voice input, audio recording, and additional options, allowing users to interact with the AI through multiple input
 * methods and functionalities.
 *
 * Rounded corners can be enabled or disabled using [OudsThemeSettings.roundedCornerChatInputs] property in the settings of the theme provided when calling
 * the [com.orange.ouds.core.theme.OudsTheme] method.
 *
 * It is recommended to use state-based assistant chat inputs rather than value-based ones, as they provide a more complete and reliable approach to managing
 * the state of a chat input.
 *
 * Note: This variant does not support a vertical scrollbar. For scrollbar functionality when text exceeds the available space, please use the state-based
 * version of [OudsChatInput].
 *
 * An overload accepting annotated types is available for rich text formatting.
 *
 * > Design name: Assistant Chat Input
 *
 * > Design version: 1.0.0
 *
 * @param value Input text to be shown in the text field.
 * @param onValueChange Callback that is triggered when the input service updates the text. An updated text comes as a parameter of the callback.
 * @param onSend Callback invoked when the send button is clicked.
 * @param modifier [Modifier] applied to the assistant chat input.
 * @param label Label of the assistant chat input. It describes the purpose of the input.
 * @param placeholder Text displayed when the assistant chat input is empty. It provides a hint or guidance inside the field to suggest expected input.
 * @param maxLines The maximum height in terms of maximum number of visible lines. Must be between 2 and [OudsChatInputMaxLines] (inclusive). Values greater
 *   than [OudsChatInputMaxLines] will be capped at [OudsChatInputMaxLines].
 * @param aboveTextFieldContent Optional custom content displayed above the entry area.
 * @param bottomIconButtons The [OudsChatInputBottomIconButton] displayed at the bottom of the assistant chat input for additional customizable options.
 *   These actions are limited to three.
 * @param bottomContent Optional custom content displayed at the bottom of the assistant chat input. It will appear between bottom icon buttons and the send
 *   action button.
 * @param enabled Controls the enabled state of the assistant chat input. When `false`, this assistant chat input will not be focusable and will not react
 *   to input events. True by default.
 * @param readOnly Controls the read-only state of the assistant chat input. When `true`, the text is visible but not editable.
 *   False by default.
 * @param loader An optional loading progress indicator displayed in the assistant chat input to indicate an ongoing operation.
 * @param outlined Controls the style of the assistant chat input. When `true`, it displays a minimalist input with a transparent background and a visible
 *   stroke outlining the field.
 * @param aiLegalNotice An optional legal notice displayed above the assistant chat input. Use it to communicate relevant information about the assistant.
 *   Keep the copy concise: the supplied notice is a single-line, truncated text layer. Longer legal information should be available elsewhere in the experience.
 * @param error Optional [OudsError] to indicate that the user input does not meet validation rules or expected formatting. Pass `null` if there is no error.
 * @param helperText An annotated helper text displayed below the assistant chat input. It conveys additional information about the input field, such as how
 *   it will be used. It should ideally only take up a single line, though it may wrap to multiple lines if required.
 * @param helperLink An optional helper link displayed below or in place of the helper text.
 * @param constrainedMaxWidth When `true`, the assistant chat input width is constrained to a maximum value defined by the design system.
 *   When `false`, no specific width constraint is applied, allowing the component to size itself or follow external modifiers.
 *   Defaults to `false`.
 * @param keyboardOptions Software keyboard options that contain configurations such as [KeyboardType] and [ImeAction].
 * @param keyboardActions When the input service emits an IME action, the corresponding callback is called. Note that this IME action may be different from what
 *   you specified in [KeyboardOptions.imeAction].
 * @param onTextLayout Callback that is executed when a new text layout is calculated. A [TextLayoutResult] object that callback provides contains paragraph
 *   information, size of the text, baselines and other details. The callback can be used to add additional decoration or functionality to the text.
 *   For example, to draw a cursor or selection around the text.
 * @param visualTransformation The visual transformation filter for changing the visual representation of the input. By default, no visual transformation is
 *   applied.
 * @param interactionSource An optional hoisted [MutableInteractionSource] for observing and emitting [Interaction]s for this assistant chat input. Note that
 *   if `null` is provided, interactions will still happen internally.
 * @param skeleton A placeholder state of the component used when the content is not yet available (while loading). The component shows the correct visual
 *   structure but with placeholder elements (grey or shimmering blocks) instead of actual content.
 *   Can be set directly or inherited from [OudsSkeletonProvider]. See [OudsSkeleton] class documentation for all approaches.
 *
 * @sample com.orange.ouds.core.component.samples.OudsAssistantChatInputValueBasedSample
 * @sample com.orange.ouds.core.component.samples.OudsAssistantChatInputValueBasedErrorSample
 */
@Composable
fun OudsAssistantChatInput(
    value: String,
    onValueChange: (String) -> Unit,
    onSend: () -> Unit,
    modifier: Modifier = Modifier,
    label: String? = null,
    placeholder: String? = null,
    maxLines: Int = OudsChatInputMaxLines,
    aboveTextFieldContent: @Composable (OudsChatInputScope.() -> Unit)? = null,
    bottomIconButtons: List<OudsChatInputBottomIconButton> = emptyList(),
    bottomContent: @Composable (OudsChatInputScope.() -> Unit)? = null,
    enabled: Boolean = true,
    readOnly: Boolean = false,
    loader: OudsTextInputLoader? = null,
    outlined: Boolean = false,
    aiLegalNotice: String? = null,
    error: OudsError? = null,
    helperText: String? = null,
    helperLink: OudsTextInputHelperLink? = null,
    constrainedMaxWidth: Boolean = false,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    keyboardActions: KeyboardActions = KeyboardActions.Default,
    onTextLayout: (TextLayoutResult) -> Unit = {},
    visualTransformation: VisualTransformation = VisualTransformation.None,
    interactionSource: MutableInteractionSource? = null,
    skeleton: OudsSkeleton? = LocalSkeleton.current
) {
    OudsAssistantChatInput(
        value = value,
        onValueChange = onValueChange,
        onSend = onSend,
        modifier = modifier,
        label = label,
        placeholder = placeholder,
        maxLines = maxLines,
        aboveTextFieldContent = aboveTextFieldContent,
        bottomIconButtons = bottomIconButtons,
        bottomContent = bottomContent,
        enabled = enabled,
        readOnly = readOnly,
        loader = loader,
        outlined = outlined,
        aiLegalNotice = aiLegalNotice,
        error = error,
        helperText = helperText,
        annotatedHelperText = null,
        helperLink = helperLink,
        constrainedMaxWidth = constrainedMaxWidth,
        keyboardOptions = keyboardOptions,
        keyboardActions = keyboardActions,
        onTextLayout = onTextLayout,
        visualTransformation = visualTransformation,
        interactionSource = interactionSource,
        skeleton = skeleton
    )
}

// TODO Add design guideline link when available
/**
 * Assistant chat input is a UI element designed for interacting with AI assistants through a conversational interface. It combines a text entry area with
 * multiple contextual actions, such as voice input, audio recording, and additional options, allowing users to interact with the AI through multiple input
 * methods and functionalities.
 *
 * Rounded corners can be enabled or disabled using [OudsThemeSettings.roundedCornerChatInputs] property in the settings of the theme provided when calling
 * the [com.orange.ouds.core.theme.OudsTheme] method.
 *
 * It is recommended to use state-based assistant chat inputs rather than value-based ones, as they provide a more complete and reliable approach to managing
 * the state of a chat input.
 *
 * Note: This variant does not support a vertical scrollbar. For scrollbar functionality when text exceeds the available space, please use the state-based
 * version of [OudsChatInput].
 *
 * An overload accepting plain types is available for simple text without formatting.
 *
 * > Design name: Assistant Chat Input
 *
 * > Design version: 1.0.0
 *
 * @param value Input text to be shown in the text field.
 * @param onValueChange Callback that is triggered when the input service updates the text. An updated text comes as a parameter of the callback.
 * @param onSend Callback invoked when the send button is clicked.
 * @param modifier [Modifier] applied to the assistant chat input.
 * @param label Label of the assistant chat input. It describes the purpose of the input.
 * @param placeholder Text displayed when the assistant chat input is empty. It provides a hint or guidance inside the field to suggest expected input.
 * @param maxLines The maximum height in terms of maximum number of visible lines. Must be between 2 and [OudsChatInputMaxLines] (inclusive). Values greater
 *   than [OudsChatInputMaxLines] will be capped at [OudsChatInputMaxLines].
 * @param aboveTextFieldContent Optional custom content displayed above the entry area.
 * @param bottomIconButtons The [OudsChatInputBottomIconButton] displayed at the bottom of the assistant chat input for additional customizable options.
 *   These actions are limited to three.
 * @param bottomContent Optional custom content displayed at the bottom of the assistant chat input. It will appear between bottom icon buttons and the send
 *   action button.
 * @param enabled Controls the enabled state of the assistant chat input. When `false`, this assistant chat input will not be focusable and will not react to
 *   input events. True by default.
 * @param readOnly Controls the read-only state of the assistant chat input. When `true`, the text is visible but not editable.
 *   False by default.
 * @param loader An optional loading progress indicator displayed in the assistant chat input to indicate an ongoing operation.
 * @param outlined Controls the style of the assistant chat input. When `true`, it displays a minimalist input with a transparent background and a visible
 *   stroke outlining the field.
 * @param aiLegalNotice An optional legal notice displayed above the assistant chat input. Use it to communicate relevant information about the assistant.
 *   Keep the copy concise: the supplied notice is a single-line, truncated text layer. Longer legal information should be available elsewhere in the experience.
 * @param error Optional [OudsError] to indicate that the user input does not meet validation rules or expected formatting. Pass `null` if there is no error.
 * @param helperText An annotated helper text displayed below the assistant chat input. It conveys additional information about the input field, such as how it
 *   will be used. It should ideally only take up a single line, though it may wrap to multiple lines if required.
 * @param helperLink An optional helper link displayed below or in place of the helper text.
 * @param constrainedMaxWidth When `true`, the assistant chat input width is constrained to a maximum value defined by the design system.
 *   When `false`, no specific width constraint is applied, allowing the component to size itself or follow external modifiers.
 *   Defaults to `false`.
 * @param keyboardOptions Software keyboard options that contain configurations such as [KeyboardType] and [ImeAction].
 * @param keyboardActions When the input service emits an IME action, the corresponding callback is called. Note that this IME action may be different from what
 *   you specified in [KeyboardOptions.imeAction].
 * @param onTextLayout Callback that is executed when a new text layout is calculated. A [TextLayoutResult] object that callback provides contains paragraph
 *   information, size of the text, baselines and other details. The callback can be used to add additional decoration or functionality to the text.
 *   For example, to draw a cursor or selection around the text.
 * @param visualTransformation The visual transformation filter for changing the visual representation of the input. By default, no visual transformation is
 *   applied.
 * @param interactionSource An optional hoisted [MutableInteractionSource] for observing and emitting [Interaction]s for this assistant chat input. Note that
 *   if `null` is provided, interactions will still happen internally.
 * @param skeleton A placeholder state of the component used when the content is not yet available (while loading). The component shows the correct visual
 *   structure but with placeholder elements (grey or shimmering blocks) instead of actual content.
 *   Can be set directly or inherited from [OudsSkeletonProvider]. See [OudsSkeleton] class documentation for all approaches.
 *
 * @sample com.orange.ouds.core.component.samples.OudsAssistantChatInputValueBasedSample
 * @sample com.orange.ouds.core.component.samples.OudsAssistantChatInputValueBasedWithAnnotatedErrorMessageSample
 * @sample com.orange.ouds.core.component.samples.OudsAssistantChatInputValueBasedWithAnnotatedHelperTextSample
 */
@Composable
fun OudsAssistantChatInput(
    value: String,
    onValueChange: (String) -> Unit,
    onSend: () -> Unit,
    modifier: Modifier = Modifier,
    label: String? = null,
    placeholder: String? = null,
    maxLines: Int = OudsChatInputMaxLines,
    aboveTextFieldContent: @Composable (OudsChatInputScope.() -> Unit)? = null,
    bottomIconButtons: List<OudsChatInputBottomIconButton> = emptyList(),
    bottomContent: @Composable (OudsChatInputScope.() -> Unit)? = null,
    enabled: Boolean = true,
    readOnly: Boolean = false,
    loader: OudsTextInputLoader? = null,
    outlined: Boolean = false,
    aiLegalNotice: String? = null,
    error: OudsError? = null,
    helperText: OudsAnnotatedHelperText,
    helperLink: OudsTextInputHelperLink? = null,
    constrainedMaxWidth: Boolean = false,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    keyboardActions: KeyboardActions = KeyboardActions.Default,
    onTextLayout: (TextLayoutResult) -> Unit = {},
    visualTransformation: VisualTransformation = VisualTransformation.None,
    interactionSource: MutableInteractionSource? = null,
    skeleton: OudsSkeleton? = LocalSkeleton.current
) {
    OudsAssistantChatInput(
        value = value,
        onValueChange = onValueChange,
        onSend = onSend,
        modifier = modifier,
        label = label,
        placeholder = placeholder,
        maxLines = maxLines,
        aboveTextFieldContent = aboveTextFieldContent,
        bottomIconButtons = bottomIconButtons,
        bottomContent = bottomContent,
        enabled = enabled,
        readOnly = readOnly,
        loader = loader,
        outlined = outlined,
        aiLegalNotice = aiLegalNotice,
        error = error,
        helperText = null,
        annotatedHelperText = helperText,
        helperLink = helperLink,
        constrainedMaxWidth = constrainedMaxWidth,
        keyboardOptions = keyboardOptions,
        keyboardActions = keyboardActions,
        onTextLayout = onTextLayout,
        visualTransformation = visualTransformation,
        interactionSource = interactionSource,
        skeleton = skeleton
    )
}

@Composable
private fun OudsAssistantChatInput(
    value: String,
    onValueChange: (String) -> Unit,
    onSend: () -> Unit,
    modifier: Modifier = Modifier,
    label: String? = null,
    placeholder: String? = null,
    maxLines: Int = OudsChatInputMaxLines,
    aboveTextFieldContent: @Composable (OudsChatInputScope.() -> Unit)? = null,
    bottomIconButtons: List<OudsChatInputBottomIconButton> = emptyList(),
    bottomContent: @Composable (OudsChatInputScope.() -> Unit)? = null,
    enabled: Boolean = true,
    readOnly: Boolean = false,
    loader: OudsTextInputLoader? = null,
    outlined: Boolean = false,
    aiLegalNotice: String? = null,
    error: OudsError? = null,
    helperText: String? = null,
    annotatedHelperText: OudsAnnotatedHelperText? = null,
    helperLink: OudsTextInputHelperLink? = null,
    constrainedMaxWidth: Boolean = false,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    keyboardActions: KeyboardActions = KeyboardActions.Default,
    onTextLayout: (TextLayoutResult) -> Unit = {},
    visualTransformation: VisualTransformation = VisualTransformation.None,
    interactionSource: MutableInteractionSource? = null,
    skeleton: OudsSkeleton? = LocalSkeleton.current
) {
    @Suppress("NAME_SHADOWING") val interactionSource = interactionSource ?: remember { MutableInteractionSource() }
    val interactionState by interactionSource.collectInteractionStateAsState()
    val state = getTextInputState(enabled = enabled, readOnly = readOnly, loader = loader, skeleton = skeleton, interactionState = interactionState)
    val emptyText = value.isEmpty()

    CheckedTextInput(
        componentName = ComponentName,
        state = state,
        emptyText = emptyText,
        readOnly = readOnly,
        error = error,
        basicTextField = {
            SkeletonLayout(
                modifier = modifier,
                componentState = state,
                state = skeleton?.state,
                securityMargin = false
            ) { contentModifier ->
                val visibleContent = getVisibleTextInputContent(
                    value,
                    label,
                    placeholder,
                    null,
                    null,
                    null,
                    null,
                    error,
                    helperText,
                    annotatedHelperText,
                    helperLink,
                    state,
                    aiLegalNotice
                )
                BasicTextField(
                    modifier = contentModifier.textInputSemantics(value, label, placeholder, null, null, visibleContent, aiLegalNotice),
                    value = value,
                    onValueChange = onValueChange,
                    enabled = state.areInteractionsEnabled,
                    readOnly = readOnly,
                    textStyle = textInputTextStyle(state = state),
                    minLines = ChatInputMinLines,
                    maxLines = getChatInputEffectiveMaxLines(maxLines),
                    cursorBrush = textInputCursorBrush(state = state, error = error != null),
                    keyboardOptions = keyboardOptions,
                    keyboardActions = keyboardActions,
                    onTextLayout = onTextLayout,
                    visualTransformation = visualTransformation,
                    interactionSource = interactionSource,
                    decorationBox = { innerTextField ->
                        OudsChatInputDecorator(
                            innerTextField = innerTextField,
                            onSend = onSend,
                            state = state,
                            label = label,
                            placeholder = placeholder,
                            aboveTextFieldContent = aboveTextFieldContent,
                            bottomIconButtons = bottomIconButtons,
                            bottomContent = bottomContent,
                            loader = loader,
                            outlined = outlined,
                            error = error,
                            helperText = helperText,
                            annotatedHelperText = annotatedHelperText,
                            helperLink = helperLink,
                            constrainedMaxWidth = constrainedMaxWidth,
                            visibleContent = visibleContent,
                            assistant = true,
                            aiLegalNotice = aiLegalNotice
                        )
                    }
                )
            }
        }
    )
}

// TODO Add design guideline link when available
/**
 * Assistant chat input is a UI element designed for interacting with AI assistants through a conversational interface. It combines a text entry area with
 * multiple contextual actions, such as voice input, audio recording, and additional options, allowing users to interact with the AI through multiple input
 * methods and functionalities.
 *
 * Rounded corners can be enabled or disabled using [OudsThemeSettings.roundedCornerChatInputs] property in the settings of the theme provided when calling
 * the [com.orange.ouds.core.theme.OudsTheme] method.
 *
 * It is recommended to use state-based assistant chat inputs rather than value-based ones, as they provide a more complete and reliable approach to managing
 * the state of a chat input.
 *
 * Note: This variant does not support a vertical scrollbar. For scrollbar functionality when text exceeds the available space, please use the state-based
 * version of [OudsChatInput].
 *
 * An overload accepting annotated types is available for rich text formatting.
 *
 * > Design name: Assistant Chat Input
 *
 * > Design version: 1.0.0
 *
 * @param value The [androidx.compose.ui.text.input.TextFieldValue] to be shown in the assistant chat input.
 * @param onValueChange Called when the input service updates the values in [TextFieldValue].
 * @param onSend Callback invoked when the send button is clicked.
 * @param modifier [Modifier] applied to the assistant chat input.
 * @param label Label of the assistant chat input. It describes the purpose of the input.
 * @param placeholder Text displayed when the assistant chat input is empty. It provides a hint or guidance inside the field to suggest expected input.
 * @param maxLines The maximum height in terms of maximum number of visible lines. Must be between 2 and [OudsChatInputMaxLines] (inclusive). Values greater
 *   than [OudsChatInputMaxLines] will be capped at [OudsChatInputMaxLines].
 * @param aboveTextFieldContent Optional custom content displayed above the entry area.
 * @param bottomIconButtons The [OudsChatInputBottomIconButton] displayed at the bottom of the assistant chat input for additional customizable options.
 *   These actions are limited to three.
 * @param bottomContent Optional custom content displayed at the bottom of the assistant chat input. It will appear between bottom icon buttons and the send
 *   action button.
 * @param enabled Controls the enabled state of the assistant chat input. When `false`, this assistant chat input will not be focusable and will not react to
 *   input events. True by default.
 * @param readOnly Controls the read-only state of the assistant chat input. When `true`, the text is visible but not editable.
 *   False by default.
 * @param loader An optional loading progress indicator displayed in the assistant chat input to indicate an ongoing operation.
 * @param outlined Controls the style of the assistant chat input. When `true`, it displays a minimalist input with a transparent background and a visible
 *   stroke outlining the field.
 * @param aiLegalNotice An optional legal notice displayed above the assistant chat input. Use it to communicate relevant information about the assistant.
 *   Keep the copy concise: the supplied notice is a single-line, truncated text layer. Longer legal information should be available elsewhere in the experience.
 * @param error Optional [OudsError] to indicate that the user input does not meet validation rules or expected formatting. Pass `null` if there is no error.
 * @param helperText An annotated helper text displayed below the assistant chat input. It conveys additional information about the input field, such as how it
 *   will be used. It should ideally only take up a single line, though it may wrap to multiple lines if required.
 * @param helperLink An optional helper link displayed below or in place of the helper text.
 * @param constrainedMaxWidth When `true`, the assistant chat input width is constrained to a maximum value defined by the design system.
 *   When `false`, no specific width constraint is applied, allowing the component to size itself or follow external modifiers.
 *   Defaults to `false`.
 * @param keyboardOptions Software keyboard options that contain configurations such as [KeyboardType] and [ImeAction].
 * @param keyboardActions When the input service emits an IME action, the corresponding callback is called. Note that this IME action may be different from what
 *   you specified in [KeyboardOptions.imeAction].
 * @param onTextLayout Callback that is executed when a new text layout is calculated. A [TextLayoutResult] object that callback provides contains paragraph
 *   information, size of the text, baselines and other details. The callback can be used to add additional decoration or functionality to the text.
 *   For example, to draw a cursor or selection around the text.
 * @param visualTransformation The visual transformation filter for changing the visual representation of the input. By default, no visual transformation is
 *   applied.
 * @param interactionSource An optional hoisted [MutableInteractionSource] for observing and emitting [Interaction]s for this assistant chat input. Note that
 *   if `null` is provided, interactions will still happen internally.
 * @param skeleton A placeholder state of the component used when the content is not yet available (while loading). The component shows the correct visual
 *   structure but with placeholder elements (grey or shimmering blocks) instead of actual content.
 *   Can be set directly or inherited from [OudsSkeletonProvider]. See [OudsSkeleton] class documentation for all approaches.
 */
@Composable
fun OudsAssistantChatInput(
    value: TextFieldValue,
    onValueChange: (TextFieldValue) -> Unit,
    onSend: () -> Unit,
    modifier: Modifier = Modifier,
    label: String? = null,
    placeholder: String? = null,
    maxLines: Int = OudsChatInputMaxLines,
    aboveTextFieldContent: @Composable (OudsChatInputScope.() -> Unit)? = null,
    bottomIconButtons: List<OudsChatInputBottomIconButton> = emptyList(),
    bottomContent: @Composable (OudsChatInputScope.() -> Unit)? = null,
    enabled: Boolean = true,
    readOnly: Boolean = false,
    loader: OudsTextInputLoader? = null,
    outlined: Boolean = false,
    aiLegalNotice: String? = null,
    error: OudsError? = null,
    helperText: String? = null,
    helperLink: OudsTextInputHelperLink? = null,
    constrainedMaxWidth: Boolean = false,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    keyboardActions: KeyboardActions = KeyboardActions.Default,
    onTextLayout: (TextLayoutResult) -> Unit = {},
    visualTransformation: VisualTransformation = VisualTransformation.None,
    interactionSource: MutableInteractionSource? = null,
    skeleton: OudsSkeleton? = LocalSkeleton.current
) {
    OudsAssistantChatInput(
        value = value,
        onValueChange = onValueChange,
        onSend = onSend,
        modifier = modifier,
        label = label,
        placeholder = placeholder,
        maxLines = maxLines,
        aboveTextFieldContent = aboveTextFieldContent,
        bottomIconButtons = bottomIconButtons,
        bottomContent = bottomContent,
        enabled = enabled,
        readOnly = readOnly,
        loader = loader,
        outlined = outlined,
        aiLegalNotice = aiLegalNotice,
        error = error,
        helperText = helperText,
        annotatedHelperText = null,
        helperLink = helperLink,
        constrainedMaxWidth = constrainedMaxWidth,
        keyboardOptions = keyboardOptions,
        keyboardActions = keyboardActions,
        onTextLayout = onTextLayout,
        visualTransformation = visualTransformation,
        interactionSource = interactionSource,
        skeleton = skeleton
    )
}

// TODO Add design guideline link when available
/**
 * Assistant chat input is a UI element designed for interacting with AI assistants through a conversational interface. It combines a text entry area with
 * multiple contextual actions, such as voice input, audio recording, and additional options, allowing users to interact with the AI through multiple input
 * methods and functionalities.
 * 
 * Rounded corners can be enabled or disabled using [OudsThemeSettings.roundedCornerChatInputs] property in the settings of the theme provided when calling
 * the [com.orange.ouds.core.theme.OudsTheme] method.
 *
 * It is recommended to use state-based assistant chat inputs rather than value-based ones, as they provide a more complete and reliable approach to managing
 * the state of a chat input.
 *
 * Note: This variant does not support a vertical scrollbar. For scrollbar functionality when text exceeds the available space, please use the state-based
 * version of [OudsChatInput].
 *
 * An overload accepting plain types is available for simple text without formatting.
 *
 * > Design name: Assistant Chat Input
 *
 * > Design version: 1.0.0
 *
 * @param value The [androidx.compose.ui.text.input.TextFieldValue] to be shown in the assistant chat input.
 * @param onValueChange Called when the input service updates the values in [TextFieldValue].
 * @param onSend Callback invoked when the send button is clicked.
 * @param modifier [Modifier] applied to the assistant chat input.
 * @param label Label of the assistant chat input. It describes the purpose of the input.
 * @param placeholder Text displayed when the assistant chat input is empty. It provides a hint or guidance inside the field to suggest expected input.
 * @param maxLines The maximum height in terms of maximum number of visible lines. Must be between 2 and [OudsChatInputMaxLines] (inclusive). Values greater
 *   than [OudsChatInputMaxLines] will be capped at [OudsChatInputMaxLines].
 * @param aboveTextFieldContent Optional custom content displayed above the entry area
 * @param bottomIconButtons The [OudsChatInputBottomIconButton] displayed at the bottom of the assistant chat input for additional customizable options.
 *   These actions are limited to three.
 * @param bottomContent Optional custom content displayed at the bottom of the assistant chat input. It will appear between bottom icon buttons and the send
 *   action button.
 * @param enabled Controls the enabled state of the assistant chat input. When `false`, this assistant chat input will not be focusable and will not react to
 *   input events. True by default.
 * @param readOnly Controls the read-only state of the assistant chat input. When `true`, the text is visible but not editable.
 *   False by default.
 * @param loader An optional loading progress indicator displayed in the assistant chat input to indicate an ongoing operation.
 * @param outlined Controls the style of the assistant chat input. When `true`, it displays a minimalist input with a transparent background and a visible
 *   stroke outlining the field.
 * @param aiLegalNotice An optional legal notice displayed above the assistant chat input. Use it to communicate relevant information about the assistant.
 *   Keep the copy concise: the supplied notice is a single-line, truncated text layer. Longer legal information should be available elsewhere in the experience.
 * @param error Optional [OudsError] to indicate that the user input does not meet validation rules or expected formatting. Pass `null` if there is no error.
 * @param helperText An annotated helper text displayed below the assistant chat input. It conveys additional information about the input field, such as how it
 *   will be used. It should ideally only take up a single line, though it may wrap to multiple lines if required.
 * @param helperLink An optional helper link displayed below or in place of the helper text.
 * @param constrainedMaxWidth When `true`, the assistant chat input width is constrained to a maximum value defined by the design system.
 *   When `false`, no specific width constraint is applied, allowing the component to size itself or follow external modifiers.
 *   Defaults to `false`.
 * @param keyboardOptions Software keyboard options that contain configurations such as [KeyboardType] and [ImeAction].
 * @param keyboardActions When the input service emits an IME action, the corresponding callback is called. Note that this IME action may be different from what
 *   you specified in [KeyboardOptions.imeAction].
 * @param onTextLayout Callback that is executed when a new text layout is calculated. A [TextLayoutResult] object that callback provides contains paragraph
 *   information, size of the text, baselines and other details. The callback can be used to add additional decoration or functionality to the text.
 *   For example, to draw a cursor or selection around the text.
 * @param visualTransformation The visual transformation filter for changing the visual representation of the input. By default, no visual transformation is
 *   applied.
 * @param interactionSource An optional hoisted [MutableInteractionSource] for observing and emitting [Interaction]s for this assistant chat input. Note that
 * if `null` is provided, interactions will still happen internally.
 * @param skeleton A placeholder state of the component used when the content is not yet available (while loading). The component shows the correct visual
 *   structure but with placeholder elements (grey or shimmering blocks) instead of actual content.
 *   Can be set directly or inherited from [OudsSkeletonProvider]. See [OudsSkeleton] class documentation for all approaches.
 */
@Composable
fun OudsAssistantChatInput(
    value: TextFieldValue,
    onValueChange: (TextFieldValue) -> Unit,
    onSend: () -> Unit,
    modifier: Modifier = Modifier,
    label: String? = null,
    placeholder: String? = null,
    maxLines: Int = OudsChatInputMaxLines,
    aboveTextFieldContent: @Composable (OudsChatInputScope.() -> Unit)? = null,
    bottomIconButtons: List<OudsChatInputBottomIconButton> = emptyList(),
    bottomContent: @Composable (OudsChatInputScope.() -> Unit)? = null,
    enabled: Boolean = true,
    readOnly: Boolean = false,
    loader: OudsTextInputLoader? = null,
    outlined: Boolean = false,
    aiLegalNotice: String? = null,
    error: OudsError? = null,
    helperText: OudsAnnotatedHelperText,
    helperLink: OudsTextInputHelperLink? = null,
    constrainedMaxWidth: Boolean = false,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    keyboardActions: KeyboardActions = KeyboardActions.Default,
    onTextLayout: (TextLayoutResult) -> Unit = {},
    visualTransformation: VisualTransformation = VisualTransformation.None,
    interactionSource: MutableInteractionSource? = null,
    skeleton: OudsSkeleton? = LocalSkeleton.current
) {
    OudsAssistantChatInput(
        value = value,
        onValueChange = onValueChange,
        onSend = onSend,
        modifier = modifier,
        label = label,
        placeholder = placeholder,
        maxLines = maxLines,
        aboveTextFieldContent = aboveTextFieldContent,
        bottomIconButtons = bottomIconButtons,
        bottomContent = bottomContent,
        enabled = enabled,
        readOnly = readOnly,
        loader = loader,
        outlined = outlined,
        aiLegalNotice = aiLegalNotice,
        error = error,
        helperText = null,
        annotatedHelperText = helperText,
        helperLink = helperLink,
        constrainedMaxWidth = constrainedMaxWidth,
        keyboardOptions = keyboardOptions,
        keyboardActions = keyboardActions,
        onTextLayout = onTextLayout,
        visualTransformation = visualTransformation,
        interactionSource = interactionSource,
        skeleton = skeleton
    )
}

@Composable
private fun OudsAssistantChatInput(
    value: TextFieldValue,
    onValueChange: (TextFieldValue) -> Unit,
    onSend: () -> Unit,
    modifier: Modifier = Modifier,
    label: String? = null,
    placeholder: String? = null,
    maxLines: Int = OudsChatInputMaxLines,
    aboveTextFieldContent: @Composable (OudsChatInputScope.() -> Unit)? = null,
    bottomIconButtons: List<OudsChatInputBottomIconButton> = emptyList(),
    bottomContent: @Composable (OudsChatInputScope.() -> Unit)? = null,
    enabled: Boolean = true,
    readOnly: Boolean = false,
    loader: OudsTextInputLoader? = null,
    outlined: Boolean = false,
    aiLegalNotice: String? = null,
    error: OudsError? = null,
    helperText: String? = null,
    annotatedHelperText: OudsAnnotatedHelperText? = null,
    helperLink: OudsTextInputHelperLink? = null,
    constrainedMaxWidth: Boolean = false,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    keyboardActions: KeyboardActions = KeyboardActions.Default,
    onTextLayout: (TextLayoutResult) -> Unit = {},
    visualTransformation: VisualTransformation = VisualTransformation.None,
    interactionSource: MutableInteractionSource? = null,
    skeleton: OudsSkeleton? = LocalSkeleton.current
) {
    @Suppress("NAME_SHADOWING") val interactionSource = interactionSource ?: remember { MutableInteractionSource() }
    val interactionState by interactionSource.collectInteractionStateAsState()
    val state = getTextInputState(enabled = enabled, readOnly = readOnly, loader = loader, skeleton = skeleton, interactionState = interactionState)
    val emptyText = value.text.isEmpty()

    CheckedTextInput(
        componentName = ComponentName,
        state = state,
        emptyText = emptyText,
        readOnly = readOnly,
        error = error,
        basicTextField = {
            SkeletonLayout(
                modifier = modifier,
                componentState = state,
                state = skeleton?.state,
                securityMargin = false
            ) { contentModifier ->
                val visibleContent = getVisibleTextInputContent(
                    value.text,
                    label,
                    placeholder,
                    null,
                    null,
                    null,
                    null,
                    error,
                    helperText,
                    annotatedHelperText,
                    helperLink,
                    state,
                    aiLegalNotice
                )
                BasicTextField(
                    modifier = contentModifier.textInputSemantics(value.text, label, placeholder, null, null, visibleContent, aiLegalNotice),
                    value = value,
                    onValueChange = onValueChange,
                    enabled = state.areInteractionsEnabled,
                    readOnly = readOnly,
                    textStyle = textInputTextStyle(state = state),
                    minLines = ChatInputMinLines,
                    maxLines = getChatInputEffectiveMaxLines(maxLines),
                    cursorBrush = textInputCursorBrush(state = state, error = error != null),
                    keyboardOptions = keyboardOptions,
                    keyboardActions = keyboardActions,
                    onTextLayout = onTextLayout,
                    visualTransformation = visualTransformation,
                    interactionSource = interactionSource,
                    decorationBox = { innerTextField ->
                        OudsChatInputDecorator(
                            innerTextField = innerTextField,
                            onSend = onSend,
                            state = state,
                            label = label,
                            placeholder = placeholder,
                            bottomIconButtons = bottomIconButtons,
                            aboveTextFieldContent = aboveTextFieldContent,
                            bottomContent = bottomContent,
                            loader = loader,
                            outlined = outlined,
                            error = error,
                            helperText = helperText,
                            annotatedHelperText = annotatedHelperText,
                            helperLink = helperLink,
                            constrainedMaxWidth = constrainedMaxWidth,
                            visibleContent = visibleContent,
                            assistant = true,
                            aiLegalNotice = aiLegalNotice
                        )
                    }
                )
            }
        }
    )
}

@Composable
internal fun Modifier.assistantChatInputBorder(
    borderWidth: Dp?,
    shape: Shape,
    cornerRadius: Dp,
    state: OudsTextInputState,
    outlined: Boolean,
    error: OudsError?
) = when {
    borderWidth == null -> this
    error != null || state == OudsTextInputState.Disabled || state == OudsTextInputState.ReadOnly -> {
        textInputBorder(
            borderWidth = borderWidth,
            borderColor = textInputBorderColor(state = state, outlined = outlined, error = error != null),
            shape = shape,
            cornerRadius = cornerRadius,
            state = state,
            outlined = outlined,
            error = error
        )
    }
    else -> {
        aiBorder(
            width = borderWidth,
            shape = shape,
            cornerRadius = cornerRadius,
            outlined = outlined,
        )
    }
}

@Preview(name = "Light", heightDp = OudsPreviewableComponent.AssistantChatInput.Default.PreviewHeightDp, device = OudsPreviewDevice)
@Preview(
    name = "Dark",
    uiMode = UI_MODE_NIGHT_YES or UI_MODE_TYPE_NORMAL,
    heightDp = OudsPreviewableComponent.AssistantChatInput.Default.PreviewHeightDp,
    device = OudsPreviewDevice
)
@Composable
@Suppress("PreviewShouldNotBeCalledRecursively")
private fun PreviewOudsAssistantChatInput(@PreviewParameter(OudsAssistantChatInputPreviewParameterProvider::class) parameter: OudsChatInputPreviewParameter) {
    PreviewOudsAssistantChatInput(theme = getPreviewTheme(), darkThemeEnabled = isSystemInDarkTheme(), parameter = parameter)
}

@Composable
internal fun PreviewOudsAssistantChatInput(
    theme: OudsThemeContract,
    darkThemeEnabled: Boolean,
    parameter: OudsChatInputPreviewParameter
) = OudsPreview(theme = theme, darkThemeEnabled = darkThemeEnabled) {
    with(parameter) {
        PreviewEnumEntries<OudsTextInputState>(maxEnumEntriesInEachRow = 1) { _ ->
            OudsAssistantChatInput(
                textFieldState = rememberTextFieldState(value),
                onSend = {},
                label = label,
                placeholder = placeholder,
                aiLegalNotice = aiLegalNotice,
                aboveTextFieldContent = aboveTextFieldContent,
                bottomIconButtons = bottomIconButtons,
                bottomContent = bottomContent,
                outlined = outlined,
                error = error,
                helperText = helperText,
                helperLink = helperLink,
            )
        }
    }
}

@Preview(heightDp = OudsPreviewableComponent.AssistantChatInput.WithoutRoundedCorners.PreviewHeightDp, device = OudsPreviewDevice)
@Composable
@Suppress("PreviewShouldNotBeCalledRecursively")
private fun PreviewOudsAssistantChatInputWithoutRoundedCorners() = PreviewOudsAssistantChatInputWithoutRoundedCorners(theme = getPreviewTheme())

@Composable
internal fun PreviewOudsAssistantChatInputWithoutRoundedCorners(theme: OudsThemeContract) =
    OudsPreview(theme = theme.mapSettings { it.copy(roundedCornerChatInputs = false) }) {
        PreviewEnumEntries<OudsTextInputState>(maxEnumEntriesInEachRow = 1) {
            OudsAssistantChatInput(
                textFieldState = rememberTextFieldState(""),
                onSend = {},
                label = "Label"
            )
        }
    }

@Preview(widthDp = OudsPreviewableComponent.AssistantChatInput.ConstrainedMaxWidth.PreviewWidthDp, device = OudsPreviewDevice)
@Composable
@Suppress("PreviewShouldNotBeCalledRecursively")
private fun PreviewOudsAssistantChatInputConstrainedMaxWidth(@PreviewParameter(OudsChatInputConstrainedMaxWidthPreviewParameterProvider::class) constrainedMaxWidth: Boolean) {
    PreviewOudsAssistantChatInputConstrainedMaxWidth(theme = getPreviewTheme(), constrainedMaxWidth = constrainedMaxWidth)
}

@Composable
internal fun PreviewOudsAssistantChatInputConstrainedMaxWidth(
    theme: OudsThemeContract,
    constrainedMaxWidth: Boolean
) = OudsPreview(modifier = Modifier.padding(all = PreviewPaddingDefault), theme = theme) {
    OudsAssistantChatInput(
        textFieldState = rememberTextFieldState(),
        onSend = {},
        label = "Label",
        placeholder = "Placeholder",
        helperText = "Helper text",
        helperLink = OudsTextInputHelperLink("Helper link") {},
        constrainedMaxWidth = constrainedMaxWidth,
        aiLegalNotice = "AI legal notice"
    )
}

@OudsPreview
@Composable
@Suppress("PreviewShouldNotBeCalledRecursively")
private fun PreviewOudsAssistantChatInputMaxLines(@PreviewParameter(OudsChatInputMaxLinesPreviewParameterProvider::class) maxLines: Int) =
    PreviewOudsAssistantChatInputMaxLines(theme = getPreviewTheme(), maxLines = maxLines)

@Composable
internal fun PreviewOudsAssistantChatInputMaxLines(
    theme: OudsThemeContract,
    maxLines: Int
) = OudsPreview(modifier = Modifier.padding(all = PreviewPaddingDefault), theme = theme) {
    Column(verticalArrangement = Arrangement.spacedBy(OudsTheme.spaces.fixed.medium)) {
        for (lineCount in listOf(1, 3, 15)) {
            OudsAssistantChatInput(
                textFieldState = rememberTextFieldState(List(lineCount) { "Line ${it + 1}" }.joinToString("\n")),
                label = "$lineCount lines",
                onSend = {},
                maxLines = maxLines
            )
        }
    }
}

@OudsPreviewLightDark
@Composable
@Suppress("PreviewShouldNotBeCalledRecursively")
private fun PreviewOudsAssistantChatInputWithRichText(@PreviewParameter(OudsChatInputWithRichTextPreviewParameterProvider::class) error: Boolean) {
    PreviewOudsAssistantChatInputWithRichText(theme = getPreviewTheme(), darkThemeEnabled = isSystemInDarkTheme(), error = error)
}

@Composable
internal fun PreviewOudsAssistantChatInputWithRichText(
    theme: OudsThemeContract,
    darkThemeEnabled: Boolean,
    error: Boolean
) = OudsPreview(theme = theme, darkThemeEnabled = darkThemeEnabled) {
    OudsAssistantChatInput(
        textFieldState = rememberTextFieldState(),
        onSend = {},
        label = "Label",
        error = if (error) OudsError(buildPreviewAnnotatedErrorMessage()) else null,
        helperText = buildPreviewAnnotatedHelperText(),
    )
}

@Preview(heightDp = OudsPreviewableComponent.AssistantChatInput.WithUntintedBottomIconButton.PreviewHeightDp, device = OudsPreviewDevice)
@Composable
@Suppress("PreviewShouldNotBeCalledRecursively")
private fun PreviewOudsAssistantChatInputWithUntintedBottomIconButton() {
    PreviewOudsAssistantChatInputWithUntintedBottomIconButton(theme = getPreviewTheme())
}

@Composable
internal fun PreviewOudsAssistantChatInputWithUntintedBottomIconButton(theme: OudsThemeContract) = OudsPreview(theme = theme) {
    PreviewEnumEntries<OudsTextInputState>(maxEnumEntriesInEachRow = 1) {
        OudsAssistantChatInput(
            textFieldState = rememberTextFieldState("Text"),
            onSend = {},
            label = "Label",
            bottomIconButtons = listOf(
                OudsChatInputBottomIconButton(rememberRainbowHeartPainter(), "", false) {}
            )
        )
    }
}

internal class OudsAssistantChatInputPreviewParameterProvider :
    BasicPreviewParameterProvider<OudsChatInputPreviewParameter>(*previewParameterValues.toTypedArray())

private val previewParameterValues: List<OudsChatInputPreviewParameter>
    get() {
        val label = "Label"
        val aiLegalNotice = "AI legal notice"
        val error = OudsError("Error message.")
        val helperText = "Helper text."
        val errorText = "Error text"
        return listOf(
            OudsChatInputPreviewParameter(
                value = "",
                label = label,
                bottomIconButtons = listOf(
                    OudsChatInputBottomIconButton(Icons.Filled.MoreVert, "") {},
                    OudsChatInputBottomIconButton(Icons.Filled.FavoriteBorder, "") {}
                ),
                bottomContent = { PreviewCustomContent(modifier = Modifier.fillMaxHeight(), state = state) },
                aiLegalNotice = aiLegalNotice,
                aboveTextFieldContent = { PreviewCustomContent(modifier = Modifier.fillMaxWidth(), state = state) }
            ),
            OudsChatInputPreviewParameter(errorText, label = label, error = error, helperText = helperText, aiLegalNotice = aiLegalNotice),
            OudsChatInputPreviewParameter("", label = label, outlined = true, aiLegalNotice = aiLegalNotice),
            OudsChatInputPreviewParameter(errorText, label = label, error = error, outlined = true, aiLegalNotice = aiLegalNotice)
        )
    }
