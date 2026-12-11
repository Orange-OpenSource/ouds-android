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
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.Interaction
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.sizeIn
import androidx.compose.foundation.layout.widthIn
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
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.editableText
import androidx.compose.ui.semantics.error
import androidx.compose.ui.semantics.hideFromAccessibility
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.AnnotatedString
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
import androidx.compose.ui.unit.dp
import com.orange.ouds.core.R
import com.orange.ouds.core.component.common.OudsComponentState
import com.orange.ouds.core.component.common.OudsError
import com.orange.ouds.core.component.common.bottomBorder
import com.orange.ouds.core.component.common.text.OudsAnnotatedHelperText
import com.orange.ouds.core.component.content.OudsComponentContent
import com.orange.ouds.core.component.content.OudsComponentIcon
import com.orange.ouds.core.extensions.InteractionState
import com.orange.ouds.core.extensions.collectInteractionStateAsState
import com.orange.ouds.core.extensions.iconSize
import com.orange.ouds.core.theme.LocalParentEnabled
import com.orange.ouds.core.theme.LocalSkeleton
import com.orange.ouds.core.theme.LocalThemeSettings
import com.orange.ouds.core.theme.OudsTheme
import com.orange.ouds.core.theme.takeUnlessHairline
import com.orange.ouds.core.utilities.CheckedContent
import com.orange.ouds.core.utilities.DisabledClickableDecorations
import com.orange.ouds.core.utilities.OudsPreview
import com.orange.ouds.core.utilities.OudsPreviewDevice
import com.orange.ouds.core.utilities.OudsPreviewLightDark
import com.orange.ouds.core.utilities.OudsPreviewableComponent
import com.orange.ouds.core.utilities.PreviewEnumEntries
import com.orange.ouds.core.utilities.PreviewPaddingDefault
import com.orange.ouds.core.utilities.buildPreviewAnnotatedErrorMessage
import com.orange.ouds.core.utilities.buildPreviewAnnotatedHelperText
import com.orange.ouds.core.utilities.getPreviewEnumEntry
import com.orange.ouds.core.utilities.getPreviewTheme
import com.orange.ouds.core.utilities.mapSettings
import com.orange.ouds.core.utilities.rememberRainbowHeartPainter
import com.orange.ouds.foundation.RestrictedOudsApi
import com.orange.ouds.foundation.extensions.orElse
import com.orange.ouds.foundation.utilities.BasicPreviewParameterProvider
import com.orange.ouds.theme.OudsThemeContract
import com.orange.ouds.theme.OudsThemeSettings

private const val ComponentName = "OudsTextInput"

/**
 * Text input is a UI element that allows to enter, edit, or select single-line textual data. Text input is one of the most fundamental form elements used
 * to capture user input such as names, emails, passwords, or search queries. It provides a visual and interactive affordance for text entry
 * while supporting labels, placeholders, icons, descriptions, and validation feedback.
 *
 * Rounded corners can be enabled or disabled using [OudsThemeSettings.roundedCornerTextInputs] property in the settings of the theme provided when calling
 * the [com.orange.ouds.core.theme.OudsTheme] method.
 *
 * It is recommended to use state-based text inputs rather than value-based ones, as they provide a more complete and reliable approach to managing
 * the state of a text input.
 *
 * An overload accepting annotated types is available for rich text formatting.
 *
 * > Design guidelines: [unified-design-system.orange.com](https://r.orange.fr/r/S-ouds-doc-text-input)
 *
 * > Design name: Text Input
 *
 * > Design version: 1.4.1
 *
 * @param textFieldState The editable text state of the text input, including both the text itself and position of the cursor or selection.
 * @param modifier [Modifier] applied to the text input.
 * @param label Label displayed above the text input. It describes the purpose of the input.
 * @param placeholder Text displayed when the text input is empty. It provides a hint or guidance inside the field to suggest expected input.
 * @param leadingIcon An optional leading icon displayed at the start of the text input. It helps indicate the purpose of the input (magnifying glass for search,
 *   envelope for email, etc.). Only use a leading icon if it adds clear functional or contextual value.
 * @param trailingIconButton An optional trailing icon button displayed at the end of the text input. It is used to provide actions related to the field:
 *   clear input, toggle password visibility, etc. It can also indicate status or feedback (error checkmark, loading spinner).
 * @param prefix Text placed before the user's input. Commonly used to indicate expected formatting such as a country code or a unit.
 * @param suffix Text placed after the user's input, often used to display a currency or a unit (e.g., kg, %, cm).
 * @param enabled Controls the enabled state of the text input. When `false`, this text input will not be focusable and will not react to input events.
 *   True by default.
 * @param readOnly Controls the read-only state of the text input. When `true`, the text is visible but not editable.
 *   False by default.
 * @param loader An optional loading progress indicator displayed in the text input to indicate an ongoing operation.
 * @param outlined Controls the style of the text input. When `true`, it displays a minimalist text input with a transparent background and a visible
 *   stroke outlining the field.
 * @param error Optional [OudsError] to indicate that the user input does not meet validation rules or expected formatting. Pass `null` if there is no error.
 * @param helperText An optional helper text displayed below the text input. It conveys additional information about the input field, such as how it will be
 *   used. It should ideally only take up a single line, though it may wrap to multiple lines if required.
 * @param helperLink An optional helper link displayed below or in place of the helper text.
 * @param constrainedMaxWidth When `true`, the text input width is constrained to a maximum value defined by the design system.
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
 * @param interactionSource An optional hoisted [MutableInteractionSource] for observing and emitting [Interaction]s for this text input. Note that if `null`
 *   is provided, interactions will still happen internally.
 * @param skeleton A placeholder state of the component used when the content is not yet available (while loading). The component shows the correct visual
 *   structure but with placeholder elements (grey or shimmering blocks) instead of actual content.
 *   Can be set directly or inherited from [OudsSkeletonProvider]. See [OudsSkeleton] class documentation for all approaches.
 *
 * @sample com.orange.ouds.core.component.samples.OudsTextInputStateBasedSample
 * @sample com.orange.ouds.core.component.samples.OudsTextInputStateBasedErrorSample
 * @sample com.orange.ouds.core.component.samples.OudsTextInputStateBasedWithUntintedLeadingIconSample
 */
@OptIn(ExperimentalVersionOverloading::class)
@Composable
fun OudsTextInput(
    textFieldState: TextFieldState,
    modifier: Modifier = Modifier,
    label: String? = null,
    placeholder: String? = null,
    leadingIcon: OudsTextInputLeadingIcon? = null,
    trailingIconButton: OudsTextInputTrailingIconButton? = null,
    prefix: String? = null,
    suffix: String? = null,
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
    @IntroducedAt("3.0.0") skeleton: OudsSkeleton? = LocalSkeleton.current
) {
    OudsTextInput(
        textFieldState = textFieldState,
        modifier = modifier,
        label = label,
        placeholder = placeholder,
        leadingIcon = leadingIcon,
        trailingIconButton = trailingIconButton,
        prefix = prefix,
        suffix = suffix,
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

/**
 * Text input is a UI element that allows to enter, edit, or select single-line textual data. Text input is one of the most fundamental form elements used
 * to capture user input such as names, emails, passwords, or search queries. It provides a visual and interactive affordance for text entry
 * while supporting labels, placeholders, icons, descriptions, and validation feedback.
 *
 * Rounded corners can be enabled or disabled using [OudsThemeSettings.roundedCornerTextInputs] property in the settings of the theme provided when calling
 * the [com.orange.ouds.core.theme.OudsTheme] method.
 *
 * It is recommended to use state-based text inputs rather than value-based ones, as they provide a more complete and reliable approach to managing
 * the state of a text input.
 *
 * An overload accepting plain types is available for simple text without formatting.
 *
 * > Design guidelines: [unified-design-system.orange.com](https://r.orange.fr/r/S-ouds-doc-text-input)
 *
 * > Design name: Text Input
 *
 * > Design version: 1.4.1
 *
 * @param textFieldState The editable text state of the text input, including both the text itself and position of the cursor or selection.
 * @param modifier [Modifier] applied to the text input.
 * @param label Label displayed above the text input. It describes the purpose of the input.
 * @param placeholder Text displayed when the text input is empty. It provides a hint or guidance inside the field to suggest expected input.
 * @param leadingIcon An optional leading icon displayed at the start of the text input. It helps indicate the purpose of the input (magnifying glass for search,
 *   envelope for email, etc.). Only use a leading icon if it adds clear functional or contextual value.
 * @param trailingIconButton An optional trailing icon button displayed at the end of the text input. It is used to provide actions related to the field:
 *   clear input, toggle password visibility, etc. It can also indicate status or feedback (error checkmark, loading spinner).
 * @param prefix Text placed before the user's input. Commonly used to indicate expected formatting such as a country code or a unit.
 * @param suffix Text placed after the user's input, often used to display a currency or a unit (e.g., kg, %, cm).
 * @param enabled Controls the enabled state of the text input. When `false`, this text input will not be focusable and will not react to input events.
 *   True by default.
 * @param readOnly Controls the read-only state of the text input. When `true`, the text is visible but not editable.
 *   False by default.
 * @param loader An optional loading progress indicator displayed in the text input to indicate an ongoing operation.
 * @param outlined Controls the style of the text input. When `true`, it displays a minimalist text input with a transparent background and a visible
 *   stroke outlining the field.
 * @param error Optional [OudsError] to indicate that the user input does not meet validation rules or expected formatting. Pass `null` if there is no error.
 * @param helperText An annotated helper text displayed below the text input. It conveys additional information about the input field, such as how it will be
 *   used. It should ideally only take up a single line, though it may wrap to multiple lines if required.
 * @param helperLink An optional helper link displayed below or in place of the helper text.
 * @param constrainedMaxWidth When `true`, the text input width is constrained to a maximum value defined by the design system.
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
 * @param interactionSource An optional hoisted [MutableInteractionSource] for observing and emitting [Interaction]s for this text input. Note that if `null`
 *   is provided, interactions will still happen internally.
 * @param skeleton A placeholder state of the component used when the content is not yet available (while loading). The component shows the correct visual
 *   structure but with placeholder elements (grey or shimmering blocks) instead of actual content.
 *   Can be set directly or inherited from [OudsSkeletonProvider]. See [OudsSkeleton] class documentation for all approaches.
 *
 * @sample com.orange.ouds.core.component.samples.OudsTextInputStateBasedSample
 * @sample com.orange.ouds.core.component.samples.OudsTextInputStateBasedWithAnnotatedErrorMessageSample
 * @sample com.orange.ouds.core.component.samples.OudsTextInputStateBasedWithAnnotatedHelperTextSample
 */
@OptIn(ExperimentalVersionOverloading::class)
@Composable
fun OudsTextInput(
    textFieldState: TextFieldState,
    modifier: Modifier = Modifier,
    label: String? = null,
    placeholder: String? = null,
    leadingIcon: OudsTextInputLeadingIcon? = null,
    trailingIconButton: OudsTextInputTrailingIconButton? = null,
    prefix: String? = null,
    suffix: String? = null,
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
    @IntroducedAt("3.0.0") skeleton: OudsSkeleton? = LocalSkeleton.current
) {
    OudsTextInput(
        textFieldState = textFieldState,
        modifier = modifier,
        label = label,
        placeholder = placeholder,
        leadingIcon = leadingIcon,
        trailingIconButton = trailingIconButton,
        prefix = prefix,
        suffix = suffix,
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
private fun OudsTextInput(
    textFieldState: TextFieldState,
    modifier: Modifier = Modifier,
    label: String? = null,
    placeholder: String? = null,
    leadingIcon: OudsTextInputLeadingIcon? = null,
    trailingIconButton: OudsTextInputTrailingIconButton? = null,
    prefix: String? = null,
    suffix: String? = null,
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
    val enabled = LocalParentEnabled.current && enabled
    @Suppress("NAME_SHADOWING") val interactionSource = interactionSource ?: remember { MutableInteractionSource() }
    val interactionState by interactionSource.collectInteractionStateAsState()
    val state = getTextInputState(enabled = enabled, readOnly = readOnly, loader = loader, skeleton = skeleton, interactionState = interactionState)

    val emptyText = textFieldState.text.isEmpty()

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
                    leadingIcon,
                    trailingIconButton,
                    prefix,
                    suffix,
                    error,
                    helperText,
                    annotatedHelperText,
                    helperLink,
                    state
                )
                BasicTextField(
                    modifier = contentModifier.textInputSemantics(value, label, placeholder, prefix, suffix, visibleContent),
                    state = textFieldState,
                    enabled = state.areInteractionsEnabled,
                    readOnly = readOnly,
                    textStyle = textInputTextStyle(state = state),
                    lineLimits = TextFieldLineLimits.SingleLine,
                    cursorBrush = textInputCursorBrush(state = state, error = error != null),
                    keyboardOptions = keyboardOptions,
                    onKeyboardAction = onKeyboardAction,
                    onTextLayout = onTextLayout,
                    inputTransformation = inputTransformation,
                    outputTransformation = outputTransformation,
                    interactionSource = interactionSource,
                    decorator = { innerTextField ->
                        OudsTextInputDecorator(
                            innerTextField = innerTextField,
                            value = value,
                            state = state,
                            label = label,
                            placeholder = placeholder,
                            leadingIcon = leadingIcon,
                            trailingIconButton = trailingIconButton,
                            prefix = prefix,
                            suffix = suffix,
                            loader = loader,
                            outlined = outlined,
                            error = error,
                            helperText = helperText,
                            annotatedHelperText = annotatedHelperText,
                            helperLink = helperLink,
                            constrainedMaxWidth = constrainedMaxWidth
                        )
                    }
                )
            }
        }
    )
}

