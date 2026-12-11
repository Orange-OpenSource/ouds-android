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

@file:OptIn(RestrictedOudsApi::class)

package com.orange.ouds.core.component

import android.content.res.Configuration.UI_MODE_NIGHT_YES
import android.content.res.Configuration.UI_MODE_TYPE_NORMAL
import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.background
import androidx.compose.foundation.interaction.Interaction
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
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
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Place
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.hideFromAccessibility
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.TextLayoutResult
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.Dp
import com.orange.ouds.core.R
import com.orange.ouds.core.component.common.OudsComponentState
import com.orange.ouds.core.component.common.OudsError
import com.orange.ouds.core.component.common.text.OudsAnnotatedHelperText
import com.orange.ouds.core.component.content.OudsComponentContent
import com.orange.ouds.core.component.content.OudsComponentIcon
import com.orange.ouds.core.extensions.collectInteractionStateAsState
import com.orange.ouds.core.theme.LocalSkeleton
import com.orange.ouds.core.theme.LocalThemeSettings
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
import com.orange.ouds.foundation.RestrictedOudsApi
import com.orange.ouds.foundation.utilities.BasicPreviewParameterProvider
import com.orange.ouds.theme.OudsThemeContract
import com.orange.ouds.theme.OudsThemeSettings
import kotlin.math.min

/**
 * The maximum number of lines for an [OudsChatInput]. Values greater will be capped at [OudsChatInputMaxLines].
 */
const val OudsChatInputMaxLines: Int = 10

private const val ComponentName = "OudsChatInput"

// TODO Add design guideline link when available
/**
 * Chat input is a UI element that enables users to compose and send messages within a conversational interface. It provides a dedicated text entry area,
 * typically combined with a send action, to facilitate direct communication between users and a support service, or a conversational agent.
 *
 * Rounded corners can be enabled or disabled using [OudsThemeSettings.roundedCornerChatInputs] property in the settings of the theme provided when calling
 * the [com.orange.ouds.core.theme.OudsTheme] method.
 *
 * An overload accepting annotated types is available for rich text formatting.
 *
 * > Design name: Chat Input
 *
 * > Design version: 1.0.0
 *
 * @param textFieldState The editable text state of the chat input, including both the text itself and position of the cursor or selection.
 * @param onSend Callback invoked when the send button is clicked.
 * @param modifier [Modifier] applied to the chat input.
 * @param label Label of the chat input. It describes the purpose of the input.
 * @param placeholder Text displayed when the chat input is empty. It provides a hint or guidance inside the field to suggest expected input.
 * @param maxLines The maximum height in terms of maximum number of visible lines. Must be between 2 and [OudsChatInputMaxLines] (inclusive). Values greater
 *   than [OudsChatInputMaxLines] will be capped at [OudsChatInputMaxLines].
 * @param bottomIconButtons The [OudsChatInputBottomIconButton] displayed at the bottom of the chat input for additional customizable options. These actions
 *   are limited to three.
 * @param bottomContent Optional custom content displayed at the bottom of the chat input. It will appear between bottom icon buttons and the send action button.
 * @param enabled Controls the enabled state of the chat input. When `false`, this chat input will not be focusable and will not react to input events.
 *   True by default.
 * @param readOnly Controls the read-only state of the chat input. When `true`, the text is visible but not editable.
 *   False by default.
 * @param loader An optional loading progress indicator displayed in the chat input to indicate an ongoing operation.
 * @param outlined Controls the style of the chat input. When `true`, it displays a minimalist input with a transparent background and a visible
 *   stroke outlining the field.
 * @param error Optional [OudsError] to indicate that the user input does not meet validation rules or expected formatting. Pass `null` if there is no error.
 * @param helperText An annotated helper text displayed below the chat input. It conveys additional information about the input field, such as how it will be
 *   used. It should ideally only take up a single line, though it may wrap to multiple lines if required.
 * @param helperLink An optional helper link displayed below or in place of the helper text.
 * @param constrainedMaxWidth When `true`, the chat input width is constrained to a maximum value defined by the design system.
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
 * @param interactionSource An optional hoisted [MutableInteractionSource] for observing and emitting [Interaction]s for this chat input. Note that if `null`
 *   is provided, interactions will still happen internally.
 * @param skeleton A placeholder state of the component used when the content is not yet available (while loading). The component shows the correct visual
 *   structure but with placeholder elements (grey or shimmering blocks) instead of actual content.
 *   Can be set directly or inherited from [OudsSkeletonProvider]. See [OudsSkeleton] class documentation for all approaches.
 *
 * @sample com.orange.ouds.core.component.samples.OudsChatInputStateBasedSample
 * @sample com.orange.ouds.core.component.samples.OudsChatInputStateBasedErrorSample
 */
