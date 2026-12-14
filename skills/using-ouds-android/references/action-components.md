# OUDS Android — Action Components

All components are in the `com.orange.ouds.core.component` package.  
Use `stringResource(R.string.*)` for user-visible strings in applications. Official samples below retain their original demonstration strings.

> **Naming Convention:** All OUDS components follow the `Ouds*` prefix naming pattern (e.g., `OudsButton`, `OudsTag`, `OudsTextInput`).

## Table of Contents

- [OudsButton](#button) — Default and small buttons
- [OudsFloatingActionButton](#floatingactionbutton) — Floating action button (FAB)
- [OudsNavigationButton](#navigationbutton) — Navigation button with chevron
- [OudsSmallButton](#smallbutton) — Small size button variant

---

## Button

**Layouts:** text only · icon only · text + icon  
**Sizes:** default (`OudsButton`) · small (`OudsSmallButton`)  
**Appearances:** `OudsButtonAppearance` — `Default`, `Strong`, `Brand`, `Minimal`, `Negative`  
**Note:** `Negative` appearance is forbidden inside `OudsColoredBox`.  
Inside `OudsColoredBox`, the button automatically adopts its monochrome variant.

Sample: [`OudsButtonTextOnlySample`](../../../core/src/main/java/com/orange/ouds/core/component/samples/OudsButtonSamples.kt).

```kotlin
OudsButton(
    label = "Label",
    onClick = { /* Do something! */ }
)
```

Sample: [`OudsButtonIconOnlySample`](../../../core/src/main/java/com/orange/ouds/core/component/samples/OudsButtonSamples.kt).

```kotlin
OudsButton(
    icon = OudsButtonIcon(
        imageVector = Icons.Filled.FavoriteBorder,
        contentDescription = "Content description"
    ),
    onClick = { /* Do something! */ }
)
```

Sample: [`OudsButtonTextOnlyOnColoredBackgroundSample`](../../../core/src/main/java/com/orange/ouds/core/component/samples/OudsButtonSamples.kt).

```kotlin
OudsColoredBox(color = OudsColoredBoxColor.StatusInfoEmphasized) {
    // The colors of this button are automatically adjusted to maximize the contrast with the colored background.
    OudsButton(
        label = "Label",
        onClick = { /* Do something! */ }
    )
}
```

---

## SmallButton

Same API as `OudsButton` but uses the small size variant.

Sample: [`OudsSmallButtonTextOnlySample`](../../../core/src/main/java/com/orange/ouds/core/component/samples/OudsSmallButtonSamples.kt).

```kotlin
OudsSmallButton(
    label = "Label",
    onClick = { /* Do something! */ }
)
```

Sample: [`OudsSmallButtonTextAndIconSample`](../../../core/src/main/java/com/orange/ouds/core/component/samples/OudsSmallButtonSamples.kt).

```kotlin
OudsSmallButton(
    icon = OudsButtonIcon(
        imageVector = Icons.Filled.FavoriteBorder,
        contentDescription = ""
    ),
    label = "Label",
    onClick = { /* Do something! */ }
)
```

---

## FloatingActionButton

**Sizes:** `OudsFloatingActionButton` (default) · `OudsSmallFloatingActionButton` · `OudsLargeFloatingActionButton` · `OudsExtendedFloatingActionButton` (with text)  
**Appearances:** `OudsFloatingActionButtonAppearance` — `Primary`, `Secondary`

Sample: [`OudsFloatingActionButtonSample`](../../../core/src/main/java/com/orange/ouds/core/component/samples/OudsFloatingActionButtonSamples.kt).

```kotlin
OudsFloatingActionButton(
    icon = OudsFloatingActionButtonIcon(
        imageVector = Icons.Filled.FavoriteBorder,
        contentDescription = "Content description"
    ),
    onClick = { /* Do something! */ }
)
```

Sample: [`OudsSmallFloatingActionButtonSample`](../../../core/src/main/java/com/orange/ouds/core/component/samples/OudsFloatingActionButtonSamples.kt).

```kotlin
OudsSmallFloatingActionButton(
    icon = OudsFloatingActionButtonIcon(
        imageVector = Icons.Filled.FavoriteBorder,
        contentDescription = "Content description"
    ),
    onClick = { /* Do something! */ }
)
```

Sample: [`OudsLargeFloatingActionButtonSample`](../../../core/src/main/java/com/orange/ouds/core/component/samples/OudsFloatingActionButtonSamples.kt).

```kotlin
OudsLargeFloatingActionButton(
    icon = OudsFloatingActionButtonIcon(
        imageVector = Icons.Filled.Favorite,
        contentDescription = "Content description"
    ),
    onClick = { /* Do something! */ }
)
```

Sample: [`OudsExtendedFloatingActionButtonSampleWithLabelAndIcon`](../../../core/src/main/java/com/orange/ouds/core/component/samples/OudsFloatingActionButtonSamples.kt).

```kotlin
OudsExtendedFloatingActionButton(
    label = "Label",
    icon = OudsFloatingActionButtonIcon(
        imageVector = Icons.Filled.FavoriteBorder,
        contentDescription = ""
    ),
    onClick = { /* Do something! */ }
)
```

---

## NavigationButton

**Chevrons:** `OudsNavigationButtonChevron` — `Next`, `Previous`  
**Appearances:** `OudsNavigationButtonAppearance` — `Default`, `Strong`, `Brand`, `Minimal`  
**Note:** `Brand` appearance is forbidden inside `OudsColoredBox`.  
Inside `OudsColoredBox`, the button automatically adopts its monochrome variant.

Sample: [`OudsNavigationButtonTextAndIconSample`](../../../core/src/main/java/com/orange/ouds/core/component/samples/OudsNavigationButtonSamples.kt).

```kotlin
OudsNavigationButton(
    label = "Next",
    chevron = OudsNavigationButtonChevron.Next,
    onClick = { /* Navigate to next screen */ }
)
```

Sample: [`OudsNavigationButtonIconOnlySample`](../../../core/src/main/java/com/orange/ouds/core/component/samples/OudsNavigationButtonSamples.kt).

```kotlin
OudsNavigationButton(
    chevron = OudsNavigationButtonChevron.Next,
    onClick = { /* Navigate to next screen */ }
)
```