/**
 * Text input is a UI element that allows to enter, edit, or select single-line textual data. Text input is one of the most fundamental form elements used
 * to capture user input such as names, emails, passwords, or search queries. It provides a visual and interactive affordance for text entry
 * while supporting labels, placeholders, icons, descriptions, and validation feedback.
 *
 * Rounded corners can be enabled or disabled using [OudsThemeSettings.roundedCornerTextInputs] property in the settings of the theme provided when calling
 * the [com.orange.ouds.core.theme.OudsTheme] method.
 *
 * It is recommended to use state-based text inputs rather than value-based ones, as they provide a more complete and reliable approach to managing
 * the state of a text input.
 *
 * An overload accepting annotated types is available for rich text formatting.
 *
 * > Design guidelines: [unified-design-system.orange.com](https://r.orange.fr/r/S-ouds-doc-text-input)
 *
 * > Design name: Text Input
 *
 * > Design version: 1.4.1
 *
 * @param value Input text to be shown in the text field.
 * @param onValueChange Callback that is triggered when the input service updates the text. An updated text comes as a parameter of the callback.
 * @param modifier [Modifier] applied to the text input.
 * @param label Label displayed above the text input. It describes the purpose of the input.
 * @param placeholder Text displayed when the text input is empty. It provides a hint or guidance inside the field to suggest expected input.
 * @param leadingIcon An optional leading icon displayed at the start of the text input. It helps indicate the purpose of the input (magnifying glass for search,
 *   envelope for email, etc.). Only use a leading icon if it adds clear functional or contextual value.
 * @param trailingIconButton An optional trailing icon button displayed at the end of the text input. It is used to provide actions related to the field:
 *   clear input, toggle password visibility, etc. It can also indicate status or feedback (error checkmark, loading spinner).
 * @param prefix Text placed before the user's input. Commonly used to indicate expected formatting such as a country code or a unit.
 * @param suffix Text placed after the user's input, often used to display a currency or a unit (e.g., kg, %, cm).
 * @param enabled Controls the enabled state of the text input. When `false`, this text input will not be focusable and will not react to input events.
 *   True by default.
 * @param readOnly Controls the read-only state of the text input. When `true`, the text is visible but not editable.
 *   False by default.
 * @param loader An optional loading progress indicator displayed in the text input to indicate an ongoing operation.
 * @param outlined Controls the style of the text input. When `true`, it displays a minimalist text input with a transparent background and a visible
 *   stroke outlining the field.
 * @param error Optional [OudsError] to indicate that the user input does not meet validation rules or expected formatting. Pass `null` if there is no error.
 * @param helperText An optional helper text displayed below the text input. It conveys additional information about the input field, such as how it will be
 *   used. It should ideally only take up a single line, though it may wrap to multiple lines if required.
 * @param helperLink An optional helper link displayed below or in place of the helper text.
 * @param constrainedMaxWidth When `true`, the text input width is constrained to a maximum value defined by the design system.
 *   When `false`, no specific width constraint is applied, allowing the component to size itself or follow external modifiers.
 *   Defaults to `false`.
 * @param keyboardOptions Software keyboard options that contain configuration such as [KeyboardType] and [ImeAction].
 * @param keyboardActions When the input service emits an IME action, the corresponding callback is called. Note that this IME action may be different from what
 *   you specified in [KeyboardOptions.imeAction].
 * @param onTextLayout Callback that is executed when a new text layout is calculated. A [TextLayoutResult] object that callback provides contains paragraph
 *   information, size of the text, baselines and other details. The callback can be used to add additional decoration or functionality to the text.
 *   For example, to draw a cursor or selection around the text.
 * @param visualTransformation The visual transformation filter for changing the visual representation of the input. By default, no visual transformation is applied.
 * @param interactionSource An optional hoisted [MutableInteractionSource] for observing and emitting [Interaction]s for this text input. Note that if `null`
 *   is provided, interactions will still happen internally.
 * @param skeleton A placeholder state of the component used when the content is not yet available (while loading). The component shows the correct visual
 *   structure but with placeholder elements (grey or shimmering blocks) instead of actual content.
 *   Can be set directly or inherited from [OudsSkeletonProvider]. See [OudsSkeleton] class documentation for all approaches.
 *
 * @sample com.orange.ouds.core.component.samples.OudsTextInputValueBasedSample
 * @sample com.orange.ouds.core.component.samples.OudsTextInputValueBasedErrorSample
 * @sample com.orange.ouds.core.component.samples.OudsTextInputValueBasedWithUntintedLeadingIconSample
 */