@Composable
fun OudsChatInput(
    textFieldState: TextFieldState,
    onSend: () -> Unit,
    modifier: Modifier = Modifier,
    label: String? = null,
    placeholder: String? = null,
    maxLines: Int = OudsChatInputMaxLines,
    bottomIconButtons: List<OudsChatInputBottomIconButton> = emptyList(),
    bottomContent: @Composable (OudsChatInputScope.() -> Unit)? = null,
    enabled: Boolean = true,
    readOnly: Boolean = false,
    loader: OudsTextInputLoader? = null,
    outlined: Boolean = false,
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
    OudsChatInput(
        textFieldState = textFieldState,
        onSend = onSend,
        modifier = modifier,
        label = label,
        placeholder = placeholder,
        maxLines = maxLines,
        bottomIconButtons = bottomIconButtons,
        bottomContent = bottomContent,
        enabled = enabled,
        readOnly = readOnly,
        loader = loader,
        outlined = outlined,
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
 * Chat input is a UI element that enables users to compose and send messages within a conversational interface. It provides a dedicated text entry area,
 * typically combined with a send action, to facilitate direct communication between users and a support service, or a conversational agent.
 *
 * Rounded corners can be enabled or disabled using [OudsThemeSettings.roundedCornerChatInputs] property in the settings of the theme provided when calling
 * the [com.orange.ouds.core.theme.OudsTheme] method.
 *
 * An overload accepting plain types is available for simple text without formatting.
 *
 * > Design name: Chat Input
 *
 * > Design version: 1.0.0
 *
 * @param textFieldState The editable text state of the chat input, including both the text itself and position of the cursor or selection.
 * @param onSend Callback invoked when the send button is clicked.
 * @param modifier [Modifier] applied to the chat input.
 * @param label Label of the chat input. It describes the purpose of the input.
 * @param placeholder Text displayed when the chat input is empty. It provides a hint or guidance inside the field to suggest expected input.
 * @param maxLines The maximum height in terms of maximum number of visible lines. Must be between 2 and [OudsChatInputMaxLines] (inclusive). Values greater
 *   than [OudsChatInputMaxLines] will be capped at [OudsChatInputMaxLines].
 * @param bottomIconButtons The [OudsChatInputBottomIconButton] displayed at the bottom of the chat input for additional customizable options. These actions
 *   are limited to three.
 * @param bottomContent Optional custom content displayed at the bottom of the chat input. It will appear between bottom icon buttons and the send action button.
 * @param enabled Controls the enabled state of the chat input. When `false`, this chat input will not be focusable and will not react to input events.
 *   True by default.
 * @param readOnly Controls the read-only state of the chat input. When `true`, the text is visible but not editable.
 *   False by default.
 * @param loader An optional loading progress indicator displayed in the chat input to indicate an ongoing operation.
 * @param outlined Controls the style of the chat input. When `true`, it displays a minimalist input with a transparent background and a visible
 *   stroke outlining the field.
 * @param error Optional [OudsError] to indicate that the user input does not meet validation rules or expected formatting. Pass `null` if there is no error.
 * @param helperText An annotated helper text displayed below the chat input. It conveys additional information about the input field, such as how it will be
 *   used. It should ideally only take up a single line, though it may wrap to multiple lines if required.
 * @param helperLink An optional helper link displayed below or in place of the helper text.
 * @param constrainedMaxWidth When `true`, the chat input width is constrained to a maximum value defined by the design system.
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
 * @param interactionSource An optional hoisted [MutableInteractionSource] for observing and emitting [Interaction]s for this chat input. Note that if `null`
 *   is provided, interactions will still happen internally.
 * @param skeleton A placeholder state of the component used when the content is not yet available (while loading). The component shows the correct visual
 *   structure but with placeholder elements (grey or shimmering blocks) instead of actual content.
 *   Can be set directly or inherited from [OudsSkeletonProvider]. See [OudsSkeleton] class documentation for all approaches.
 *
 * @sample com.orange.ouds.core.component.samples.OudsChatInputStateBasedSample
 * @sample com.orange.ouds.core.component.samples.OudsChatInputStateBasedWithAnnotatedErrorMessageSample
 * @sample com.orange.ouds.core.component.samples.OudsChatInputStateBasedWithAnnotatedHelperTextSample
 */
@Composable
fun OudsChatInput(
    textFieldState: TextFieldState,
    onSend: () -> Unit,
    modifier: Modifier = Modifier,
    label: String? = null,
    placeholder: String? = null,
    maxLines: Int = OudsChatInputMaxLines,
    bottomIconButtons: List<OudsChatInputBottomIconButton> = emptyList(),
    bottomContent: @Composable (OudsChatInputScope.() -> Unit)? = null,
    enabled: Boolean = true,
    readOnly: Boolean = false,
    loader: OudsTextInputLoader? = null,
    outlined: Boolean = false,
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
    OudsChatInput(
        textFieldState = textFieldState,
        onSend = onSend,
        modifier = modifier,
        label = label,
        placeholder = placeholder,
        maxLines = maxLines,
        bottomIconButtons = bottomIconButtons,
        bottomContent = bottomContent,
        enabled = enabled,
        readOnly = readOnly,
        loader = loader,
        outlined = outlined,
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
private fun OudsChatInput(
    textFieldState: TextFieldState,
    onSend: () -> Unit,
    modifier: Modifier = Modifier,
    label: String? = null,
    placeholder: String? = null,
    maxLines: Int = OudsChatInputMaxLines,
    bottomIconButtons: List<OudsChatInputBottomIconButton> = emptyList(),
    bottomContent: @Composable (OudsChatInputScope.() -> Unit)? = null,
    enabled: Boolean = true,
    readOnly: Boolean = false,
    loader: OudsTextInputLoader? = null,
    outlined: Boolean = false,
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
                    state
                )
                BasicTextField(
                    modifier = contentModifier.textInputSemantics(value, label, placeholder, null, null, visibleContent),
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
                            visibleContent = visibleContent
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
 * Chat input is a UI element that enables users to compose and send messages within a conversational interface. It provides a dedicated text entry area,
 * typically combined with a send action, to facilitate direct communication between users and a support service, or a conversational agent.
 *
 * Rounded corners can be enabled or disabled using [OudsThemeSettings.roundedCornerChatInputs] property in the settings of the theme provided when calling
 * the [com.orange.ouds.core.theme.OudsTheme] method.
 *
 * It is recommended to use state-based chat inputs rather than value-based ones, as they provide a more complete and reliable approach to managing
 * the state of a chat input.
 *
 * Note: This variant does not support a vertical scrollbar. For scrollbar functionality when text exceeds the available space, please use the state-based
 * version of [OudsChatInput].
 *
 * An overload accepting annotated types is available for rich text formatting.
 *
 * > Design name: Chat Input
 *
 * > Design version: 1.0.0
 *
 * @param value Input text to be shown in the text field.
 * @param onValueChange Callback that is triggered when the input service updates the text. An updated text comes as a parameter of the callback.
 * @param onSend Callback invoked when the send button is clicked.
 * @param modifier [Modifier] applied to the chat input.
 * @param label Label of the chat input. It describes the purpose of the input.
 * @param placeholder Text displayed when the chat input is empty. It provides a hint or guidance inside the field to suggest expected input.
 * @param maxLines The maximum height in terms of maximum number of visible lines. Must be between 2 and [OudsChatInputMaxLines] (inclusive). Values greater
 *   than [OudsChatInputMaxLines] will be capped at [OudsChatInputMaxLines].
 * @param bottomIconButtons The [OudsChatInputBottomIconButton] displayed at the bottom of the chat input for additional customizable options. These actions
 *   are limited to three.
 * @param bottomContent Optional custom content displayed at the bottom of the chat input. It will appear between bottom icon buttons and the send action button.
 * @param enabled Controls the enabled state of the chat input. When `false`, this chat input will not be focusable and will not react to input events.
 *   True by default.
 * @param readOnly Controls the read-only state of the chat input. When `true`, the text is visible but not editable.
 *   False by default.
 * @param loader An optional loading progress indicator displayed in the chat input to indicate an ongoing operation.
 * @param outlined Controls the style of the chat input. When `true`, it displays a minimalist input with a transparent background and a visible
 *   stroke outlining the field.
 * @param error Optional [OudsError] to indicate that the user input does not meet validation rules or expected formatting. Pass `null` if there is no error.
 * @param helperText An annotated helper text displayed below the chat input. It conveys additional information about the input field, such as how it will be
 *   used. It should ideally only take up a single line, though it may wrap to multiple lines if required.
 * @param helperLink An optional helper link displayed below or in place of the helper text.
 * @param constrainedMaxWidth When `true`, the chat input width is constrained to a maximum value defined by the design system.
 *   When `false`, no specific width constraint is applied, allowing the component to size itself or follow external modifiers.
 *   Defaults to `false`.
 * @param keyboardOptions Software keyboard options that contain configurations such as [KeyboardType] and [ImeAction].
 * @param keyboardActions When the input service emits an IME action, the corresponding callback is called. Note that this IME action may be different from what
 *   you specified in [KeyboardOptions.imeAction].
 * @param onTextLayout Callback that is executed when a new text layout is calculated. A [TextLayoutResult] object that callback provides contains paragraph
 *   information, size of the text, baselines and other details. The callback can be used to add additional decoration or functionality to the text.
 *   For example, to draw a cursor or selection around the text.
 * @param visualTransformation The visual transformation filter for changing the visual representation of the input. By default, no visual transformation is applied.
 * @param interactionSource An optional hoisted [MutableInteractionSource] for observing and emitting [Interaction]s for this chat input. Note that if `null`
 *   is provided, interactions will still happen internally.
 * @param skeleton A placeholder state of the component used when the content is not yet available (while loading). The component shows the correct visual
 *   structure but with placeholder elements (grey or shimmering blocks) instead of actual content.
 *   Can be set directly or inherited from [OudsSkeletonProvider]. See [OudsSkeleton] class documentation for all approaches.
 *
 * @sample com.orange.ouds.core.component.samples.OudsChatInputValueBasedSample
 * @sample com.orange.ouds.core.component.samples.OudsChatInputValueBasedErrorSample
 */
@Composable
fun OudsChatInput(
    value: String,
    onValueChange: (String) -> Unit,
    onSend: () -> Unit,
    modifier: Modifier = Modifier,
    label: String? = null,
    placeholder: String? = null,
    maxLines: Int = OudsChatInputMaxLines,
    bottomIconButtons: List<OudsChatInputBottomIconButton> = emptyList(),
    bottomContent: @Composable (OudsChatInputScope.() -> Unit)? = null,
    enabled: Boolean = true,
    readOnly: Boolean = false,
    loader: OudsTextInputLoader? = null,
    outlined: Boolean = false,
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
    OudsChatInput(
        value = value,
        onValueChange = onValueChange,
        onSend = onSend,
        modifier = modifier,
        label = label,
        placeholder = placeholder,
        maxLines = maxLines,
        bottomIconButtons = bottomIconButtons,
        bottomContent = bottomContent,
        enabled = enabled,
        readOnly = readOnly,
        loader = loader,
        outlined = outlined,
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
 * Chat input is a UI element that enables users to compose and send messages within a conversational interface. It provides a dedicated text entry area,
 * typically combined with a send action, to facilitate direct communication between users and a support service, or a conversational agent.
 *
 * Rounded corners can be enabled or disabled using [OudsThemeSettings.roundedCornerChatInputs] property in the settings of the theme provided when calling
 * the [com.orange.ouds.core.theme.OudsTheme] method.
 *
 * It is recommended to use state-based chat inputs rather than value-based ones, as they provide a more complete and reliable approach to managing
 * the state of a chat input.
 *
 * Note: This variant does not support a vertical scrollbar. For scrollbar functionality when text exceeds the available space, please use the state-based
 * version of [OudsChatInput].
 *
 * An overload accepting plain types is available for simple text without formatting.
 *
 * > Design name: Chat Input
 *
 * > Design version: 1.0.0
 *
 * @param value Input text to be shown in the text field.
 * @param onValueChange Callback that is triggered when the input service updates the text. An updated text comes as a parameter of the callback.
 * @param onSend Callback invoked when the send button is clicked.
 * @param modifier [Modifier] applied to the chat input.
 * @param label Label of the chat input. It describes the purpose of the input.
 * @param placeholder Text displayed when the chat input is empty. It provides a hint or guidance inside the field to suggest expected input.
 * @param maxLines The maximum height in terms of maximum number of visible lines. Must be between 2 and [OudsChatInputMaxLines] (inclusive). Values greater
 *   than [OudsChatInputMaxLines] will be capped at [OudsChatInputMaxLines].
 * @param bottomIconButtons The [OudsChatInputBottomIconButton] displayed at the bottom of the chat input for additional customizable options. These actions
 *   are limited to three.
 * @param bottomContent Optional custom content displayed at the bottom of the chat input. It will appear between bottom icon buttons and the send action button.
 * @param enabled Controls the enabled state of the chat input. When `false`, this chat input will not be focusable and will not react to input events.
 *   True by default.
 * @param readOnly Controls the read-only state of the chat input. When `true`, the text is visible but not editable.
 *   False by default.
 * @param loader An optional loading progress indicator displayed in the chat input to indicate an ongoing operation.
 * @param outlined Controls the style of the chat input. When `true`, it displays a minimalist input with a transparent background and a visible
 *   stroke outlining the field.
 * @param error Optional [OudsError] to indicate that the user input does not meet validation rules or expected formatting. Pass `null` if there is no error.
 * @param helperText An annotated helper text displayed below the chat input. It conveys additional information about the input field, such as how it will be
 *   used. It should ideally only take up a single line, though it may wrap to multiple lines if required.
 * @param helperLink An optional helper link displayed below or in place of the helper text.
 * @param constrainedMaxWidth When `true`, the chat input width is constrained to a maximum value defined by the design system.
 *   When `false`, no specific width constraint is applied, allowing the component to size itself or follow external modifiers.
 *   Defaults to `false`.
 * @param keyboardOptions Software keyboard options that contain configurations such as [KeyboardType] and [ImeAction].
 * @param keyboardActions When the input service emits an IME action, the corresponding callback is called. Note that this IME action may be different from what
 *   you specified in [KeyboardOptions.imeAction].
 * @param onTextLayout Callback that is executed when a new text layout is calculated. A [TextLayoutResult] object that callback provides contains paragraph
 *   information, size of the text, baselines and other details. The callback can be used to add additional decoration or functionality to the text.
 *   For example, to draw a cursor or selection around the text.
 * @param visualTransformation The visual transformation filter for changing the visual representation of the input. By default, no visual transformation is applied.
 * @param interactionSource An optional hoisted [MutableInteractionSource] for observing and emitting [Interaction]s for this chat input. Note that if `null`
 *   is provided, interactions will still happen internally.
 * @param skeleton A placeholder state of the component used when the content is not yet available (while loading). The component shows the correct visual
 *   structure but with placeholder elements (grey or shimmering blocks) instead of actual content.
 *   Can be set directly or inherited from [OudsSkeletonProvider]. See [OudsSkeleton] class documentation for all approaches.
 *
 * @sample com.orange.ouds.core.component.samples.OudsChatInputValueBasedSample
 * @sample com.orange.ouds.core.component.samples.OudsChatInputValueBasedWithAnnotatedErrorMessageSample
 * @sample com.orange.ouds.core.component.samples.OudsChatInputValueBasedWithAnnotatedHelperTextSample
 */
@Composable
fun OudsChatInput(
    value: String,
    onValueChange: (String) -> Unit,
    onSend: () -> Unit,
    modifier: Modifier = Modifier,
    label: String? = null,
    placeholder: String? = null,
    maxLines: Int = OudsChatInputMaxLines,
    bottomIconButtons: List<OudsChatInputBottomIconButton> = emptyList(),
    bottomContent: @Composable (OudsChatInputScope.() -> Unit)? = null,
    enabled: Boolean = true,
    readOnly: Boolean = false,
    loader: OudsTextInputLoader? = null,
    outlined: Boolean = false,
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
    OudsChatInput(
        value = value,
        onValueChange = onValueChange,
        onSend = onSend,
        modifier = modifier,
        label = label,
        placeholder = placeholder,
        maxLines = maxLines,
        bottomIconButtons = bottomIconButtons,
        bottomContent = bottomContent,
        enabled = enabled,
        readOnly = readOnly,
        loader = loader,
        outlined = outlined,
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
private fun OudsChatInput(
    value: String,
    onValueChange: (String) -> Unit,
    onSend: () -> Unit,
    modifier: Modifier = Modifier,
    label: String? = null,
    placeholder: String? = null,
    maxLines: Int = OudsChatInputMaxLines,
    bottomIconButtons: List<OudsChatInputBottomIconButton> = emptyList(),
    bottomContent: @Composable (OudsChatInputScope.() -> Unit)? = null,
    enabled: Boolean = true,
    readOnly: Boolean = false,
    loader: OudsTextInputLoader? = null,
    outlined: Boolean = false,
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
                    state
                )
                BasicTextField(
                    modifier = contentModifier.textInputSemantics(value, label, placeholder, null, null, visibleContent),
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
                            bottomContent = bottomContent,
                            loader = loader,
                            outlined = outlined,
                            error = error,
                            helperText = helperText,
                            annotatedHelperText = annotatedHelperText,
                            helperLink = helperLink,
                            constrainedMaxWidth = constrainedMaxWidth,
                            visibleContent = visibleContent
                        )
                    }
                )
            }
        }
    )
}

// TODO Add design guideline link when available
/**
 * Chat input is a UI element that enables users to compose and send messages within a conversational interface. It provides a dedicated text entry area,
 * typically combined with a send action, to facilitate direct communication between users and a support service, or a conversational agent.
 *
 * Rounded corners can be enabled or disabled using [OudsThemeSettings.roundedCornerChatInputs] property in the settings of the theme provided when calling
 * the [com.orange.ouds.core.theme.OudsTheme] method.
 *
 * It is recommended to use state-based chat inputs rather than value-based ones, as they provide a more complete and reliable approach to managing
 * the state of a chat input.
 *
 * Note: This variant does not support a vertical scrollbar. For scrollbar functionality when text exceeds the available space, please use the state-based
 * version of [OudsChatInput].
 *
 * An overload accepting annotated types is available for rich text formatting.
 *
 * > Design name: Chat Input
 *
 * > Design version: 1.0.0
 *
 * @param value The [androidx.compose.ui.text.input.TextFieldValue] to be shown in the chat input.
 * @param onValueChange Called when the input service updates the values in [TextFieldValue].
 * @param onSend Callback invoked when the send button is clicked.
 * @param modifier [Modifier] applied to the chat input.
 * @param label Label of the chat input. It describes the purpose of the input.
 * @param placeholder Text displayed when the chat input is empty. It provides a hint or guidance inside the field to suggest expected input.
 * @param maxLines The maximum height in terms of maximum number of visible lines. Must be between 2 and [OudsChatInputMaxLines] (inclusive). Values greater
 *   than [OudsChatInputMaxLines] will be capped at [OudsChatInputMaxLines].
 * @param bottomIconButtons The [OudsChatInputBottomIconButton] displayed at the bottom of the chat input for additional customizable options. These actions
 *   are limited to three.
 * @param bottomContent Optional custom content displayed at the bottom of the chat input. It will appear between bottom icon buttons and the send action button.
 * @param enabled Controls the enabled state of the chat input. When `false`, this chat input will not be focusable and will not react to input events.
 *   True by default.
 * @param readOnly Controls the read-only state of the chat input. When `true`, the text is visible but not editable.
 *   False by default.
 * @param loader An optional loading progress indicator displayed in the chat input to indicate an ongoing operation.
 * @param outlined Controls the style of the chat input. When `true`, it displays a minimalist input with a transparent background and a visible
 *   stroke outlining the field.
 * @param error Optional [OudsError] to indicate that the user input does not meet validation rules or expected formatting. Pass `null` if there is no error.
 * @param helperText An annotated helper text displayed below the chat input. It conveys additional information about the input field, such as how it will be
 *   used. It should ideally only take up a single line, though it may wrap to multiple lines if required.
 * @param helperLink An optional helper link displayed below or in place of the helper text.
 * @param constrainedMaxWidth When `true`, the chat input width is constrained to a maximum value defined by the design system.
 *   When `false`, no specific width constraint is applied, allowing the component to size itself or follow external modifiers.
 *   Defaults to `false`.
 * @param keyboardOptions Software keyboard options that contain configurations such as [KeyboardType] and [ImeAction].
 * @param keyboardActions When the input service emits an IME action, the corresponding callback is called. Note that this IME action may be different from what
 *   you specified in [KeyboardOptions.imeAction].
 * @param onTextLayout Callback that is executed when a new text layout is calculated. A [TextLayoutResult] object that callback provides contains paragraph
 *   information, size of the text, baselines and other details. The callback can be used to add additional decoration or functionality to the text.
 *   For example, to draw a cursor or selection around the text.
 * @param visualTransformation The visual transformation filter for changing the visual representation of the input. By default, no visual transformation is applied.
 * @param interactionSource An optional hoisted [MutableInteractionSource] for observing and emitting [Interaction]s for this chat input. Note that if `null`
 *   is provided, interactions will still happen internally.
 * @param skeleton A placeholder state of the component used when the content is not yet available (while loading). The component shows the correct visual
 *   structure but with placeholder elements (grey or shimmering blocks) instead of actual content.
 *   Can be set directly or inherited from [OudsSkeletonProvider]. See [OudsSkeleton] class documentation for all approaches.
 */
@Composable
fun OudsChatInput(
    value: TextFieldValue,
    onValueChange: (TextFieldValue) -> Unit,
    onSend: () -> Unit,
    modifier: Modifier = Modifier,
    label: String? = null,
    placeholder: String? = null,
    maxLines: Int = OudsChatInputMaxLines,
    bottomIconButtons: List<OudsChatInputBottomIconButton> = emptyList(),
    bottomContent: @Composable (OudsChatInputScope.() -> Unit)? = null,
    enabled: Boolean = true,
    readOnly: Boolean = false,
    loader: OudsTextInputLoader? = null,
    outlined: Boolean = false,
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
    OudsChatInput(
        value = value,
        onValueChange = onValueChange,
        onSend = onSend,
        modifier = modifier,
        label = label,
        placeholder = placeholder,
        maxLines = maxLines,
        bottomIconButtons = bottomIconButtons,
        bottomContent = bottomContent,
        enabled = enabled,
        readOnly = readOnly,
        loader = loader,
        outlined = outlined,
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
 * Chat input is a UI element that enables users to compose and send messages within a conversational interface. It provides a dedicated text entry area,
 * typically combined with a send action, to facilitate direct communication between users and a support service, or a conversational agent.
 *
 * Rounded corners can be enabled or disabled using [OudsThemeSettings.roundedCornerChatInputs] property in the settings of the theme provided when calling
 * the [com.orange.ouds.core.theme.OudsTheme] method.
 *
 * It is recommended to use state-based chat inputs rather than value-based ones, as they provide a more complete and reliable approach to managing
 * the state of a chat input.
 *
 * Note: This variant does not support a vertical scrollbar. For scrollbar functionality when text exceeds the available space, please use the state-based
 * version of [OudsChatInput].
 *
 * An overload accepting plain types is available for simple text without formatting.
 *
 * > Design name: Chat Input
 *
 * > Design version: 1.0.0
 *
 * @param value The [androidx.compose.ui.text.input.TextFieldValue] to be shown in the chat input.
 * @param onValueChange Called when the input service updates the values in [TextFieldValue].
 * @param onSend Callback invoked when the send button is clicked.
 * @param modifier [Modifier] applied to the chat input.
 * @param label Label of the chat input. It describes the purpose of the input.
 * @param placeholder Text displayed when the chat input is empty. It provides a hint or guidance inside the field to suggest expected input.
 * @param maxLines The maximum height in terms of maximum number of visible lines. Must be between 2 and [OudsChatInputMaxLines] (inclusive). Values greater
 *   than [OudsChatInputMaxLines] will be capped at [OudsChatInputMaxLines].
 * @param bottomIconButtons The [OudsChatInputBottomIconButton] displayed at the bottom of the chat input for additional customizable options. These actions
 *   are limited to three.
 * @param bottomContent Optional custom content displayed at the bottom of the chat input. It will appear between bottom icon buttons and the send action button.
 * @param enabled Controls the enabled state of the chat input. When `false`, this chat input will not be focusable and will not react to input events.
 *   True by default.
 * @param readOnly Controls the read-only state of the chat input. When `true`, the text is visible but not editable.
 *   False by default.
 * @param loader An optional loading progress indicator displayed in the chat input to indicate an ongoing operation.
 * @param outlined Controls the style of the chat input. When `true`, it displays a minimalist input with a transparent background and a visible
 *   stroke outlining the field.
 * @param error Optional [OudsError] to indicate that the user input does not meet validation rules or expected formatting. Pass `null` if there is no error.
 * @param helperText An annotated helper text displayed below the chat input. It conveys additional information about the input field, such as how it will be
 *   used. It should ideally only take up a single line, though it may wrap to multiple lines if required.
 * @param helperLink An optional helper link displayed below or in place of the helper text.
 * @param constrainedMaxWidth When `true`, the chat input width is constrained to a maximum value defined by the design system.
 *   When `false`, no specific width constraint is applied, allowing the component to size itself or follow external modifiers.
 *   Defaults to `false`.
 * @param keyboardOptions Software keyboard options that contain configurations such as [KeyboardType] and [ImeAction].
 * @param keyboardActions When the input service emits an IME action, the corresponding callback is called. Note that this IME action may be different from what
 *   you specified in [KeyboardOptions.imeAction].
 * @param onTextLayout Callback that is executed when a new text layout is calculated. A [TextLayoutResult] object that callback provides contains paragraph
 *   information, size of the text, baselines and other details. The callback can be used to add additional decoration or functionality to the text.
 *   For example, to draw a cursor or selection around the text.
 * @param visualTransformation The visual transformation filter for changing the visual representation of the input. By default, no visual transformation is applied.
 * @param interactionSource An optional hoisted [MutableInteractionSource] for observing and emitting [Interaction]s for this chat input. Note that if `null`
 *   is provided, interactions will still happen internally.
 * @param skeleton A placeholder state of the component used when the content is not yet available (while loading). The component shows the correct visual
 *   structure but with placeholder elements (grey or shimmering blocks) instead of actual content.
 *   Can be set directly or inherited from [OudsSkeletonProvider]. See [OudsSkeleton] class documentation for all approaches.
 */
@Composable
fun OudsChatInput(
    value: TextFieldValue,
    onValueChange: (TextFieldValue) -> Unit,
    onSend: () -> Unit,
    modifier: Modifier = Modifier,
    label: String? = null,
    placeholder: String? = null,
    maxLines: Int = OudsChatInputMaxLines,
    bottomIconButtons: List<OudsChatInputBottomIconButton> = emptyList(),
    bottomContent: @Composable (OudsChatInputScope.() -> Unit)? = null,
    enabled: Boolean = true,
    readOnly: Boolean = false,
    loader: OudsTextInputLoader? = null,
    outlined: Boolean = false,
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
    OudsChatInput(
        value = value,
        onValueChange = onValueChange,
        onSend = onSend,
        modifier = modifier,
        label = label,
        placeholder = placeholder,
        maxLines = maxLines,
        bottomIconButtons = bottomIconButtons,
        bottomContent = bottomContent,
        enabled = enabled,
        readOnly = readOnly,
        loader = loader,
        outlined = outlined,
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
private fun OudsChatInput(
    value: TextFieldValue,
    onValueChange: (TextFieldValue) -> Unit,
    onSend: () -> Unit,
    modifier: Modifier = Modifier,
    label: String? = null,
    placeholder: String? = null,
    maxLines: Int = OudsChatInputMaxLines,
    bottomIconButtons: List<OudsChatInputBottomIconButton> = emptyList(),
    bottomContent: @Composable (OudsChatInputScope.() -> Unit)? = null,
    enabled: Boolean = true,
    readOnly: Boolean = false,
    loader: OudsTextInputLoader? = null,
    outlined: Boolean = false,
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
                    state
                )
                BasicTextField(
                    modifier = contentModifier.textInputSemantics(value.text, label, placeholder, null, null, visibleContent),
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
                            bottomContent = bottomContent,
                            loader = loader,
                            outlined = outlined,
                            error = error,
                            helperText = helperText,
                            annotatedHelperText = annotatedHelperText,
                            helperLink = helperLink,
                            constrainedMaxWidth = constrainedMaxWidth,
                            visibleContent = visibleContent
                        )
                    }
                )
            }
        }
    )
}

/**
 * Maximum lines displayed in an OUDS Chat input.
 * This value defines the maximum height the component can reach. If the input exceeds this limit, a vertical scrollbar is enabled (in state-based variants)
 * to allow navigation through the text.
 *
 * @param maxLines The wished maximum lines, values greater than [OudsChatInputMaxLines] will be capped at [OudsChatInputMaxLines].
 * @return The effective maximum lines for the chat input.
 */
internal fun getChatInputEffectiveMaxLines(maxLines: Int) = min(maxLines, OudsChatInputMaxLines)

@Composable
internal fun OudsChatInputDecorator(
    innerTextField: @Composable () -> Unit,
    onSend: () -> Unit,
    state: OudsTextInputState,
    label: String?,
    placeholder: String?,
    bottomIconButtons: List<OudsChatInputBottomIconButton>,
    bottomContent: @Composable (OudsChatInputScope.() -> Unit)?,
    loader: OudsTextInputLoader?,
    outlined: Boolean,
    error: OudsError?,
    helperText: String?,
    annotatedHelperText: OudsAnnotatedHelperText?,
    helperLink: OudsTextInputHelperLink?,
    constrainedMaxWidth: Boolean,
    visibleContent: List<OudsTextInputContent>,
    scrollState: ScrollState = rememberScrollState(),
    assistant: Boolean = false,
    aiLegalNotice: String? = null,
    aboveTextFieldContent: @Composable (OudsChatInputScope.() -> Unit)? = null
) {
    val hasError = error != null
    val textInputTokens = OudsTheme.components.textInput
    val textAreaTokens = OudsTheme.components.textArea
    val buttonTokens = OudsTheme.components.button
    val borderWidth = textInputBorderWidth(state = state)
    val borderColor = textInputBorderColor(state = state, outlined = outlined, error = hasError)
    val backgroundColor = textInputBackgroundColor(state = state, outlined = outlined, error = hasError)
    val scope = remember { OudsChatInputScope() }

    Column(
        modifier = Modifier.widthIn(
            min = textInputTokens.size.minWidth,
            max = if (constrainedMaxWidth) textAreaTokens.size.maxWidth else Dp.Unspecified
        )
    ) {
        if (visibleContent.contains(OudsTextInputContent.AILegalNotice)) {
            OudsLabelText(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = textInputTokens.space.paddingBlock.helperText)
                    .semantics { hideFromAccessibility() },
                text = aiLegalNotice.orEmpty(),
                size = OudsLabelTextSize.Medium,
                color = if (state == OudsTextInputState.Disabled) OudsTheme.colorScheme.content.disabled else OudsTheme.colorScheme.content.muted,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
        Column(
            modifier = Modifier
                .chatInputBorder(
                    assistant = assistant,
                    borderWidth = borderWidth,
                    borderColor = borderColor,
                    state = state,
                    outlined = outlined,
                    error = error
                )
                .background(color = backgroundColor, shape = chatInputShape)
        ) {
            aboveTextFieldContent?.let {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = textInputTokens.space.paddingInline.default)
                        .padding(top = textInputTokens.space.paddingBlock.default)
                ) {
                    with(scope) {
                        this.state = OudsChatInputState.fromTextInputState(state)
                        aboveTextFieldContent(this)
                    }
                }
            }
            val isSmallLabel = visibleContent.contains(OudsTextInputContent.SmallLabel)
            Row(
                modifier = Modifier
                    .heightIn(min = textInputTokens.size.minHeight)
                    .padding(vertical = textAreaTokens.space.paddingBlock)
                    .padding(
                        start = textInputTokens.space.paddingInline.default,
                        end = with(textInputTokens) {
                            if (hasError || state == OudsTextInputState.Loading) space.paddingInline.leadingTrailingAction else space.paddingInline.default
                        }
                    )
                    .textAreaVerticalScrollBar(scrollState = scrollState),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(textInputTokens.space.columnGap.default)
            ) {
                // Central content
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(textInputTokens.space.rowGap.labelInput)
                ) {
                    // Label
                    if (visibleContent.contains(OudsTextInputContent.Label) || isSmallLabel) {
                        Text(
                            modifier = Modifier
                                .fillMaxWidth()
                                .semantics { hideFromAccessibility() },
                            text = label.orEmpty(),
                            style = if (isSmallLabel) OudsTheme.typography.label.small.default else OudsTheme.typography.label.large.default,
                            color = labelColor(state = state, error = hasError),
                            overflow = TextOverflow.Ellipsis
                        )
                    }

                    // Placeholder or value
                    Box(modifier = Modifier.fillMaxWidth()) {
                        if (visibleContent.contains(OudsTextInputContent.Placeholder)) {
                            Text(
                                modifier = Modifier.semantics { hideFromAccessibility() },
                                text = placeholder.orEmpty(),
                                style = OudsTheme.typography.label.large.default,
                                color = decorativeContentColor(state = state),
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                        if (!visibleContent.contains(OudsTextInputContent.Label)) {
                            innerTextField()
                        }
                    }
                }

                // Trailing elements (error icon or loader)
                if (visibleContent.contains(OudsTextInputContent.ErrorIcon) || visibleContent.contains(OudsTextInputContent.Loader)) {
                    Box(
                        modifier = Modifier
                            .widthIn(min = buttonTokens.size.minWidthDefault)
                            .padding(
                                horizontal = buttonTokens.space.inset.iconOnlyDefault,
                                vertical = textAreaTokens.space.paddingBlockEmptyTrailingContainer
                            )
                    ) {
                        // Error icon
                        if (visibleContent.contains(OudsTextInputContent.ErrorIcon)) {
                            OudsTextInputErrorIcon(errorMessage = error?.message, state = state)
                        }

                        // Loader
                        if (visibleContent.contains(OudsTextInputContent.Loader)) {
                            OudsTextInputCircularProgressIndicator(loader)
                        }
                    }
                }
            }

            // Bottom content
            Row(
                modifier = Modifier
                    .padding(bottom = textInputTokens.space.paddingBlock.default)
                    .padding(horizontal = textInputTokens.space.paddingInline.leadingTrailingAction)
                    .height(IntrinsicSize.Min),
                verticalAlignment = Alignment.CenterVertically
            ) {
                bottomIconButtons.take(3).forEach { bottomIconButton ->
                    bottomIconButton.Content(
                        extraParameters = OudsChatInputBottomIconButton.ExtraParameters(
                            enabled = state.areInteractionsEnabled
                        )
                    )
                }
                Box(modifier = Modifier.weight(1.0f)) {
                    with(scope) {
                        this.state = OudsChatInputState.fromTextInputState(state)
                        bottomContent?.invoke(this)
                    }
                }
                OudsChatInputBottomIconButton(
                    painterResource(OudsTheme.drawableResources.functional.actions.send),
                    stringResource(R.string.core_chatInput_send_a11y),
                    onClick = onSend
                ).Content(
                    extraParameters = OudsChatInputBottomIconButton.ExtraParameters(
                        enabled = state.areInteractionsEnabled
                    )
                )
            }
        }

        OudsTextInputBottomContent(
            state = state,
            error = error,
            helperText = helperText,
            annotatedHelperText = annotatedHelperText,
            helperLink = helperLink,
            horizontalPadding = OudsTheme.components.textInput.space.paddingInline.default,
            visibleContent = visibleContent,
            helperLinkDensity = OudsLinkDensity.Compact
        )
    }
}

internal val chatInputBorderRadius: Dp
    @Composable
    get() = with(OudsTheme.components.textInput) {
        if (LocalThemeSettings.current.roundedCornerChatInputs == true) border.radius.rounded else border.radius.default
    }

internal val chatInputShape: Shape
    @Composable
    get() = RoundedCornerShape(chatInputBorderRadius)

@Composable
private fun Modifier.chatInputBorder(
    assistant: Boolean,
    borderWidth: Dp?,
    borderColor: Color?,
    state: OudsTextInputState,
    outlined: Boolean,
    error: OudsError?
) = if (assistant) {
    assistantChatInputBorder(
        borderWidth = borderWidth,
        shape = chatInputShape,
        cornerRadius = chatInputBorderRadius,
        state = state,
        outlined = outlined,
        error = error
    )
} else {
    textInputBorder(
        borderWidth = borderWidth,
        borderColor = borderColor,
        shape = chatInputShape,
        cornerRadius = chatInputBorderRadius,
        state = state,
        outlined = outlined,
        error = error
    )
}

internal const val ChatInputMinLines: Int = 1

enum class OudsChatInputState : OudsComponentState {
    Enabled, Hovered, Disabled, Focused, ReadOnly, Loading, Skeleton;

    internal companion object {

        fun fromTextInputState(state: OudsTextInputState): OudsChatInputState {
            return when (state) {
                OudsTextInputState.Enabled -> Enabled
                OudsTextInputState.Hovered -> Hovered
                OudsTextInputState.Disabled -> Disabled
                OudsTextInputState.Focused -> Focused
                OudsTextInputState.ReadOnly -> ReadOnly
                OudsTextInputState.Loading -> Loading
                OudsTextInputState.Skeleton -> Skeleton
            }
        }
    }
}

class OudsChatInputBottomIconButton private constructor(
    graphicsObject: Any,
    contentDescription: String,
    override val tinted: Boolean,
    onClick: () -> Unit
) : OudsComponentIcon<OudsChatInputBottomIconButton.ExtraParameters, OudsChatInputBottomIconButton>(
    ExtraParameters::class.java,
    { graphicsObject },
    { contentDescription },
    onClick
) {

    class ExtraParameters internal constructor(
        internal val enabled: Boolean
    ) : OudsComponentContent.ExtraParameters()

    /**
     * Creates an instance of [OudsChatInputBottomIconButton].
     *
     * @param painter Painter of the icon.
     * @param contentDescription The content description associated with this [OudsChatInputBottomIconButton].
     * @param tinted Controls whether the icon should be tinted with the theme color. Defaults to `true`.
     *   When set to `false`, the icon is displayed with its original colors (e.g., for multi-color icons).
     *   Note that untinted icons must ensure sufficient contrast with the background for accessibility reasons.
     * @param onClick Callback invoked when the icon is clicked.
     */
    constructor(
        painter: Painter,
        contentDescription: String,
        tinted: Boolean = true,
        onClick: () -> Unit
    ) : this(painter as Any, contentDescription, tinted, onClick)

    /**
     * Creates an instance of [OudsChatInputBottomIconButton].
     *
     * @param imageVector Image vector of the icon.
     * @param contentDescription The content description associated with this [OudsChatInputBottomIconButton].
     * @param tinted Controls whether the icon should be tinted with the theme color. Defaults to `true`.
     *   When set to `false`, the icon is displayed with its original colors (e.g., for multi-color icons).
     *   Note that untinted icons must ensure sufficient contrast with the background for accessibility reasons.
     * @param onClick Callback invoked when the icon is clicked.
     */
    constructor(
        imageVector: ImageVector,
        contentDescription: String,
        tinted: Boolean = true,
        onClick: () -> Unit
    ) : this(imageVector as Any, contentDescription, tinted, onClick)

    /**
     * Creates an instance of [OudsChatInputBottomIconButton].
     *
     * @param bitmap Image bitmap of the icon.
     * @param contentDescription The content description associated with this [OudsChatInputBottomIconButton].
     * @param tinted Controls whether the icon should be tinted with the theme color. Defaults to `true`.
     *   When set to `false`, the icon is displayed with its original colors (e.g., for multi-color icons).
     *   Note that untinted icons must ensure sufficient contrast with the background for accessibility reasons.
     * @param onClick Callback invoked when the icon is clicked.
     */
    constructor(
        bitmap: ImageBitmap,
        contentDescription: String,
        tinted: Boolean = true,
        onClick: () -> Unit
    ) : this(bitmap as Any, contentDescription, tinted, onClick)

    override val enabled: Boolean?
        @Composable
        get() = extraParameters.enabled

    override val size: OudsButtonSize
        get() = OudsButtonSize.Small
}

class OudsChatInputScope {

    var state: OudsChatInputState by mutableStateOf(OudsChatInputState.Enabled)
        internal set
}

@Preview(name = "Light", heightDp = OudsPreviewableComponent.ChatInput.Default.PreviewHeightDp, device = OudsPreviewDevice)
@Preview(
    name = "Dark",
    uiMode = UI_MODE_NIGHT_YES or UI_MODE_TYPE_NORMAL,
    heightDp = OudsPreviewableComponent.ChatInput.Default.PreviewHeightDp,
    device = OudsPreviewDevice
)
@Composable
@Suppress("PreviewShouldNotBeCalledRecursively")
private fun PreviewOudsChatInput(@PreviewParameter(OudsChatInputPreviewParameterProvider::class) parameter: OudsChatInputPreviewParameter) {
    PreviewOudsChatInput(theme = getPreviewTheme(), darkThemeEnabled = isSystemInDarkTheme(), parameter = parameter)
}

@Composable
internal fun PreviewOudsChatInput(
    theme: OudsThemeContract,
    darkThemeEnabled: Boolean,
    parameter: OudsChatInputPreviewParameter
) = OudsPreview(theme = theme, darkThemeEnabled = darkThemeEnabled) {
    with(parameter) {
        PreviewEnumEntries<OudsTextInputState>(maxEnumEntriesInEachRow = 1) { _ ->
            OudsChatInput(
                textFieldState = rememberTextFieldState(value),
                onSend = {},
                label = label,
                placeholder = placeholder,
                bottomIconButtons = bottomIconButtons,
                bottomContent = bottomContent,
                outlined = outlined,
                error = error,
                helperText = helperText,
                helperLink = helperLink
            )
        }
    }
}

@Preview(heightDp = OudsPreviewableComponent.ChatInput.WithoutRoundedCorners.PreviewHeightDp, device = OudsPreviewDevice)
@Composable
@Suppress("PreviewShouldNotBeCalledRecursively")
private fun PreviewOudsChatInputWithoutRoundedCorners() = PreviewOudsChatInputWithoutRoundedCorners(theme = getPreviewTheme())

@Composable
internal fun PreviewOudsChatInputWithoutRoundedCorners(theme: OudsThemeContract) =
    OudsPreview(theme = theme.mapSettings { it.copy(roundedCornerChatInputs = false) }) {
        PreviewEnumEntries<OudsTextInputState>(maxEnumEntriesInEachRow = 1) {
            OudsChatInput(
                textFieldState = rememberTextFieldState(""),
                onSend = {},
                label = "Label"
            )
        }
    }

@Preview(widthDp = OudsPreviewableComponent.ChatInput.ConstrainedMaxWidth.PreviewWidthDp, device = OudsPreviewDevice)
@Composable
@Suppress("PreviewShouldNotBeCalledRecursively")
private fun PreviewOudsChatInputConstrainedMaxWidth(@PreviewParameter(OudsChatInputConstrainedMaxWidthPreviewParameterProvider::class) constrainedMaxWidth: Boolean) {
    PreviewOudsChatInputConstrainedMaxWidth(theme = getPreviewTheme(), constrainedMaxWidth = constrainedMaxWidth)
}

@Composable
internal fun PreviewOudsChatInputConstrainedMaxWidth(
    theme: OudsThemeContract,
    constrainedMaxWidth: Boolean
) = OudsPreview(modifier = Modifier.padding(all = PreviewPaddingDefault), theme = theme) {
    OudsChatInput(
        textFieldState = rememberTextFieldState(),
        onSend = {},
        label = "Label",
        placeholder = "Placeholder",
        helperText = "Helper text",
        helperLink = OudsTextInputHelperLink("Helper link") {},
        constrainedMaxWidth = constrainedMaxWidth
    )
}

@OudsPreview
@Composable
@Suppress("PreviewShouldNotBeCalledRecursively")
private fun PreviewOudsChatInputMaxLines(@PreviewParameter(OudsChatInputMaxLinesPreviewParameterProvider::class) maxLines: Int) =
    PreviewOudsChatInputMaxLines(theme = getPreviewTheme(), maxLines = maxLines)

@Composable
internal fun PreviewOudsChatInputMaxLines(
    theme: OudsThemeContract,
    maxLines: Int
) = OudsPreview(modifier = Modifier.padding(all = PreviewPaddingDefault), theme = theme) {
    Column(verticalArrangement = Arrangement.spacedBy(OudsTheme.spaces.fixed.medium)) {
        for (lineCount in listOf(1, 3, 15)) {
            OudsChatInput(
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
private fun PreviewOudsChatInputWithRichText(@PreviewParameter(OudsChatInputWithRichTextPreviewParameterProvider::class) error: Boolean) {
    PreviewOudsChatInputWithRichText(theme = getPreviewTheme(), darkThemeEnabled = isSystemInDarkTheme(), error = error)
}

@Composable
internal fun PreviewOudsChatInputWithRichText(
    theme: OudsThemeContract,
    darkThemeEnabled: Boolean,
    error: Boolean
) = OudsPreview(theme = theme, darkThemeEnabled = darkThemeEnabled) {
    OudsChatInput(
        textFieldState = rememberTextFieldState(),
        onSend = {},
        label = "Label",
        error = if (error) OudsError(buildPreviewAnnotatedErrorMessage()) else null,
        helperText = buildPreviewAnnotatedHelperText(),
    )
}

@Preview(heightDp = OudsPreviewableComponent.ChatInput.WithUntintedBottomIconButton.PreviewHeightDp, device = OudsPreviewDevice)
@Composable
@Suppress("PreviewShouldNotBeCalledRecursively")
private fun PreviewOudsChatInputWithUntintedBottomIconButton() {
    PreviewOudsChatInputWithUntintedBottomIconButton(theme = getPreviewTheme())
}

@Composable
internal fun PreviewOudsChatInputWithUntintedBottomIconButton(theme: OudsThemeContract) = OudsPreview(theme = theme) {
    PreviewEnumEntries<OudsTextInputState>(maxEnumEntriesInEachRow = 1) {
        OudsChatInput(
            textFieldState = rememberTextFieldState("Text"),
            onSend = {},
            label = "Label",
            bottomIconButtons = listOf(
                OudsChatInputBottomIconButton(rememberRainbowHeartPainter(), "", false) {}
            )
        )
    }
}

internal data class OudsChatInputPreviewParameter(
    val value: String,
    val label: String? = null,
    val outlined: Boolean = false,
    val placeholder: String? = null,
    val bottomIconButtons: List<OudsChatInputBottomIconButton> = emptyList(),
    val bottomContent: @Composable (OudsChatInputScope.() -> Unit)? = null,
    val error: OudsError? = null,
    val helperText: String? = null,
    val helperLink: OudsTextInputHelperLink? = null,
    val assistant: Boolean = false,
    val aiLegalNotice: String? = null,
    val aboveTextFieldContent: @Composable (OudsChatInputScope.() -> Unit)? = null
)

internal class OudsChatInputPreviewParameterProvider : BasicPreviewParameterProvider<OudsChatInputPreviewParameter>(*previewParameterValues.toTypedArray())

internal class OudsChatInputConstrainedMaxWidthPreviewParameterProvider : BasicPreviewParameterProvider<Boolean>(false, true)

internal class OudsChatInputMaxLinesPreviewParameterProvider : BasicPreviewParameterProvider<Int>(3, 6, 12)

internal class OudsChatInputWithRichTextPreviewParameterProvider : BasicPreviewParameterProvider<Boolean>(false, true)

private val previewParameterValues: List<OudsChatInputPreviewParameter>
    get() {
        val label = "Label"
        val placeholder = "Placeholder"
        val error = OudsError("Error message.")
        val helperText = "Helper text."
        val errorText = "Error text"
        return listOf(
            OudsChatInputPreviewParameter(value = "", label = label),
            OudsChatInputPreviewParameter(
                value = "",
                label = label,
                bottomIconButtons = listOf(
                    OudsChatInputBottomIconButton(Icons.Filled.Favorite, "") {},
                    OudsChatInputBottomIconButton(Icons.Filled.DateRange, "") {},
                    OudsChatInputBottomIconButton(Icons.Filled.MoreVert, "") {},
                    OudsChatInputBottomIconButton(Icons.Filled.Place, "") {}
                ),
                bottomContent = { PreviewCustomContent(modifier = Modifier.fillMaxHeight(), state = state) }
            ),
            OudsChatInputPreviewParameter(
                "Text content",
                label = label,
                placeholder = placeholder,
                helperText = helperText,
                helperLink = OudsTextInputHelperLink("Helper link") {}
            ),
            OudsChatInputPreviewParameter(errorText, label = label, error = error, helperText = helperText),
            OudsChatInputPreviewParameter("", label = label, outlined = true),
            OudsChatInputPreviewParameter(errorText, label = label, error = error, outlined = true)
        )
    }
