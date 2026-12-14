# OUDS Android — Input Components

All components are in the `com.orange.ouds.core.component` package.  
Use `stringResource(R.string.*)` for user-visible strings in applications. Official samples below retain their original demonstration strings.

> **Naming Convention:** All OUDS components follow the `Ouds*` prefix naming pattern (e.g., `OudsButton`, `OudsTag`, `OudsTextInput`).

## Table of Contents

- [OudsAssistantChatInput](#assistantchatinput) — Message composer for AI assistants
- [OudsChatInput](#chatinput) — Message composer with a send action
- [OudsInputTag](#inputtag) — Input tag with removal action
- [OudsPasswordInput](#passwordinput) — Password field with visibility toggle
- [OudsPinCodeInput](#pincodeinput) — PIN code input (4, 6 or 8 digits)
- [OudsTextArea](#textarea) — Multi-line text field
- [OudsTextInput](#textinput) — Single-line text field

---

## ChatInput

Message composer with a text entry area, a send action, and optional bottom actions (3.1.0+).

**APIs:** state-based (`textFieldState`) or value-based (`String` / `TextFieldValue` + `onValueChange`); plain or annotated helper text.
**Styles:** filled (default) or `outlined = true`.
**Options:** `maxLines` (capped at `OudsChatInputMaxLines`, 10), up to three `bottomIconButtons`, `bottomContent`, `helperLink`, `error`, `loader`, and `skeleton`.
Custom content receives an `OudsChatInputScope` exposing `state`. Bottom icon buttons use `OudsChatInputBottomIconButton` with a required `contentDescription` and optional `tinted = false`.

Official samples: [`OudsChatInputSamples.kt`](../../../core/src/main/java/com/orange/ouds/core/component/samples/OudsChatInputSamples.kt).

```kotlin
OudsChatInput(
    textFieldState = rememberTextFieldState("Hello! How can I help you today?"),
    onSend = { /* Handle send action */ },
    label = "Message",
    placeholder = "Type your message here...",
    helperText = "Press send to submit your message",
    helperLink = OudsTextInputHelperLink(text = "Guidelines", onClick = { /* Open guidelines */ })
)
```

```kotlin
OudsChatInput(
    textFieldState = rememberTextFieldState(),
    onSend = { /* Handle send action */ },
    label = "Message",
    placeholder = "Type your message...",
    outlined = true,
    error = OudsError(message = "Message cannot be empty")
)
```

Rounded corners are controlled by the theme's `roundedCornerChatInputs` setting; see [theme configuration](../SKILL.md#orangetheme--optional-rounded-corner-settings).

---

## AssistantChatInput

Message composer for AI assistants, sharing the [ChatInput](#chatinput) APIs and options (3.1.0+).

Adds `aboveTextFieldContent` (an `OudsChatInputScope` slot) and `aiLegalNotice`. Keep the notice short: it is displayed on one line with ellipsis.
The notice is included in the text field's accessibility description. The assistant variant uses an AI-colored border.

Official samples: [`OudsAssistantChatInputSamples.kt`](../../../core/src/main/java/com/orange/ouds/core/component/samples/OudsAssistantChatInputSamples.kt).

```kotlin
OudsAssistantChatInput(
    textFieldState = rememberTextFieldState("Hello! How can I help you today?"),
    onSend = { /* Handle send action */ },
    label = "Message",
    placeholder = "Type your message here...",
    aiLegalNotice = "AI-generated answers",
    helperText = "Press send to submit your message",
    helperLink = OudsTextInputHelperLink(text = "Guidelines", onClick = { /* Open guidelines */ })
)
```

```kotlin
OudsAssistantChatInput(
    textFieldState = rememberTextFieldState(),
    onSend = { /* Handle send action */ },
    label = "Message",
    placeholder = "Type your message...",
    aiLegalNotice = "AI-generated answers",
    outlined = true,
    error = OudsError(message = "Message cannot be empty")
)
```

---

## InputTag

Represents an entered value with a removal action. Manage the collection of values and removal behavior in the calling application.

```kotlin
OudsInputTag(
    label = "Input tag",
    onClick = { /* Do something! */ }
)
```

---

## TextInput

Two API variants for OudsTextInput: **state-based** (`textFieldState`) and **value-based** (`value` + `onValueChange`).  
Prefer the state-based API for new code.

Sample: [`OudsTextInputStateBasedSample`](../../../core/src/main/java/com/orange/ouds/core/component/samples/OudsTextInputSamples.kt).

```kotlin
OudsTextInput(
    textFieldState = rememberTextFieldState("Text"),
    label = "Label",
    placeholder = "Placeholder",
    leadingIcon = OudsTextInputLeadingIcon(
        imageVector = Icons.Filled.FavoriteBorder,
        contentDescription = ""
    ),
    prefix = "Prefix",
    suffix = "Suffix",
    helperText = "Helper text",
    helperLink = OudsTextInputHelperLink(text = "Helper link", onClick = { })
)
```

Sample: [`OudsTextInputStateBasedErrorSample`](../../../core/src/main/java/com/orange/ouds/core/component/samples/OudsTextInputSamples.kt).

```kotlin
OudsTextInput(
    textFieldState = rememberTextFieldState(),
    label = "Label",
    placeholder = "Placeholder",
    trailingIconButton = OudsTextInputTrailingIconButton(
        imageVector = Icons.Filled.DateRange,
        contentDescription = "Display calendar",
        onClick = { }),
    outlined = true,
    error = OudsError(message = "This field can't be empty.")
)
```

Sample: [`OudsTextInputValueBasedSample`](../../../core/src/main/java/com/orange/ouds/core/component/samples/OudsTextInputSamples.kt).

```kotlin
var value by remember { mutableStateOf("Text") }
OudsTextInput(
    value = value,
    onValueChange = { value = it },
    label = "Label",
    placeholder = "Placeholder",
    leadingIcon = OudsTextInputLeadingIcon(
        imageVector = Icons.Filled.FavoriteBorder,
        contentDescription = ""
    ),
    prefix = "Prefix",
    suffix = "Suffix",
    loader = OudsTextInputLoader(null),
    helperText = "Helper text",
    helperLink = OudsTextInputHelperLink(text = "Helper link", onClick = { })
)
```

---

## TextArea

Same two API variants as `OudsTextInput` (state-based / value-based).

Sample: [`OudsTextAreaStateBasedSample`](../../../core/src/main/java/com/orange/ouds/core/component/samples/OudsTextAreaSamples.kt).

```kotlin
OudsTextArea(
    textFieldState = rememberTextFieldState("I would like to report an issue with my recent order. The product arrived damaged and I would appreciate a replacement or refund."),
    label = "Feedback",
    placeholder = "Share your thoughts or report an issue",
    loader = OudsTextInputLoader(null),
    helperText = "Please provide as much detail as possible (minimum 20 characters)",
    helperLink = OudsTextInputHelperLink(text = "Guidelines", onClick = { /* Open guidelines */ })
)
```

Sample: [`OudsTextAreaStateBasedErrorSample`](../../../core/src/main/java/com/orange/ouds/core/component/samples/OudsTextAreaSamples.kt).

```kotlin
OudsTextArea(
    textFieldState = rememberTextFieldState(),
    label = "Comment",
    placeholder = "Add your comment here",
    outlined = true,
    error = OudsError(message = "Please enter at least 10 characters.")
)
```

Sample: [`OudsTextAreaValueBasedSample`](../../../core/src/main/java/com/orange/ouds/core/component/samples/OudsTextAreaSamples.kt).

```kotlin
var value by remember { mutableStateOf("I would like to report an issue with my recent order. The product arrived damaged and I would appreciate a replacement or refund.") }
OudsTextArea(
    value = value,
    onValueChange = { value = it },
    label = "Feedback",
    placeholder = "Share your thoughts or report an issue",
    loader = OudsTextInputLoader(null),
    helperText = "Please provide as much detail as possible (minimum 20 characters)",
    helperLink = OudsTextInputHelperLink(text = "Guidelines", onClick = { /* Open guidelines */ })
)
```

---

## PasswordInput

Uses `OudsPasswordInputState` to manage visibility toggle. Create the state with `rememberOudsPasswordInputState()`.

Sample: [`OudsPasswordInputSample`](../../../core/src/main/java/com/orange/ouds/core/component/samples/OudsPasswordInputSamples.kt).

```kotlin
OudsPasswordInput(
    state = rememberOudsPasswordInputState(),
    lockIcon = true,
    label = "Password",
    helperText = "Your password must be between 8 and 20 characters long.",
)
```

Sample: [`OudsPasswordInputErrorSample`](../../../core/src/main/java/com/orange/ouds/core/component/samples/OudsPasswordInputSamples.kt).

```kotlin
OudsPasswordInput(
    state = rememberOudsPasswordInputState(),
    label = "Password",
    error = OudsError("Password must be at least 8 characters.")
)
```

---

## PinCodeInput

**Lengths:** `OudsPinCodeInputLength` — `Four`, `Six`, `Eight`

Sample: [`OudsPinCodeInputSample`](../../../core/src/main/java/com/orange/ouds/core/component/samples/OudsPinCodeInputSamples.kt).

```kotlin
var value by remember { mutableStateOf("") }
OudsPinCodeInput(
    value = value,
    onValueChange = { value = it },
    length = OudsPinCodeInputLength.Four,
    helperText = "Enter the 4-digit code sent to your phone."
)
```

Sample: [`OudsPinCodeInputErrorSample`](../../../core/src/main/java/com/orange/ouds/core/component/samples/OudsPinCodeInputSamples.kt).

```kotlin
var value by remember { mutableStateOf("1234") }
OudsPinCodeInput(
    value = value,
    onValueChange = { value = it },
    length = OudsPinCodeInputLength.Four,
    error = OudsError("Verification failed. Check and enter the correct code."),
    helperText = "Enter the 4-digit code sent to your phone."
)
```

Sample: [`OudsPinCodeInputWithVisibleCharactersSample`](../../../core/src/main/java/com/orange/ouds/core/component/samples/OudsPinCodeInputSamples.kt).

```kotlin
var value by remember { mutableStateOf("1234") }
OudsPinCodeInput(
    value = value,
    onValueChange = { value = it },
    length = OudsPinCodeInputLength.Four,
    hiddenCharacters = false,
    helperText = "Enter the 4-digit code sent to your phone."
)
```