@OptIn(ExperimentalVersionOverloading::class)
@Composable
fun OudsTextInput(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    label: String? = null,
    placeholder: String? = null,
    leadingIcon: OudsTextInputLeadingIcon? = null,
    trailingIconButton: OudsTextInputTrailingIconButton? = null,
    prefix: String? = null,
    suffix: String? = null,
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
    @IntroducedAt("3.0.0") skeleton: OudsSkeleton? = LocalSkeleton.current
) {
    OudsTextInput(
        value = value,
        onValueChange = onValueChange,
        modifier = modifier,
        label = label,
        placeholder = placeholder,
        leadingIcon = leadingIcon,
        trailingIconButton = trailingIconButton,
        prefix = prefix,
        suffix = suffix,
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

/**
 * Text input is a UI element that allows to enter, edit, or select single-line textual data. Text input is one of the most fundamental form elements used
 * to capture user input such as names, emails, passwords, or search queries. It provides a visual and interactive affordance for text entry
 * while supporting labels, placeholders, icons, descriptions, and validation feedback.
 *
 * Rounded corners can be enabled or disabled using [OudsThemeSettings.roundedCornerTextInputs] property in the settings of the theme provided when calling
 * the [com.orange.ouds.core.theme.OudsTheme] method.
 *
 * It is recommended to use state-based text inputs rather than value-based ones, as they provide a more complete and reliable approach to managing
 * the state of a text input.
 *
 * An overload accepting plain types is available for simple text without formatting.
 *
 * > Design guidelines: [unified-design-system.orange.com](https://r.orange.fr/r/S-ouds-doc-text-input)
 *
 * > Design name: Text Input
 *
 * > Design version: 1.4.1
 *
 * @param value Input text to be shown in the text field.
 * @param onValueChange Callback that is triggered when the input service updates the text. An updated text comes as a parameter of the callback.
 * @param modifier [Modifier] applied to the text input.
 * @param label Label displayed above the text input. It describes the purpose of the input.
 * @param placeholder Text displayed when the text input is empty. It provides a hint or guidance inside the field to suggest expected input.
 * @param leadingIcon An optional leading icon displayed at the start of the text input. It helps indicate the purpose of the input (magnifying glass for search,
 *   envelope for email, etc.). Only use a leading icon if it adds clear functional or contextual value.
 * @param trailingIconButton An optional trailing icon button displayed at the end of the text input. It is used to provide actions related to the field:
 *   clear input, toggle password visibility, etc. It can also indicate status or feedback (error checkmark, loading spinner).
 * @param prefix Text placed before the user's input. Commonly used to indicate expected formatting such as a country code or a unit.
 * @param suffix Text placed after the user's input, often used to display a currency or a unit (e.g., kg, %, cm).
 * @param enabled Controls the enabled state of the text input. When `false`, this text input will not be focusable and will not react to input events.
 *   True by default.
 * @param readOnly Controls the read-only state of the text input. When `true`, the text is visible but not editable.
 *   False by default.
 * @param loader An optional loading progress indicator displayed in the text input to indicate an ongoing operation.
 * @param outlined Controls the style of the text input. When `true`, it displays a minimalist text input with a transparent background and a visible
 *   stroke outlining the field.
 * @param error Optional [OudsError] to indicate that the user input does not meet validation rules or expected formatting. Pass `null` if there is no error.
 * @param helperText An annotated helper text displayed below the text input. It conveys additional information about the input field, such as how it will be
 *   used. It should ideally only take up a single line, though it may wrap to multiple lines if required.
 * @param helperLink An optional helper link displayed below or in place of the helper text.
 * @param constrainedMaxWidth When `true`, the text input width is constrained to a maximum value defined by the design system.
 *   When `false`, no specific width constraint is applied, allowing the component to size itself or follow external modifiers.
 *   Defaults to `false`.
 * @param keyboardOptions Software keyboard options that contain configuration such as [KeyboardType] and [ImeAction].
 * @param keyboardActions When the input service emits an IME action, the corresponding callback is called. Note that this IME action may be different from what
 *   you specified in [KeyboardOptions.imeAction].
 * @param onTextLayout Callback that is executed when a new text layout is calculated. A [TextLayoutResult] object that callback provides contains paragraph
 *   information, size of the text, baselines and other details. The callback can be used to add additional decoration or functionality to the text.
 *   For example, to draw a cursor or selection around the text.
 * @param visualTransformation The visual transformation filter for changing the visual representation of the input. By default, no visual transformation is applied.
 * @param interactionSource An optional hoisted [MutableInteractionSource] for observing and emitting [Interaction]s for this text input. Note that if `null`
 *   is provided, interactions will still happen internally.
 * @param skeleton A placeholder state of the component used when the content is not yet available (while loading). The component shows the correct visual
 *   structure but with placeholder elements (grey or shimmering blocks) instead of actual content.
 *   Can be set directly or inherited from [OudsSkeletonProvider]. See [OudsSkeleton] class documentation for all approaches.
 *
 * @sample com.orange.ouds.core.component.samples.OudsTextInputValueBasedSample
 * @sample com.orange.ouds.core.component.samples.OudsTextInputValueBasedWithAnnotatedErrorMessageSample
 * @sample com.orange.ouds.core.component.samples.OudsTextInputValueBasedWithAnnotatedHelperTextSample
 */
@OptIn(ExperimentalVersionOverloading::class)
@Composable
fun OudsTextInput(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    label: String? = null,
    placeholder: String? = null,
    leadingIcon: OudsTextInputLeadingIcon? = null,
    trailingIconButton: OudsTextInputTrailingIconButton? = null,
    prefix: String? = null,
    suffix: String? = null,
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
    @IntroducedAt("3.0.0") skeleton: OudsSkeleton? = LocalSkeleton.current
) {
    OudsTextInput(
        value = value,
        onValueChange = onValueChange,
        modifier = modifier,
        label = label,
        placeholder = placeholder,
        leadingIcon = leadingIcon,
        trailingIconButton = trailingIconButton,
        prefix = prefix,
        suffix = suffix,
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
private fun OudsTextInput(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    label: String? = null,
    placeholder: String? = null,
    leadingIcon: OudsTextInputLeadingIcon? = null,
    trailingIconButton: OudsTextInputTrailingIconButton? = null,
    prefix: String? = null,
    suffix: String? = null,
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
                    leadingIcon,
                    trailingIconButton,
                    prefix,
                    suffix,
                    error,
                    helperText,
                    annotatedHelperText,
                    helperLink,
                    state
                )
                BasicTextField(
                    modifier = contentModifier.textInputSemantics(value, label, placeholder, prefix, suffix, visibleContent),
                    value = value,
                    onValueChange = onValueChange,
                    enabled = state.areInteractionsEnabled,
                    readOnly = readOnly,
                    textStyle = textInputTextStyle(state = state),
                    singleLine = true,
                    cursorBrush = textInputCursorBrush(state = state, error = error != null),
                    keyboardOptions = keyboardOptions,
                    keyboardActions = keyboardActions,
                    onTextLayout = onTextLayout,
                    visualTransformation = visualTransformation,
                    interactionSource = interactionSource,
                    decorationBox = { innerTextField ->
                        OudsTextInputDecorator(
                            innerTextField = innerTextField,
                            value = value,
                            state = state,
                            label = label,
                            placeholder = placeholder,
                            leadingIcon = leadingIcon,
                            trailingIconButton = trailingIconButton,
                            prefix = prefix,
                            suffix = suffix,
                            loader = loader,
                            outlined = outlined,
                            error = error,
                            helperText = helperText,
                            annotatedHelperText = annotatedHelperText,
                            helperLink = helperLink,
                            constrainedMaxWidth = constrainedMaxWidth
                        )
                    }
                )
            }
        }
    )
}

/**
 * Text input is a UI element that allows to enter, edit, or select single-line textual data. Text input is one of the most fundamental form elements used
 * to capture user input such as names, emails, passwords, or search queries. It provides a visual and interactive affordance for text entry
 * while supporting labels, placeholders, icons, descriptions, and validation feedback.
 *
 * Rounded corners can be enabled or disabled using [OudsThemeSettings.roundedCornerTextInputs] property in the settings of the theme provided when calling
 * the [com.orange.ouds.core.theme.OudsTheme] method.
 *
 * It is recommended to use state-based text inputs rather than value-based ones, as they provide a more complete and reliable approach to managing
 * the state of a text input.
 *
 * An overload accepting annotated types is available for rich text formatting.
 *
 * > Design guidelines: [unified-design-system.orange.com](https://r.orange.fr/r/S-ouds-doc-text-input)
 *
 * > Design name: Text Input
 *
 * > Design version: 1.4.1
 *
 * @param value The [androidx.compose.ui.text.input.TextFieldValue] to be shown in the text input.
 * @param onValueChange Called when the input service updates the values in [TextFieldValue].
 * @param modifier [Modifier] applied to the text input.
 * @param label Label displayed above the text input. It describes the purpose of the input.
 * @param placeholder Text displayed when the text input is empty. It provides a hint or guidance inside the field to suggest expected input.
 * @param leadingIcon An optional leading icon displayed at the start of the text input. It helps indicate the purpose of the input (magnifying glass for search,
 *   envelope for email, etc.). Only use a leading icon if it adds clear functional or contextual value.
 * @param trailingIconButton An optional trailing icon button displayed at the end of the text input. It is used to provide actions related to the field:
 *   clear input, toggle password visibility, etc. It can also indicate status or feedback (error checkmark, loading spinner).
 * @param prefix Text placed before the user's input. Commonly used to indicate expected formatting such as a country code or a unit.
 * @param suffix Text placed after the user's input, often used to display a currency or a unit (e.g., kg, %, cm).
 * @param enabled Controls the enabled state of the text input. When `false`, this text input will not be focusable and will not react to input events.
 *   True by default.
 * @param readOnly Controls the read-only state of the text input. When `true`, the text is visible but not editable.
 *   False by default.
 * @param loader An optional loading progress indicator displayed in the text input to indicate an ongoing operation.
 * @param outlined Controls the style of the text input. When `true`, it displays a minimalist text input with a transparent background and a visible
 *   stroke outlining the field.
 * @param error Optional [OudsError] to indicate that the user input does not meet validation rules or expected formatting. Pass `null` if there is no error.
 * @param helperText An optional helper text displayed below the text input. It conveys additional information about the input field, such as how it will be
 *   used. It should ideally only take up a single line, though it may wrap to multiple lines if required.
 * @param helperLink An optional helper link displayed below or in place of the helper text.
 * @param constrainedMaxWidth When `true`, the text input width is constrained to a maximum value defined by the design system.
 *   When `false`, no specific width constraint is applied, allowing the component to size itself or follow external modifiers.
 *   Defaults to `false`.
 * @param keyboardOptions Software keyboard options that contain configuration such as [KeyboardType] and [ImeAction].
 * @param keyboardActions When the input service emits an IME action, the corresponding callback is called. Note that this IME action may be different from what
 *   you specified in [KeyboardOptions.imeAction].
 * @param onTextLayout Callback that is executed when a new text layout is calculated. A [TextLayoutResult] object that callback provides contains paragraph
 *   information, size of the text, baselines and other details. The callback can be used to add additional decoration or functionality to the text.
 *   For example, to draw a cursor or selection around the text.
 * @param visualTransformation The visual transformation filter for changing the visual representation of the input. By default, no visual transformation is applied.
 * @param interactionSource An optional hoisted [MutableInteractionSource] for observing and emitting [Interaction]s for this text input. Note that if `null`
 *   is provided, interactions will still happen internally.
 * @param skeleton A placeholder state of the component used when the content is not yet available (while loading). The component shows the correct visual
 *   structure but with placeholder elements (grey or shimmering blocks) instead of actual content.
 *   Can be set directly or inherited from [OudsSkeletonProvider]. See [OudsSkeleton] class documentation for all approaches.
 *
 * @sample com.orange.ouds.core.component.samples.OudsTextInputValueBasedSample
 * @sample com.orange.ouds.core.component.samples.OudsTextInputValueBasedErrorSample
 */
