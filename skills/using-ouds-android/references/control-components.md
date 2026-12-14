# OUDS Android — Control Components

All components are in the `com.orange.ouds.core.component` package.  
Use `stringResource(R.string.*)` for user-visible strings in applications. Official samples below retain their original demonstration strings.

> **Naming Convention:** All OUDS components follow the `Ouds*` prefix naming pattern (e.g., `OudsButton`, `OudsTag`, `OudsTextInput`).

## Table of Contents

- [OudsCheckbox](#checkbox) — Standalone checkbox
- [OudsCheckboxItem](#checkboxitem) — Checkbox with label and description
- [OudsFilterChip](#filterchip) — Selectable filter chip
- [OudsRadioButton](#radiobutton) — Standalone radio button
- [OudsRadioButtonItem](#radiobuttonitem) — Radio button with label and description
- [OudsSuggestionChip](#suggestionchip) — Suggestion and action chip
- [OudsBasicSuggestionChip](#basicsuggestionchip) — Advanced suggestion chip with custom content (experimental)
- [OudsSwitch](#switch) — Standalone switch
- [OudsSwitchItem](#switchitem) — Toggle switch with label and description

---

## CheckboxItem

Signature: `OudsCheckboxItem(checked, label, onCheckedChange, modifier, description?, icon?, divider?, enabled?, error?)`  
Tri-state variant: `OudsTriStateCheckboxItem(state: ToggleableState, label, onClick, …)`

Sample: [`OudsCheckboxItemSample`](../../../core/src/main/java/com/orange/ouds/core/component/samples/OudsCheckboxItemSamples.kt).

```kotlin
var checked by remember { mutableStateOf(false) }

OudsCheckboxItem(
    checked = checked,
    label = "Terms of use",
    description = "By checking this box, I acknowledge having read the conditions of use.",
    icon = OudsControlItemIcon(imageVector = Icons.Filled.FavoriteBorder),
    onCheckedChange = { value -> checked = value }
)
```

Sample: [`OudsTriStateCheckboxItemSample`](../../../core/src/main/java/com/orange/ouds/core/component/samples/OudsCheckboxItemSamples.kt).

```kotlin
var toggleableState by remember { mutableStateOf(ToggleableState.Off) }

OudsTriStateCheckboxItem(
    state = toggleableState,
    label = "My hobbies",
    description = "Select the hobbies you practice regularly.",
    icon = OudsControlItemIcon(imageVector = Icons.Filled.FavoriteBorder),
    onClick = {
        toggleableState = when (toggleableState) {
            ToggleableState.On -> ToggleableState.Off
            ToggleableState.Off -> ToggleableState.Indeterminate
            ToggleableState.Indeterminate -> ToggleableState.On
        }
    }
)
```

---

## RadioButtonItem

Signature: `OudsRadioButtonItem(selected, label, onClick, modifier, description?, icon?, divider?, enabled?, error?)`  
**Always** wrap a group of radio items in `Modifier.selectableGroup()`.

Sample: [`OudsRadioButtonItemSample`](../../../core/src/main/java/com/orange/ouds/core/component/samples/OudsRadioButtonItemSamples.kt).

```kotlin
val shippingMethods = listOf("Standard delivery", "Express delivery", "Pick up in store")
var selectedMethod by rememberSaveable { mutableStateOf(shippingMethods.first()) }

Column(modifier = Modifier.selectableGroup()) {
    shippingMethods.forEach { method ->
        OudsRadioButtonItem(
            selected = method == selectedMethod,
            label = method,
            icon = OudsControlItemIcon(imageVector = Icons.Filled.FavoriteBorder),
            onClick = { selectedMethod = method },
            divider = true
        )
    }
}
```

Sample: [`OudsRadioButtonItemWithAnnotatedErrorMessageSample`](../../../core/src/main/java/com/orange/ouds/core/component/samples/OudsRadioButtonItemSamples.kt).

```kotlin
val shippingMethods = listOf("Standard delivery", "Express delivery", "Pick up in store")
var selectedMethod by rememberSaveable { mutableStateOf("") }

val error = OudsError(
    annotatedMessage = buildOudsAnnotatedErrorMessage {
        append("You ")
        withStrong { append("must") }
        append(" select an option")
    }
)

Column(modifier = Modifier.selectableGroup()) {
    shippingMethods.forEachIndexed { index, method ->
        OudsRadioButtonItem(
            selected = method == selectedMethod,
            label = method,
            onClick = { selectedMethod = method },
            error = if (index == shippingMethods.lastIndex) error else OudsError(""),
            divider = true
        )
    }
}
```

---

## SwitchItem

Signature: `OudsSwitchItem(checked, label, onCheckedChange, modifier, description?, icon?, divider?, enabled?, error?)`

Sample: [`OudsSwitchItemSample`](../../../core/src/main/java/com/orange/ouds/core/component/samples/OudsSwitchItemSamples.kt).

```kotlin
var checked by remember { mutableStateOf(true) }

OudsSwitchItem(
    checked = checked,
    label = "Notifications",
    description = "Display app notifications in the notification center",
    icon = OudsControlItemIcon(imageVector = Icons.Filled.FavoriteBorder),
    onCheckedChange = { value -> checked = value }
)
```

Sample: [`OudsSwitchItemWithUntintedIconSample`](../../../core/src/main/java/com/orange/ouds/core/component/samples/OudsSwitchItemSamples.kt).

```kotlin
var checked by remember { mutableStateOf(true) }

OudsSwitchItem(
    checked = checked,
    label = "Notifications",
    description = "Display app notifications in the notification center",
    icon = OudsControlItemIcon(painter = rememberRainbowHeartPainter(), tinted = false),
    onCheckedChange = { value -> checked = value }
)
```

---

## Checkbox

**Standalone checkbox** without label — use when checkbox is nested within another component with an alternative label.  
**See also:** [OudsCheckboxItem](#checkboxitem) for checkbox with label and description.

Sample: [`OudsCheckboxSample`](../../../core/src/main/java/com/orange/ouds/core/component/samples/OudsCheckboxSamples.kt).

```kotlin
var checked by remember { mutableStateOf(false) }

OudsCheckbox(
    checked = checked,
    onCheckedChange = { value -> checked = value }
)
```

Sample: [`OudsTriStateCheckboxSample`](../../../core/src/main/java/com/orange/ouds/core/component/samples/OudsCheckboxSamples.kt).

```kotlin
var toggleableState by remember { mutableStateOf(ToggleableState.Off) }

OudsTriStateCheckbox(
    state = toggleableState,
    onClick = {
        toggleableState = when (toggleableState) {
            ToggleableState.On -> ToggleableState.Off
            ToggleableState.Off -> ToggleableState.Indeterminate
            ToggleableState.Indeterminate -> ToggleableState.On
        }
    }
)
```

---

## RadioButton

**Standalone radio button** without label — use when radio button is nested within another component with an alternative label.  
**See also:** [OudsRadioButtonItem](#radiobuttonitem) for radio button with label and description.  
**Always** wrap a group of radio buttons in `Modifier.selectableGroup()`.

Sample: [`OudsRadioButtonSample`](../../../core/src/main/java/com/orange/ouds/core/component/samples/OudsRadioButtonSamples.kt).

```kotlin
val identifiers = listOf(0, 1)
var selectedId by rememberSaveable { mutableIntStateOf(identifiers.first()) }

Column(modifier = Modifier.selectableGroup()) {
    identifiers.forEach { id ->
        OudsRadioButton(
            selected = id == selectedId,
            onClick = { selectedId = id }
        )
    }
}
```

---

## Switch

**Standalone switch** without label — use when switch is nested within another component with an alternative label.  
**See also:** [OudsSwitchItem](#switchitem) for switch with label and description.

Sample: [`OudsSwitchSample`](../../../core/src/main/java/com/orange/ouds/core/component/samples/OudsSwitchSamples.kt).

```kotlin
var checked by remember { mutableStateOf(true) }
OudsSwitch(
    checked = checked,
    onCheckedChange = { value -> checked = value }
)
```

---

## FilterChip

**Selectable chip** used for filtering content.

Sample: [`OudsFilterChipTextOnlySample`](../../../core/src/main/java/com/orange/ouds/core/component/samples/OudsFilterChipSamples.kt).

```kotlin
var selected by remember { mutableStateOf(false) }
OudsFilterChip(
    selected = selected,
    onClick = { selected = !selected },
    label = "Label"
)
```

Sample: [`OudsFilterChipIconOnlySample`](../../../core/src/main/java/com/orange/ouds/core/component/samples/OudsFilterChipSamples.kt).

```kotlin
var selected by remember { mutableStateOf(false) }
OudsFilterChip(
    selected = selected,
    onClick = { selected = !selected },
    icon = OudsChipIcon(
        imageVector = Icons.Filled.FavoriteBorder,
        contentDescription = "Content description"
    )
)
```

Sample: [`OudsFilterChipTextAndIconSample`](../../../core/src/main/java/com/orange/ouds/core/component/samples/OudsFilterChipSamples.kt).

```kotlin
var selected by remember { mutableStateOf(false) }
OudsFilterChip(
    selected = selected,
    onClick = { selected = !selected },
    label = "Label",
    icon = OudsChipIcon(
        imageVector = Icons.Filled.FavoriteBorder,
        contentDescription = ""
    )
)
```

---

## SuggestionChip

**Action chip** used for suggestions and quick actions.

Sample: [`OudsSuggestionChipTextOnlySample`](../../../core/src/main/java/com/orange/ouds/core/component/samples/OudsSuggestionChipSamples.kt).

```kotlin
OudsSuggestionChip(
    onClick = { /* Do something! */ },
    label = "Label"
)
```

Sample: [`OudsSuggestionChipIconOnlySample`](../../../core/src/main/java/com/orange/ouds/core/component/samples/OudsSuggestionChipSamples.kt).

```kotlin
OudsSuggestionChip(
    onClick = { /* Do something! */ },
    icon = OudsChipIcon(
        imageVector = Icons.Filled.FavoriteBorder,
        contentDescription = "Content description"
    )
)
```

Sample: [`OudsSuggestionChipTextAndIconSample`](../../../core/src/main/java/com/orange/ouds/core/component/samples/OudsSuggestionChipSamples.kt).

```kotlin
OudsSuggestionChip(
    onClick = { /* Do something! */ },
    label = "Label",
    icon = OudsChipIcon(
        imageVector = Icons.Filled.FavoriteBorder,
        contentDescription = ""
    )
)
```

---

## BasicSuggestionChip

**Advanced suggestion chip** with customizable content — experimental API for implementing components that look close to a standard OUDS suggestion chip.

> **⚠️ Experimental API**: This component is annotated with `@ExperimentalOudsApi` and `@RestrictedOudsApi`. Use with caution as the API may change.

Signature: `OudsBasicSuggestionChip(onClick, label, modifier, enabled?, interactionSource?, content?)`  
Variants: Icon only and text + icon overloads available

Sample: [`OudsBasicSuggestionChipTextOnlySample`](../../../core/src/main/java/com/orange/ouds/core/component/samples/OudsSuggestionChipSamples.kt).

```kotlin
OudsBasicSuggestionChip(
    onClick = { /* Do something! */ },
    label = "Label"
) {
    Column {
        Label()
        Text(
            text = "Extra label",
            color = contentColor,
            style = OudsTheme.typography.label.small.moderate
        )
    }
}
```

Sample: [`OudsBasicSuggestionChipTextAndIconSample`](../../../core/src/main/java/com/orange/ouds/core/component/samples/OudsSuggestionChipSamples.kt).

```kotlin
OudsBasicSuggestionChip(
    onClick = { /* Do something! */ },
    label = "Label",
    icon = OudsChipIcon(
        imageVector = Icons.Filled.FavoriteBorder,
        contentDescription = ""
    )
) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(OudsTheme.components.chip.space.columnGap.icon, Alignment.CenterHorizontally),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon()
        Column {
            Label()
            Text(
                text = "Extra label",
                color = contentColor,
                style = OudsTheme.typography.label.small.moderate
            )
        }
    }
}
```

> **See also:** Official samples in source code:
> - `com.orange.ouds.core.component.samples.OudsBasicSuggestionChipTextOnlySample`
> - `com.orange.ouds.core.component.samples.OudsBasicSuggestionChipIconOnlySample`
> - `com.orange.ouds.core.component.samples.OudsBasicSuggestionChipTextAndIconSample`
