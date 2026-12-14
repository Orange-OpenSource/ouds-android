# OUDS Android — Dialog Components

All components are in the `com.orange.ouds.core.component` package.  
Use `stringResource(R.string.*)` for user-visible strings in applications. Official samples below retain their original demonstration strings.

> **Naming Convention:** All OUDS components follow the `Ouds*` prefix naming pattern (e.g., `OudsButton`, `OudsTag`, `OudsTextInput`).

## Table of Contents

- [OudsAlertMessage](#alertmessage) — Full-featured alert with actions
- [OudsBottomSheetScaffold](#bottomsheetscaffold) — Standard bottom sheet scaffold
- [OudsInlineAlert](#inlinealert) — Compact inline alert
- [OudsModalBottomSheet](#modalbottomsheet) — Modal bottom sheet

---

## AlertMessage

**Statuses:** `OudsAlertMessageStatus` — `Neutral`, `Accent(icon?)`, `Positive`, `Warning`, `Negative`, `Info`  
**Action link positions:** `OudsAlertMessageActionLinkPosition` — `Bottom` (default), `TopEnd`

Sample: [`OudsAlertMessageSample`](../../../core/src/main/java/com/orange/ouds/core/component/samples/OudsAlertMessageSamples.kt).

```kotlin
OudsAlertMessage(
    label = "New features available",
    description = "We've added exciting new features to improve your experience.",
    status = OudsAlertMessageStatus.Accent(OudsAlertIcon(imageVector = Icons.Filled.FavoriteBorder)),
    onClose = { /* Close the alert message */ },
    actionLink = OudsAlertMessageActionLink(label = "Learn more", onClick = { /* Navigate to features page */ }),
    bulletList = listOf(
        "Enhanced security with biometric authentication",
        "Improved performance and faster load times",
        "New customization options for your dashboard"
    )
)
```

Sample: [`OudsAlertMessageFunctionalWithTopEndActionLinkSample`](../../../core/src/main/java/com/orange/ouds/core/component/samples/OudsAlertMessageSamples.kt).

```kotlin
OudsAlertMessage(
    label = "Account successfully verified",
    description = "Your account has been verified and is now fully activated.",
    status = OudsAlertMessageStatus.Positive,
    onClose = { /* Close the alert message */ },
    actionLink = OudsAlertMessageActionLink(label = "Details", onClick = { /* Navigate to account details */ }, position = OudsAlertMessageActionLinkPosition.TopEnd),
    bulletList = listOf(
        "All features are now unlocked",
        "You can start using premium services",
        "Your data is fully synchronized"
    )
)
```

---

## BottomSheetScaffold

**Standard bottom sheet** that co-exists with main screen content, allowing simultaneous interaction.  
**See also:** [OudsModalBottomSheet](#modalbottomsheet) for modal behavior that blocks main content.

Requires `@OptIn(ExperimentalMaterial3Api::class)` on the enclosing composable.

Sample: [`OudsBottomSheetScaffoldSample`](../../../core/src/main/java/com/orange/ouds/core/component/samples/OudsBottomSheetScaffoldSamples.kt).

```kotlin
OudsBottomSheetScaffold(
    sheetContent = {
        Text(
            modifier = Modifier.padding(vertical = OudsTheme.spaces.fixed.medium, horizontal = OudsTheme.grids.margin),
            text = "Bottom sheet content"
        )
    },
    scaffoldState = rememberBottomSheetScaffoldState(
        bottomSheetState = rememberStandardBottomSheetState(initialValue = SheetValue.Expanded)
    )
) {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text(text = "Main screen content")
    }
}
```

---

## InlineAlert

**Statuses:** `OudsInlineAlertStatus` — `Neutral`, `Accent(icon?)`, `Positive`, `Warning`, `Negative`, `Info`  
Functional statuses (`Positive`, `Warning`, `Negative`, `Info`) display a default icon automatically; no icon param.

Sample: [`OudsInlineAlertNonFunctionalStatusSample`](../../../core/src/main/java/com/orange/ouds/core/component/samples/OudsInlineAlertSamples.kt).

```kotlin
OudsInlineAlert(
    label = "Label",
    status = OudsInlineAlertStatus.Accent(OudsAlertIcon.Default)
)
```

Sample: [`OudsInlineAlertFunctionalStatusSample`](../../../core/src/main/java/com/orange/ouds/core/component/samples/OudsInlineAlertSamples.kt).

```kotlin
OudsInlineAlert(
    label = "Label",
    status = OudsInlineAlertStatus.Positive
)
```

---

## ModalBottomSheet

**Modal bottom sheet** that appears in front of app content and blocks interaction until dismissed.  
**See also:** [OudsBottomSheetScaffold](#bottomsheetscaffold) for non-modal variant.

Requires `@OptIn(ExperimentalMaterial3Api::class)` on the enclosing composable.

Sample: [`OudsModalBottomSheetSample`](../../../core/src/main/java/com/orange/ouds/core/component/samples/OudsModalBottomSheetSamples.kt).

```kotlin
OudsModalBottomSheet(
    onDismissRequest = { },
    sheetState = rememberStandardBottomSheetState()
) {
    Column(modifier = Modifier.padding(vertical = OudsTheme.spaces.fixed.medium, horizontal = OudsTheme.grids.margin)) {
        Text(text = "Modal bottom sheet content.")
    }
}
```