@OptIn(ExperimentalVersionOverloading::class)
@Composable
fun OudsTextInput(
    value: TextFieldValue,
    onValueChange: (TextFieldValue) -> Unit,
    modifier: Modifier = Modifier,
    label: String? = null,
    placeholder: String? = null,
    leadingIcon: OudsTextInputLeadingIcon? = null,
    trailingIconButton: OudsTextInputTrailingIconButton? = null,
    prefix: String? = null,
    suffix: String? = null,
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
    @IntroducedAt("3.0.0") skeleton: OudsSkeleton? = LocalSkeleton.current
) {
    OudsTextInput(
        value = value,
        onValueChange = onValueChange,
        modifier = modifier,
        label = label,
        placeholder = placeholder,
        leadingIcon = leadingIcon,
        trailingIconButton = trailingIconButton,
        prefix = prefix,
        suffix = suffix,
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

/**
 * Text input is a UI element that allows to enter, edit, or select single-line textual data. Text input is one of the most fundamental form elements used
 * to capture user input such as names, emails, passwords, or search queries. It provides a visual and interactive affordance for text entry
 * while supporting labels, placeholders, icons, descriptions, and validation feedback.
 *
 * Rounded corners can be enabled or disabled using [OudsThemeSettings.roundedCornerTextInputs] property in the settings of the theme provided when calling
 * the [com.orange.ouds.core.theme.OudsTheme] method.
 *
 * It is recommended to use state-based text inputs rather than value-based ones, as they provide a more complete and reliable approach to managing
 * the state of a text input.
 *
 * An overload accepting plain types is available for simple text without formatting.
 *
 * > Design guidelines: [unified-design-system.orange.com](https://r.orange.fr/r/S-ouds-doc-text-input)
 *
 * > Design name: Text Input
 *
 * > Design version: 1.4.1
 *
 * @param value The [androidx.compose.ui.text.input.TextFieldValue] to be shown in the text input.
 * @param onValueChange Called when the input service updates the values in [TextFieldValue].
 * @param modifier [Modifier] applied to the text input.
 * @param label Label displayed above the text input. It describes the purpose of the input.
 * @param placeholder Text displayed when the text input is empty. It provides a hint or guidance inside the field to suggest expected input.
 * @param leadingIcon An optional leading icon displayed at the start of the text input. It helps indicate the purpose of the input (magnifying glass for search,
 *   envelope for email, etc.). Only use a leading icon if it adds clear functional or contextual value.
 * @param trailingIconButton An optional trailing icon button displayed at the end of the text input. It is used to provide actions related to the field:
 *   clear input, toggle password visibility, etc. It can also indicate status or feedback (error checkmark, loading spinner).
 * @param prefix Text placed before the user's input. Commonly used to indicate expected formatting such as a country code or a unit.
 * @param suffix Text placed after the user's input, often used to display a currency or a unit (e.g., kg, %, cm).
 * @param enabled Controls the enabled state of the text input. When `false`, this text input will not be focusable and will not react to input events.
 *   True by default.
 * @param readOnly Controls the read-only state of the text input. When `true`, the text is visible but not editable.
 *   False by default.
 * @param loader An optional loading progress indicator displayed in the text input to indicate an ongoing operation.
 * @param outlined Controls the style of the text input. When `true`, it displays a minimalist text input with a transparent background and a visible
 *   stroke outlining the field.
 * @param error Optional [OudsError] to indicate that the user input does not meet validation rules or expected formatting. Pass `null` if there is no error.
 * @param helperText An annotated helper text displayed below the text input. It conveys additional information about the input field, such as how it will be
 *   used. It should ideally only take up a single line, though it may wrap to multiple lines if required.
 * @param helperLink An optional helper link displayed below or in place of the helper text.
 * @param constrainedMaxWidth When `true`, the text input width is constrained to a maximum value defined by the design system.
 *   When `false`, no specific width constraint is applied, allowing the component to size itself or follow external modifiers.
 *   Defaults to `false`.
 * @param keyboardOptions Software keyboard options that contain configuration such as [KeyboardType] and [ImeAction].
 * @param keyboardActions When the input service emits an IME action, the corresponding callback is called. Note that this IME action may be different from what
 *   you specified in [KeyboardOptions.imeAction].
 * @param onTextLayout Callback that is executed when a new text layout is calculated. A [TextLayoutResult] object that callback provides contains paragraph
 *   information, size of the text, baselines and other details. The callback can be used to add additional decoration or functionality to the text.
 *   For example, to draw a cursor or selection around the text.
 * @param visualTransformation The visual transformation filter for changing the visual representation of the input. By default, no visual transformation is applied.
 * @param interactionSource An optional hoisted [MutableInteractionSource] for observing and emitting [Interaction]s for this text input. Note that if `null`
 *   is provided, interactions will still happen internally.
 * @param skeleton A placeholder state of the component used when the content is not yet available (while loading). The component shows the correct visual
 *   structure but with placeholder elements (grey or shimmering blocks) instead of actual content.
 *   Can be set directly or inherited from [OudsSkeletonProvider]. See [OudsSkeleton] class documentation for all approaches.
 *
 * @sample com.orange.ouds.core.component.samples.OudsTextInputValueBasedSample
 * @sample com.orange.ouds.core.component.samples.OudsTextInputValueBasedWithAnnotatedErrorMessageSample
 * @sample com.orange.ouds.core.component.samples.OudsTextInputValueBasedWithAnnotatedHelperTextSample
 */
@OptIn(ExperimentalVersionOverloading::class)
@Composable
fun OudsTextInput(
    value: TextFieldValue,
    onValueChange: (TextFieldValue) -> Unit,
    modifier: Modifier = Modifier,
    label: String? = null,
    placeholder: String? = null,
    leadingIcon: OudsTextInputLeadingIcon? = null,
    trailingIconButton: OudsTextInputTrailingIconButton? = null,
    prefix: String? = null,
    suffix: String? = null,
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
    @IntroducedAt("3.0.0") skeleton: OudsSkeleton? = LocalSkeleton.current
) {
    OudsTextInput(
        value = value,
        onValueChange = onValueChange,
        modifier = modifier,
        label = label,
        placeholder = placeholder,
        leadingIcon = leadingIcon,
        trailingIconButton = trailingIconButton,
        prefix = prefix,
        suffix = suffix,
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
private fun OudsTextInput(
    value: TextFieldValue,
    onValueChange: (TextFieldValue) -> Unit,
    modifier: Modifier = Modifier,
    label: String? = null,
    placeholder: String? = null,
    leadingIcon: OudsTextInputLeadingIcon? = null,
    trailingIconButton: OudsTextInputTrailingIconButton? = null,
    prefix: String? = null,
    suffix: String? = null,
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
                    leadingIcon,
                    trailingIconButton,
                    prefix,
                    suffix,
                    error,
                    helperText,
                    annotatedHelperText,
                    helperLink,
                    state
                )
                BasicTextField(
                    modifier = contentModifier.textInputSemantics(value.text, label, placeholder, prefix, suffix, visibleContent),
                    value = value,
                    onValueChange = onValueChange,
                    enabled = state.areInteractionsEnabled,
                    readOnly = readOnly,
                    textStyle = textInputTextStyle(state = state),
                    singleLine = true,
                    cursorBrush = textInputCursorBrush(state = state, error = error != null),
                    keyboardOptions = keyboardOptions,
                    keyboardActions = keyboardActions,
                    onTextLayout = onTextLayout,
                    visualTransformation = visualTransformation,
                    interactionSource = interactionSource,
                    decorationBox = { innerTextField ->
                        OudsTextInputDecorator(
                            innerTextField = innerTextField,
                            value = value.text,
                            state = state,
                            label = label,
                            placeholder = placeholder,
                            leadingIcon = leadingIcon,
                            trailingIconButton = trailingIconButton,
                            prefix = prefix,
                            suffix = suffix,
                            loader = loader,
                            outlined = outlined,
                            error = error,
                            helperText = helperText,
                            annotatedHelperText = annotatedHelperText,
                            helperLink = helperLink,
                            constrainedMaxWidth = constrainedMaxWidth
                        )
                    }
                )
            }
        }
    )
}

internal enum class OudsTextInputContent {

    Value, Label, SmallLabel, LeadingIcon, TrailingIconButton, Placeholder, Prefix, Suffix, Loader, ErrorIcon, ErrorMessage, HelperText, HelperLink, AILegalNotice
}

internal fun getVisibleTextInputContent(
    value: String,
    label: String?,
    placeholder: String?,
    leadingIcon: OudsTextInputLeadingIcon?,
    trailingIconButton: OudsTextInputTrailingIconButton?,
    prefix: String?,
    suffix: String?,
    error: OudsError?,
    helperText: String?,
    annotatedHelperText: OudsAnnotatedHelperText?,
    helperLink: OudsTextInputHelperLink?,
    state: OudsTextInputState,
    aiLegalNotice: String? = null
): List<OudsTextInputContent> {
    return buildList {
        val isSmallLabel = value.isNotEmpty() || !placeholder.isNullOrBlank() || state == OudsTextInputState.Focused
        if (leadingIcon != null) {
            add(OudsTextInputContent.LeadingIcon)
        }
        if (!label.isNullOrBlank() && isSmallLabel) {
            add(OudsTextInputContent.SmallLabel)
        }
        if (!prefix.isNullOrBlank() && isSmallLabel) {
            add(OudsTextInputContent.Prefix)
        }
        if (value.isNotEmpty()) {
            add(OudsTextInputContent.Value)
        }
        if (value.isEmpty() && !placeholder.isNullOrBlank()) {
            add(OudsTextInputContent.Placeholder)
        }
        if (value.isEmpty() && placeholder.isNullOrBlank() && !label.isNullOrBlank() && !isSmallLabel) {
            add(OudsTextInputContent.Label)
        }
        if (!suffix.isNullOrBlank() && isSmallLabel) {
            add(OudsTextInputContent.Suffix)
        }
        if (error != null) {
            add(OudsTextInputContent.ErrorIcon)
        }
        if (state == OudsTextInputState.Loading) {
            add(OudsTextInputContent.Loader)
        }
        if (trailingIconButton != null && state != OudsTextInputState.Loading) {
            add(OudsTextInputContent.TrailingIconButton)
        }
        if (error != null && error.message.isNotBlank()) {
            add(OudsTextInputContent.ErrorMessage)
        }
        if (error == null && !helperText.orElse { annotatedHelperText?.text }.isNullOrBlank()) {
            add(OudsTextInputContent.HelperText)
        }
        if (helperLink != null) {
            add(OudsTextInputContent.HelperLink)
        }
        if (!aiLegalNotice.isNullOrBlank()) {
            add(OudsTextInputContent.AILegalNotice)
        }
    }
}

internal fun Modifier.textInputSemantics(
    value: String,
    label: String?,
    placeholder: String?,
    prefix: String?,
    suffix: String?,
    visibleContent: List<OudsTextInputContent>,
    aiLegalNotice: String? = null
): Modifier {
    return semantics {
        editableText = AnnotatedString("") // This removes the default vocalization of the text field value
        contentDescription = visibleContent
            .sortedBy {
                listOf(
                    OudsTextInputContent.AILegalNotice,
                    OudsTextInputContent.SmallLabel,
                    OudsTextInputContent.Prefix,
                    OudsTextInputContent.Value,
                    OudsTextInputContent.Label,
                    OudsTextInputContent.Placeholder,
                    OudsTextInputContent.Suffix
                ).indexOf(it)
            }
            .mapNotNull { content ->
                when (content) {
                    OudsTextInputContent.AILegalNotice -> aiLegalNotice
                    OudsTextInputContent.Value -> value
                    OudsTextInputContent.Label,
                    OudsTextInputContent.SmallLabel -> label
                    OudsTextInputContent.Placeholder -> placeholder.takeIf { !visibleContent.contains(OudsTextInputContent.HelperText) }
                    OudsTextInputContent.Prefix -> prefix.takeIf { visibleContent.contains(OudsTextInputContent.Value) }
                    OudsTextInputContent.Suffix -> suffix.takeIf { visibleContent.contains(OudsTextInputContent.Value) }
                    OudsTextInputContent.ErrorMessage,
                    OudsTextInputContent.HelperText,
                    OudsTextInputContent.HelperLink,
                    OudsTextInputContent.ErrorIcon,
                    OudsTextInputContent.LeadingIcon,
                    OudsTextInputContent.TrailingIconButton,
                    OudsTextInputContent.Loader -> null // These elements are vocalized independently
                }
            }
            .joinToString()
    }
}

@Composable
internal fun CheckedTextInput(
    componentName: String,
    state: OudsTextInputState,
    emptyText: Boolean,
    readOnly: Boolean,
    error: OudsError?,
    basicTextField: @Composable () -> Unit,
) {
    val isForbidden = (state == OudsTextInputState.Loading && (emptyText || error != null)) || (error != null && state in listOf(
        OudsTextInputState.ReadOnly,
        OudsTextInputState.Disabled
    ))

    CheckedContent(
        expression = !isForbidden,
        exceptionMessage = {
            if (state == OudsTextInputState.Loading) {
                "An $componentName with error parameter activated or an empty value cannot have a loader."
            } else {
                val parameter = if (readOnly) "readOnly" else "disabled"
                "An $componentName set to $parameter with error parameter activated is not allowed."
            }
        },
        previewMessage = {
            if (state == OudsTextInputState.Loading) {
                val statusDescription = if (error != null) "Error" else "Empty"
                "$statusDescription status for Loading state is not relevant"
            } else {
                val stateDescription = if (readOnly) "Read only" else "Disabled"
                "Error status for $stateDescription state is not relevant"
            }
        }
    ) {
        basicTextField()
    }
}

@Composable
internal fun OudsTextInputDecorator(
    innerTextField: @Composable () -> Unit,
    value: String,
    state: OudsTextInputState,
    label: String?,
    placeholder: String?,
    leadingIcon: OudsTextInputLeadingIcon?,
    trailingIconButton: OudsTextInputTrailingIconButton?,
    prefix: String?,
    suffix: String?,
    loader: OudsTextInputLoader?,
    outlined: Boolean,
    error: OudsError?,
    helperText: String?,
    annotatedHelperText: OudsAnnotatedHelperText?,
    helperLink: OudsTextInputHelperLink?,
    constrainedMaxWidth: Boolean
) {
    val visibleContent = getVisibleTextInputContent(
        value,
        label,
        placeholder,
        leadingIcon,
        trailingIconButton,
        prefix,
        suffix,
        error,
        helperText,
        annotatedHelperText,
        helperLink,
        state
    )
    val hasError = error != null
    with(OudsTheme.components.textInput) {
        val borderWidth = textInputBorderWidth(state)
        val borderColor = textInputBorderColor(state = state, outlined = outlined, error = hasError)
        val backgroundColor = textInputBackgroundColor(state = state, outlined = outlined, error = hasError)

        Column(
            modifier = Modifier.sizeIn(
                minWidth = size.minWidth,
                maxWidth = if (constrainedMaxWidth) size.maxWidth else Dp.Unspecified,
                minHeight = size.minHeight
            )
        ) {
            Row(
                modifier = Modifier
                    .textInputBorder(
                        borderWidth = borderWidth,
                        borderColor = borderColor,
                        shape = textInputShape,
                        cornerRadius = textInputBorderRadius,
                        state = state,
                        outlined = outlined,
                        error = error
                    )
                    .background(color = backgroundColor, shape = textInputShape)
                    .sizeIn(minHeight = size.minHeight)
                    .padding(vertical = space.paddingBlock.default)
                    .padding(
                        start = space.paddingInline.default,
                        end = if (trailingIconButton != null || hasError || state == OudsTextInputState.Loading) space.paddingInline.leadingTrailingAction else space.paddingInline.default
                    ),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(space.columnGap.default)
            ) {
                // Leading icon
                if (visibleContent.contains(OudsTextInputContent.LeadingIcon)) {
                    leadingIcon?.Content(
                        extraParameters = OudsTextInputLeadingIcon.ExtraParameters(tint = decorativeContentColor(state = state)),
                        modifier = Modifier.iconSize(size.leadingIcon, leadingIcon.tinted)
                    )
                }

                // Central content
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(space.rowGap.labelInput, Alignment.CenterVertically),
                ) {
                    // Small label on top
                    if (visibleContent.contains(OudsTextInputContent.SmallLabel)) {
                        Text(
                            modifier = Modifier
                                .fillMaxWidth()
                                .semantics { hideFromAccessibility() },
                            text = label.orEmpty(),
                            style = OudsTheme.typography.label.small.default,
                            color = labelColor(state = state, error = hasError),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }

                    // Prefix + Placeholder Label Value + Suffix
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(space.columnGap.inlineText)
                    ) {
                        if (visibleContent.contains(OudsTextInputContent.Prefix)) {
                            PrefixSuffixText(
                                modifier = Modifier.semantics { hideFromAccessibility() },
                                text = prefix.orEmpty(),
                                state = state
                            )
                        }
                        Box(modifier = Modifier.weight(1f)) {
                            if (visibleContent.contains(OudsTextInputContent.Placeholder)) {
                                Text(
                                    modifier = Modifier.semantics { hideFromAccessibility() },
                                    text = placeholder.orEmpty(),
                                    style = OudsTheme.typography.label.large.default,
                                    color = decorativeContentColor(state = state),
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                            if (visibleContent.contains(OudsTextInputContent.Label)) {
                                Text(
                                    modifier = Modifier.semantics { hideFromAccessibility() },
                                    text = label.orEmpty(),
                                    style = OudsTheme.typography.label.large.default,
                                    color = labelColor(state = state, error = hasError),
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                            innerTextField()
                        }
                        if (visibleContent.contains(OudsTextInputContent.Suffix)) {
                            PrefixSuffixText(
                                modifier = Modifier.semantics { hideFromAccessibility() },
                                text = suffix.orEmpty(),
                                state = state
                            )
                        }
                    }
                }

                // Trailing elements
                if (visibleContent.contains(OudsTextInputContent.ErrorIcon)
                    || visibleContent.contains(OudsTextInputContent.Loader)
                    || visibleContent.contains(OudsTextInputContent.TrailingIconButton)
                ) {
                    val buttonTokens = OudsTheme.components.button
                    val fontScale = LocalConfiguration.current.fontScale

                    val trailingContainerModifier = when {
                        state == OudsTextInputState.Loading -> Modifier
                            .widthIn(min = buttonTokens.size.minWidthDefault)
                            .heightIn(min = buttonTokens.size.minHeightDefault, max = buttonTokens.size.maxSizeIconOnlyDefault * fontScale)
                            .padding(all = buttonTokens.space.inset.iconOnlyDefault)
                        hasError && trailingIconButton == null -> Modifier
                            .widthIn(min = buttonTokens.size.minWidthDefault)
                            .heightIn(min = buttonTokens.size.minHeightDefault)
                            .padding(all = buttonTokens.space.inset.iconOnlyDefault)
                        else -> Modifier
                    }

                    Row(
                        modifier = trailingContainerModifier,
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(space.columnGap.trailingErrorAction, Alignment.CenterHorizontally)
                    ) {
                        // Error icon
                        if (visibleContent.contains(OudsTextInputContent.ErrorIcon)) {
                            OudsTextInputErrorIcon(errorMessage = error?.message, state = state)
                        }

                        // Loader
                        if (visibleContent.contains(OudsTextInputContent.Loader)) {
                            Box(modifier = Modifier.padding(buttonTokens.space.inset.progressIndicatorOnlyDefault)) {
                                OudsTextInputCircularProgressIndicator(loader)
                            }
                        }

                        // Trailing icon button
                        if (visibleContent.contains(OudsTextInputContent.TrailingIconButton)) {
                            trailingIconButton?.Content(
                                extraParameters = OudsTextInputTrailingIconButton.ExtraParameters(
                                    enabled = state.areInteractionsEnabled
                                )
                            )
                        }
                    }
                }
            }

            OudsTextInputBottomContent(
                state = state,
                error = error,
                helperText = helperText,
                annotatedHelperText = annotatedHelperText,
                helperLink = helperLink,
                horizontalPadding = OudsTheme.components.textInput.space.paddingInline.default,
                visibleContent = visibleContent
            )
        }
    }
}

@Composable
internal fun OudsTextInputCircularProgressIndicator(loader: OudsTextInputLoader?) {
    val fontScale = LocalConfiguration.current.fontScale
    val progressIndicatorModifier = Modifier
        .size(OudsTheme.components.button.size.progressIndicatorDefault * fontScale)
        .semantics { hideFromAccessibility() }
    val status = OudsProgressIndicatorStatus.Neutral
    val track = false
    if (loader?.progress != null) {
        OudsCircularProgressIndicator(
            modifier = progressIndicatorModifier,
            progress = { loader.progress },
            status = status,
            track = track
        )
    } else {
        OudsCircularProgressIndicator(
            modifier = progressIndicatorModifier,
            status = status,
            track = track
        )
    }
}

@Composable
internal fun OudsTextInputErrorIcon(errorMessage: String?, state: OudsTextInputState) {
    val buttonTokens = OudsTheme.components.button
    val fontScale = LocalConfiguration.current.fontScale
    Icon(
        modifier = Modifier.size(buttonTokens.size.iconOnlyDefault * fontScale),
        painter = painterResource(id = OudsTheme.drawableResources.component.alert.importantFill),
        contentDescription = if (errorMessage.orEmpty().isBlank()) stringResource(R.string.core_common_error_a11y) else null,
        tint = textInputErrorIconColor(state = state)
    )
}

// Prefer using the horizontalPadding parameter instead of the modifier to apply horizontal padding
// Otherwise a click on the padding area will trigger a focus on the basic text field
@Composable
internal fun OudsTextInputBottomContent(
    state: OudsTextInputState,
    error: OudsError?,
    helperText: String?,
    annotatedHelperText: OudsAnnotatedHelperText?,
    helperLink: OudsTextInputHelperLink?,
    modifier: Modifier = Modifier,
    horizontalPadding: Dp = 0.dp,
    visibleContent: List<OudsTextInputContent>,
    helperLinkDensity: OudsLinkDensity = OudsLinkDensity.Default
) {
    // The clickable modifier should be applied to the root composable in order to intercept interactions on the basic text field
    // However adding the clickable modifier to the root composable breaks the vocalization of the OudsTextInputHelperTextErrorMessage composable
    // This is fixed by applying the clickable modifier to the OudsTextInputHelperTextErrorMessage composable after semantics are set
    // This is why we use horizontalPadding to configure the padding directly on the helper text / error and the helper link
    Column(modifier = modifier) {
        // Helper text / Error description
        if (visibleContent.contains(OudsTextInputContent.ErrorMessage) || visibleContent.contains(OudsTextInputContent.HelperText)) {
            OudsTextInputHelperTextErrorMessage(
                modifier = Modifier.padding(horizontal = horizontalPadding),
                enabled = state != OudsTextInputState.Disabled,
                error = error,
                helperText = helperText,
                annotatedHelperText = annotatedHelperText
            )
        }

        // Helper link
        if (visibleContent.contains(OudsTextInputContent.HelperLink)) {
            DisabledClickableDecorations {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {}
                        .padding(horizontal = horizontalPadding)
                ) {
                    EnabledClickableDecorations {
                        helperLink?.Content(extraParameters = OudsTextInputHelperLink.ExtraParameters(state = state, density = helperLinkDensity))
                    }
                }
            }
        }
    }
}

@Composable
private fun OudsTextInputHelperTextErrorMessage(
    enabled: Boolean,
    error: OudsError?,
    helperText: String?,
    annotatedHelperText: OudsAnnotatedHelperText?,
    modifier: Modifier = Modifier
) {
    with(OudsTheme.components.textInput) {
        DisabledClickableDecorations {
            val hasError = error != null
            val textModifier = Modifier
                .clearAndSetSemantics {
                    if (hasError) {
                        error(error.message)
                    } else {
                        contentDescription = annotatedHelperText?.text.orElse { helperText }.orEmpty()
                    }
                }
                .clickable {} // Keep clickable after semantics configuration otherwise semantics are not taken into account
                .fillMaxWidth()
                .then(modifier)
                .padding(top = space.paddingBlock.helperText)
            val textStyle = OudsTheme.typography.label.medium.default
            val textColor = if (hasError) OudsTheme.colorScheme.content.status.negative else decorativeContentColor(enabled = enabled)
            val annotatedText = if (hasError) error.annotatedMessage else annotatedHelperText
            val text = if (hasError) error.message else helperText
            if (annotatedText != null) {
                Text(
                    modifier = textModifier,
                    text = annotatedText.annotatedString(linkAndStrongTextStyle = OudsTheme.typography.label.medium.strong),
                    style = textStyle,
                    color = textColor
                )
            } else if (text != null) {
                Text(modifier = textModifier, text = text, style = textStyle, color = textColor)
            }
        }
    }
}

@Composable
internal fun getTextInputState(
    enabled: Boolean,
    readOnly: Boolean,
    loader: OudsTextInputLoader?,
    skeleton: OudsSkeleton?,
    interactionState: InteractionState
): OudsTextInputState {
    return getPreviewEnumEntry<OudsTextInputState>().orElse {
        when {
            skeleton != null -> OudsTextInputState.Skeleton
            !enabled -> OudsTextInputState.Disabled
            readOnly -> OudsTextInputState.ReadOnly
            loader != null -> OudsTextInputState.Loading
            interactionState == InteractionState.Hovered -> OudsTextInputState.Hovered
            interactionState in listOf(InteractionState.Focused, InteractionState.Pressed) -> OudsTextInputState.Focused
            else -> OudsTextInputState.Enabled
        }
    }
}

@Composable
internal fun textInputBorderWidth(state: OudsTextInputState): Dp? = with(OudsTheme.components.textInput) {
    val borderWidth = if (state == OudsTextInputState.Focused) border.width.focus else border.width.default
    return@with borderWidth.takeUnlessHairline
}

@Composable
private fun PrefixSuffixText(text: String, state: OudsTextInputState, modifier: Modifier = Modifier) {
    Text(modifier = modifier, text = text, style = OudsTheme.typography.label.large.default, color = decorativeContentColor(state = state))
}

@Composable
internal fun textInputBackgroundColor(state: OudsTextInputState, outlined: Boolean, error: Boolean): Color {
    return when {
        error && outlined -> Color.Transparent
        error && !outlined -> OudsTheme.colorScheme.surface.status.negative.muted
        outlined -> if (state == OudsTextInputState.ReadOnly) OudsTheme.colorScheme.action.support.disabled else Color.Transparent
        else -> when (state) {
            OudsTextInputState.Enabled -> OudsTheme.colorScheme.action.support.enabled
            OudsTextInputState.Hovered -> OudsTheme.colorScheme.action.support.hover
            OudsTextInputState.Focused -> OudsTheme.colorScheme.action.support.pressed
            OudsTextInputState.Disabled -> OudsTheme.colorScheme.action.support.disabled
            OudsTextInputState.Loading -> OudsTheme.colorScheme.action.support.loading
            OudsTextInputState.ReadOnly,
            OudsTextInputState.Skeleton -> Color.Transparent
        }
    }
}

@Composable
private fun contentColor(state: OudsTextInputState) =
    if (state == OudsTextInputState.Disabled) OudsTheme.colorScheme.action.disabled else OudsTheme.colorScheme.content.default

@Composable
internal fun textInputCursorBrush(state: OudsTextInputState, error: Boolean) =
    SolidColor(if (error) errorContentColor(state = state) else contentColor(state))

@Composable
private fun errorContentColor(state: OudsTextInputState) = when (state) {
    OudsTextInputState.Enabled -> OudsTheme.colorScheme.action.negative.enabled
    OudsTextInputState.Hovered -> OudsTheme.colorScheme.action.negative.hover
    OudsTextInputState.Focused -> OudsTheme.colorScheme.action.negative.pressed
    OudsTextInputState.Disabled, OudsTextInputState.ReadOnly, OudsTextInputState.Loading -> Color.Unspecified // Not relevant, exception thrown at the beginning of OudsTextInput
    OudsTextInputState.Skeleton -> Color.Transparent
}

@Composable
internal fun textInputErrorIconColor(state: OudsTextInputState) = when (state) {
    OudsTextInputState.Enabled -> OudsTheme.colorScheme.action.negative.enabled
    OudsTextInputState.Hovered -> OudsTheme.colorScheme.action.negative.hover
    OudsTextInputState.Focused -> OudsTheme.colorScheme.action.negative.focus
    OudsTextInputState.Disabled, OudsTextInputState.ReadOnly, OudsTextInputState.Loading -> Color.Unspecified // Not relevant, exception thrown at the beginning of OudsTextInput
    OudsTextInputState.Skeleton -> Color.Transparent
}

@Composable
internal fun Modifier.textInputBorder(
    borderWidth: Dp?,
    borderColor: Color?,
    shape: Shape,
    cornerRadius: Dp,
    state: OudsTextInputState,
    outlined: Boolean,
    error: OudsError?
): Modifier {
    return if (borderWidth != null && borderColor != null) {
        if ((outlined && state != OudsTextInputState.ReadOnly) || (!outlined && state == OudsTextInputState.ReadOnly)) {
            border(width = borderWidth, color = borderColor, shape = shape)
        } else {
            textInputBottomBorder(state = state, outlined = outlined, cornerRadius = cornerRadius, error = error != null)
        }
    } else {
        this
    }
}

/**
 * Draws a bottom border on a text input by respecting [cornerRadius] provided.
 * Color and thickness of the border are provided by [state].
 */
@Composable
internal fun Modifier.textInputBottomBorder(state: OudsTextInputState, outlined: Boolean, cornerRadius: Dp, error: Boolean): Modifier {
    val width = textInputBorderWidth(state)
    val color = textInputBorderColor(state = state, outlined = outlined, error = error)
    return if (width != null && color != null) {
        bottomBorder(width = width, color = color, cornerRadius = cornerRadius)
    } else {
        this
    }
}

@Composable
internal fun textInputBorderColor(state: OudsTextInputState, outlined: Boolean, error: Boolean): Color? {
    return if (error) {
        errorContentColor(state = state)
    } else {
        with(OudsTheme.components.textInput) {
            when (state) {
                OudsTextInputState.Enabled -> color.border.enabled
                OudsTextInputState.Hovered -> color.border.hover
                OudsTextInputState.Focused -> color.border.focus
                OudsTextInputState.Disabled -> OudsTheme.colorScheme.action.disabled
                OudsTextInputState.Loading -> color.border.loading
                OudsTextInputState.ReadOnly -> if (outlined) null else OudsTheme.colorScheme.border.muted
                OudsTextInputState.Skeleton -> null
            }
        }
    }
}

@Composable
internal fun labelColor(state: OudsTextInputState, error: Boolean): Color {
    return when {
        error -> errorContentColor(state = state)
        state == OudsTextInputState.Disabled -> OudsTheme.colorScheme.action.disabled
        else -> OudsTheme.colorScheme.content.muted
    }
}

@Composable
private fun decorativeContentColor(enabled: Boolean) = if (enabled) OudsTheme.colorScheme.content.muted else OudsTheme.colorScheme.action.disabled

@Composable
internal fun decorativeContentColor(state: OudsTextInputState) = decorativeContentColor(state != OudsTextInputState.Disabled)

@Composable
internal fun textInputTextStyle(state: OudsTextInputState) = OudsTheme.typography.label.large.moderate.copy(color = contentColor(state))

internal val textInputBorderRadius: Dp
    @Composable
    get() = with(OudsTheme.components.textInput) {
        if (LocalThemeSettings.current.roundedCornerTextInputs == true) border.radius.rounded else border.radius.default
    }

internal val textInputShape: Shape
    @Composable
    get() = RoundedCornerShape(textInputBorderRadius)

internal enum class OudsTextInputState : OudsComponentState {
    Enabled, Hovered, Disabled, Focused, ReadOnly, Loading, Skeleton
}

/**
 * A helper link displayed below or in place of the helper text.
 *
 * @param text The text to display in the link.
 * @param onClick Callback invoked when the link is clicked.
 */
class OudsTextInputHelperLink(
    val text: String,
    val onClick: () -> Unit
) : OudsComponentContent<OudsTextInputHelperLink.ExtraParameters>(ExtraParameters::class.java) {

    class ExtraParameters internal constructor(
        internal val state: OudsTextInputState,
        internal val density: OudsLinkDensity = OudsLinkDensity.Default
    ) : OudsComponentContent.ExtraParameters()

    @Composable
    override fun Content(modifier: Modifier) {
        if (text.isNotBlank()) {
            OudsLink(
                modifier = Modifier.componentContentTestTag(),
                label = text,
                onClick = onClick,
                size = OudsLinkSize.Small,
                density = extraParameters.density,
                enabled = extraParameters.state != OudsTextInputState.Disabled
            )
        }
    }
}

/**
 * A circular loading indicator displayed in the text input.
 *
 * @param progress The loading progress, where 0.0 represents no progress and 1.0 represents full progress.
 *   Values outside of this range are coerced into the range.
 *   Set this value to `null` to display a circular indeterminate progress indicator.
 */
class OudsTextInputLoader(val progress: Float?)

/**
 * A leading icon in an [OudsTextInput].
 * This icon is non-clickable.
 */
class OudsTextInputLeadingIcon private constructor(
    graphicsObject: Any,
    val contentDescription: String,
    override val tinted: Boolean
) : OudsComponentIcon<OudsTextInputLeadingIcon.ExtraParameters, OudsTextInputLeadingIcon>(ExtraParameters::class.java, graphicsObject, contentDescription) {

    class ExtraParameters internal constructor(
        internal val tint: Color
    ) : OudsComponentContent.ExtraParameters()

    /**
     * Creates an instance of [OudsTextInputLeadingIcon].
     *
     * @param painter Painter of the icon.
     * @param contentDescription The content description associated with this [OudsTextInputLeadingIcon].
     * @param tinted Controls whether the icon should be tinted with the theme color. Defaults to `true`.
     *   When set to `false`, the icon is displayed with its original colors (e.g., for multi-color icons).
     *   Note that untinted icons must ensure sufficient contrast with the background for accessibility reasons.
     */
    @OptIn(ExperimentalVersionOverloading::class)
    constructor(painter: Painter, contentDescription: String, @IntroducedAt("1.6.0") tinted: Boolean = true) : this(painter as Any, contentDescription, tinted)

    /**
     * Creates an instance of [OudsTextInputLeadingIcon].
     *
     * @param imageVector Image vector of the icon.
     * @param contentDescription The content description associated with this [OudsTextInputLeadingIcon].
     * @param tinted Controls whether the icon should be tinted with the theme color. Defaults to `true`.
     *   When set to `false`, the icon is displayed with its original colors (e.g., for multi-color icons).
     *   Note that untinted icons must ensure sufficient contrast with the background for accessibility reasons.
     */
    @OptIn(ExperimentalVersionOverloading::class)
    constructor(
        imageVector: ImageVector,
        contentDescription: String,
        @IntroducedAt("1.6.0") tinted: Boolean = true
    ) : this(imageVector as Any, contentDescription, tinted)

    /**
     * Creates an instance of [OudsTextInputLeadingIcon].
     *
     * @param bitmap Image bitmap of the icon.
     * @param contentDescription The content description associated with this [OudsTextInputLeadingIcon].
     * @param tinted Controls whether the icon should be tinted with the theme color. Defaults to `true`.
     *   When set to `false`, the icon is displayed with its original colors (e.g., for multi-color icons).
     *   Note that untinted icons must ensure sufficient contrast with the background for accessibility reasons.
     */
    @OptIn(ExperimentalVersionOverloading::class)
    constructor(
        bitmap: ImageBitmap,
        contentDescription: String,
        @IntroducedAt("1.6.0") tinted: Boolean = true
    ) : this(bitmap as Any, contentDescription, tinted)

    override val tint: Color?
        @Composable
        get() = extraParameters.tint
}

/**
 * A trailing icon button in an [OudsTextInput].
 * Displays an icon-only [OudsButton].
 */
class OudsTextInputTrailingIconButton private constructor(
    graphicsObject: Any,
    val contentDescription: String,
    val onClick: () -> Unit
) : OudsComponentIcon<OudsTextInputTrailingIconButton.ExtraParameters, OudsTextInputTrailingIconButton>(
    ExtraParameters::class.java,
    graphicsObject,
    contentDescription,
    onClick
) {

    class ExtraParameters internal constructor(
        internal val enabled: Boolean
    ) : OudsComponentContent.ExtraParameters()

    /**
     * Creates an instance of [OudsTextInputTrailingIconButton].
     *
     * @param painter Painter of the icon.
     * @param contentDescription The content description associated to this [OudsTextInputTrailingIconButton].
     * @param onClick Callback invoked when the button is clicked.
     */
    constructor(
        painter: Painter,
        contentDescription: String,
        onClick: () -> Unit
    ) : this(painter as Any, contentDescription, onClick)

    /**
     * Creates an instance of [OudsTextInputTrailingIconButton].
     *
     * @param imageVector Image vector of the icon.
     * @param contentDescription The content description associated to this [OudsTextInputTrailingIconButton].
     * @param onClick Callback invoked when the button is clicked.
     */
    constructor(
        imageVector: ImageVector,
        contentDescription: String,
        onClick: () -> Unit
    ) : this(imageVector as Any, contentDescription, onClick)

    /**
     * Creates an instance of [OudsTextInputTrailingIconButton].
     *
     * @param bitmap Image bitmap of the icon.
     * @param contentDescription The content description associated to this [OudsTextInputTrailingIconButton].
     * @param onClick Callback invoked when the button is clicked.
     */
    constructor(
        bitmap: ImageBitmap,
        contentDescription: String,
        onClick: () -> Unit
    ) : this(bitmap as Any, contentDescription, onClick)

    override val enabled: Boolean?
        @Composable
        get() = extraParameters.enabled
}

@Preview(name = "Light", heightDp = OudsPreviewableComponent.TextInput.Default.PreviewHeightDp, device = OudsPreviewDevice)
@Preview(
    name = "Dark",
    uiMode = UI_MODE_NIGHT_YES or UI_MODE_TYPE_NORMAL,
    heightDp = OudsPreviewableComponent.TextInput.Default.PreviewHeightDp,
    device = OudsPreviewDevice
)
@Composable
@Suppress("PreviewShouldNotBeCalledRecursively")
private fun PreviewOudsTextInput(@PreviewParameter(OudsTextInputPreviewParameterProvider::class) parameter: OudsTextInputPreviewParameter) {
    PreviewOudsTextInput(theme = getPreviewTheme(), darkThemeEnabled = isSystemInDarkTheme(), parameter = parameter)
}

@Composable
internal fun PreviewOudsTextInput(
    theme: OudsThemeContract,
    darkThemeEnabled: Boolean,
    parameter: OudsTextInputPreviewParameter
) = OudsPreview(theme = theme, darkThemeEnabled = darkThemeEnabled) {
    with(parameter) {
        PreviewEnumEntries<OudsTextInputState>(maxEnumEntriesInEachRow = 1) { _ ->
            OudsTextInput(
                textFieldState = rememberTextFieldState(value),
                label = label,
                placeholder = placeholder,
                outlined = outlined,
                leadingIcon = leadingIcon,
                trailingIconButton = trailingIconButton,
                prefix = prefix,
                suffix = suffix,
                error = error,
                helperText = helperText,
                helperLink = helperLink
            )
        }
    }
}

@Preview(heightDp = OudsPreviewableComponent.TextInput.WithRoundedCorners.PreviewHeightDp, device = OudsPreviewDevice)
@Composable
@Suppress("PreviewShouldNotBeCalledRecursively")
private fun PreviewOudsTextInputWithRoundedCorners() = PreviewOudsTextInputWithRoundedCorners(theme = getPreviewTheme())

@Composable
internal fun PreviewOudsTextInputWithRoundedCorners(theme: OudsThemeContract) =
    OudsPreview(theme = theme.mapSettings { it.copy(roundedCornerTextInputs = true) }) {
        PreviewEnumEntries<OudsTextInputState>(maxEnumEntriesInEachRow = 1) { _ ->
            OudsTextInput(
                textFieldState = rememberTextFieldState(""),
                label = "Label",
                placeholder = "Placeholder",
                leadingIcon = OudsTextInputLeadingIcon(Icons.Filled.FavoriteBorder, contentDescription = "Icon"),
            )
        }
    }

@OudsPreview
@Composable
@Suppress("PreviewShouldNotBeCalledRecursively")
private fun PreviewOudsTextInputWithLongLabels() = PreviewOudsTextInputWithLongLabels(theme = getPreviewTheme())

@Composable
internal fun PreviewOudsTextInputWithLongLabels(
    theme: OudsThemeContract
) = OudsPreview(modifier = Modifier.padding(all = PreviewPaddingDefault), theme = theme) {
    val labels = listOf("Two lines\nlabel", "Three\nlines\nlabel")
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        labels.forEach { label ->
            OudsTextInput(
                textFieldState = rememberTextFieldState(),
                label = label,
            )
            OudsTextInput(
                textFieldState = rememberTextFieldState("text"),
                label = label,
            )
        }
    }
}

@Preview(widthDp = OudsPreviewableComponent.TextInput.ConstrainedMaxWidth.PreviewWidthDp, device = OudsPreviewDevice)
@Composable
@Suppress("PreviewShouldNotBeCalledRecursively")
internal fun PreviewOudsTextInputConstrainedMaxWidth(@PreviewParameter(OudsTextInputConstrainedMaxWidthPreviewParameterProvider::class) constrainedMaxWidth: Boolean) {
    PreviewOudsTextInputConstrainedMaxWidth(theme = getPreviewTheme(), constrainedMaxWidth = constrainedMaxWidth)
}

@Composable
internal fun PreviewOudsTextInputConstrainedMaxWidth(
    theme: OudsThemeContract,
    constrainedMaxWidth: Boolean
) = OudsPreview(modifier = Modifier.padding(all = PreviewPaddingDefault), theme = theme) {
    OudsTextInput(
        textFieldState = rememberTextFieldState(),
        label = "Label",
        placeholder = "Placeholder",
        helperText = "Helper text",
        helperLink = OudsTextInputHelperLink("Helper link") {},
        constrainedMaxWidth = constrainedMaxWidth
    )
}

@OudsPreviewLightDark
@Composable
@Suppress("PreviewShouldNotBeCalledRecursively")
private fun PreviewOudsTextInputWithRichText(@PreviewParameter(OudsTextInputWithRichTextPreviewParameterProvider::class) error: Boolean) {
    PreviewOudsTextInputWithRichText(theme = getPreviewTheme(), darkThemeEnabled = isSystemInDarkTheme(), error = error)
}

@Composable
internal fun PreviewOudsTextInputWithRichText(
    theme: OudsThemeContract,
    darkThemeEnabled: Boolean,
    error: Boolean
) = OudsPreview(theme = theme, darkThemeEnabled = darkThemeEnabled) {
    OudsTextInput(
        textFieldState = rememberTextFieldState(),
        label = "Label",
        error = if (error) OudsError(buildPreviewAnnotatedErrorMessage()) else null,
        helperText = buildPreviewAnnotatedHelperText(),
    )
}

@Preview(heightDp = OudsPreviewableComponent.TextInput.WithUntintedLeadingIcon.PreviewHeightDp, device = OudsPreviewDevice)
@Composable
@Suppress("PreviewShouldNotBeCalledRecursively")
internal fun PreviewOudsTextInputWithUntintedLeadingIcon() {
    PreviewOudsTextInputWithUntintedLeadingIcon(theme = getPreviewTheme())
}

@Composable
internal fun PreviewOudsTextInputWithUntintedLeadingIcon(theme: OudsThemeContract) = OudsPreview(theme = theme) {
    PreviewEnumEntries<OudsTextInputState>(maxEnumEntriesInEachRow = 1) {
        OudsTextInput(
            textFieldState = rememberTextFieldState("Text"),
            label = "Label",
            leadingIcon = OudsTextInputLeadingIcon(painter = rememberRainbowHeartPainter(), contentDescription = "", tinted = false)
        )
    }
}

internal data class OudsTextInputPreviewParameter(
    val value: String,
    val label: String? = null,
    val placeholder: String? = null,
    val leadingIcon: OudsTextInputLeadingIcon? = null,
    val trailingIconButton: OudsTextInputTrailingIconButton? = null,
    val prefix: String? = null,
    val suffix: String? = null,
    val enabled: Boolean = true,
    val readOnly: Boolean = false,
    val outlined: Boolean = false,
    val error: OudsError? = null,
    val helperText: String? = null,
    val helperLink: OudsTextInputHelperLink? = null
)

internal class OudsTextInputPreviewParameterProvider : BasicPreviewParameterProvider<OudsTextInputPreviewParameter>(*previewParameterValues.toTypedArray())

internal class OudsTextInputConstrainedMaxWidthPreviewParameterProvider : BasicPreviewParameterProvider<Boolean>(false, true)

internal class OudsTextInputWithRichTextPreviewParameterProvider : BasicPreviewParameterProvider<Boolean>(false, true)

private val previewParameterValues: List<OudsTextInputPreviewParameter>
    get() {
        val label = "Label"
        val placeholder = "Placeholder"
        val prefix = "£"
        val suffix = "€"
        val error = OudsError("Error message.")
        val helperText = "Helper text."
        val leadingIcon = OudsTextInputLeadingIcon(Icons.Filled.FavoriteBorder, contentDescription = "Icon")
        val trailingIconButton = OudsTextInputTrailingIconButton(Icons.Filled.FavoriteBorder, contentDescription = "Icon", onClick = {})
        return listOf(
            OudsTextInputPreviewParameter("", label = label),
            OudsTextInputPreviewParameter(
                "",
                label = label,
                placeholder = placeholder,
                leadingIcon = leadingIcon,
                trailingIconButton = trailingIconButton,
                prefix = prefix,
                suffix = suffix,
                error = error
            ),
            OudsTextInputPreviewParameter(
                "Text",
                label = label,
                placeholder = placeholder,
                leadingIcon = leadingIcon,
                trailingIconButton = trailingIconButton,
                prefix = prefix,
                suffix = suffix,
                helperText = helperText,
                helperLink = OudsTextInputHelperLink("Helper link") {}
            ),
            OudsTextInputPreviewParameter("Error text", label = label, error = error, helperText = helperText),
            OudsTextInputPreviewParameter("", label = label, outlined = true)
        )
    }

/**
 * @see OudsTextInput
 */
@Composable
@Deprecated(
    "Please use OudsTextInput composable instead, which is the equivalent of Material TextField in OUDS Android.",
    ReplaceWith(
        "OudsTextInput(textFieldState = textFieldState, modifier = modifier, label = label, placeholder = placeholder, " +
                "leadingIcon = leadingIcon, trailingIconButton = trailingIconButton, prefix = prefix, suffix = suffix, enabled = enabled, readOnly = readOnly, " +
                "loader = loader, outlined = outlined, error = error, helperText = helperText, helperLink = helperLink, constrainedMaxWidth = constrainedMaxWidth, " +
                "keyboardOptions = keyboardOptions, keyboardActions = keyboardActions, onTextLayout = onTextLayout, inputTransformation = inputTransformation, " +
                "outputTransformation = outputTransformation, interactionSource = interactionSource)"
    )
)
fun OudsTextField(
    textFieldState: TextFieldState,
    modifier: Modifier = Modifier,
    label: String? = null,
    placeholder: String? = null,
    leadingIcon: OudsTextInputLeadingIcon? = null,
    trailingIconButton: OudsTextInputTrailingIconButton? = null,
    prefix: String? = null,
    suffix: String? = null,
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
    interactionSource: MutableInteractionSource? = null
) {
    OudsTextInput(
        textFieldState = textFieldState,
        modifier = modifier,
        label = label,
        placeholder = placeholder,
        leadingIcon = leadingIcon,
        trailingIconButton = trailingIconButton,
        prefix = prefix,
        suffix = suffix,
        enabled = enabled,
        readOnly = readOnly,
        loader = loader,
        outlined = outlined,
        error = error,
        helperText = helperText,
        helperLink = helperLink,
        constrainedMaxWidth = constrainedMaxWidth,
        keyboardOptions = keyboardOptions,
        onKeyboardAction = onKeyboardAction,
        onTextLayout = onTextLayout,
        inputTransformation = inputTransformation,
        outputTransformation = outputTransformation,
        interactionSource = interactionSource
    )
}

/**
 * @see OudsTextInput
 */
@Composable
@Deprecated(
    "Please use OudsTextInput composable instead, which is the equivalent of Material TextField in OUDS Android.",
    ReplaceWith(
        "OudsTextInput(value = value, onValueChange = onValueChange, modifier = modifier, label = label, placeholder = placeholder, " +
                "leadingIcon = leadingIcon, trailingIconButton = trailingIconButton, prefix = prefix, suffix = suffix, enabled = enabled, readOnly = readOnly, " +
                "loader = loader, outlined = outlined, error = error, helperText = helperText, helperLink = helperLink, constrainedMaxWidth = constrainedMaxWidth, " +
                "keyboardOptions = keyboardOptions, keyboardActions = keyboardActions, onTextLayout = onTextLayout, visualTransformation = visualTransformation, " +
                "interactionSource = interactionSource)"
    )
)
fun OudsTextField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    label: String? = null,
    placeholder: String? = null,
    leadingIcon: OudsTextInputLeadingIcon? = null,
    trailingIconButton: OudsTextInputTrailingIconButton? = null,
    prefix: String? = null,
    suffix: String? = null,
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
    interactionSource: MutableInteractionSource? = null
) {
    OudsTextInput(
        value = value,
        onValueChange = onValueChange,
        modifier = modifier,
        label = label,
        placeholder = placeholder,
        leadingIcon = leadingIcon,
        trailingIconButton = trailingIconButton,
        prefix = prefix,
        suffix = suffix,
        enabled = enabled,
        readOnly = readOnly,
        loader = loader,
        outlined = outlined,
        error = error,
        helperText = helperText,
        helperLink = helperLink,
        constrainedMaxWidth = constrainedMaxWidth,
        keyboardOptions = keyboardOptions,
        keyboardActions = keyboardActions,
        onTextLayout = onTextLayout,
        visualTransformation = visualTransformation,
        interactionSource = interactionSource
    )
}

/**
 * @see OudsTextInput
 */
@Composable
@Deprecated(
    "Please use OudsTextInput composable instead, which is the equivalent of Material TextField in OUDS Android.",
    ReplaceWith(
        "OudsTextInput(value = value, onValueChange = onValueChange, modifier = modifier, label = label, placeholder = placeholder, " +
                "leadingIcon = leadingIcon, trailingIconButton = trailingIconButton, prefix = prefix, suffix = suffix, enabled = enabled, readOnly = readOnly, " +
                "loader = loader, outlined = outlined, error = error, helperText = helperText, helperLink = helperLink, constrainedMaxWidth = constrainedMaxWidth, " +
                "keyboardOptions = keyboardOptions, keyboardActions = keyboardActions, onTextLayout = onTextLayout, visualTransformation = visualTransformation, " +
                "interactionSource = interactionSource)"
    )
)
fun OudsTextField(
    value: TextFieldValue,
    onValueChange: (TextFieldValue) -> Unit,
    modifier: Modifier = Modifier,
    label: String? = null,
    placeholder: String? = null,
    leadingIcon: OudsTextInputLeadingIcon? = null,
    trailingIconButton: OudsTextInputTrailingIconButton? = null,
    prefix: String? = null,
    suffix: String? = null,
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
    interactionSource: MutableInteractionSource? = null
) {
    OudsTextInput(
        value = value,
        onValueChange = onValueChange,
        modifier = modifier,
        label = label,
        placeholder = placeholder,
        leadingIcon = leadingIcon,
        trailingIconButton = trailingIconButton,
        prefix = prefix,
        suffix = suffix,
        enabled = enabled,
        readOnly = readOnly,
        loader = loader,
        outlined = outlined,
        error = error,
        helperText = helperText,
        helperLink = helperLink,
        constrainedMaxWidth = constrainedMaxWidth,
        keyboardOptions = keyboardOptions,
        keyboardActions = keyboardActions,
        onTextLayout = onTextLayout,
        visualTransformation = visualTransformation,
        interactionSource = interactionSource
    )
}
