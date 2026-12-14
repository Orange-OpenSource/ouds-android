# OUDS Android — Layout Components

All components are in the `com.orange.ouds.core.component` package.  
Use `stringResource(R.string.*)` for user-visible strings in applications. Official samples below retain their original demonstration strings.

> **Naming Convention:** All OUDS components follow the `Ouds*` prefix naming pattern (e.g., `OudsButton`, `OudsTag`, `OudsTextInput`).

## Table of Contents

- [OudsCard](#card) — Content container and action card
- [OudsElevatedCard](#elevatedcard) — Elevated variant of card
- [OudsOutlinedCard](#outlinedcard) — Outlined variant of card
- [OudsColoredBox](#coloredbox) — Colored surface container
- [OudsHorizontalDivider](#divider) — Horizontal divider
- [OudsVerticalDivider](#divider) — Vertical divider
- [OudsSkeleton](#skeleton) — Loading placeholder indicator

---

## Card

A Content Container Card groups related information within a single surface. The card itself is not interactive, but it can contain independently interactive elements, such as buttons and links.

An Action Card is an interactive surface that groups related content around one primary action or navigation. The available card surface acts as the primary interaction target.

**Styles:**
- `OudsCardStyle.Filled()` — Filled card with optional divider and alternative background
- `OudsCardStyle.Elevated()` — Elevated card with shadow, optional alternative background and onBackgroundColor
- `OudsCardStyle.Outlined` — Outlined card with border

```kotlin
// Content Card (non-clickable)
OudsCard(
    modifier = Modifier.width(350.dp),
    style = OudsCardStyle.Filled()
) {
    Column(
        modifier = Modifier.padding(OudsTheme.spaces.fixed.medium),
        verticalArrangement = Arrangement.spacedBy(OudsTheme.spaces.fixed.small)
    ) {
        OudsHeadingText(text = "Opening Hours")
        OudsBodyText(text = "Monday to Friday: 9:00 AM - 6:00 PM")
        OudsBodyText(text = "Saturday: 10:00 AM - 4:00 PM")
        OudsBodyText(text = "Sunday: Closed")
    }
}

// Action Card (clickable)
OudsCard(
    onClick = { /* Add to cart */ },
    style = OudsCardStyle.Filled()
) {
    Column(
        modifier = Modifier.padding(OudsTheme.spaces.fixed.medium),
        verticalArrangement = Arrangement.spacedBy(OudsTheme.spaces.fixed.medium)
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(OudsTheme.spaces.fixed.threeExtraSmall)
        ) {
            OudsHeadingText(text = "Wireless Speaker")
            OudsBodyText(text = "Portable Bluetooth speaker with premium sound quality")
        }
        Row(
            modifier = Modifier.padding(top = OudsTheme.spaces.fixed.small),
            horizontalArrangement = Arrangement.spacedBy(OudsTheme.spaces.fixed.small)
        ) {
            OudsTag(label = "Best seller", status = OudsTagStatus.Warning(), size = OudsTagSize.Small)
            OudsTag(label = "In stock", status = OudsTagStatus.Positive(), size = OudsTagSize.Small)
        }
        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(top = OudsTheme.spaces.fixed.small)
        ) {
            OudsLabelText(
                modifier = Modifier.weight(1f),
                text = "€129.99",
                size = OudsLabelTextSize.Large,
                weight = OudsTextWeight.Strong
            )
            OudsButton(
                label = "Add to Cart",
                appearance = OudsButtonAppearance.Strong,
                onClick = {}
            )
        }
    }
}
```

---

## ElevatedCard

Convenience function for `OudsCard` with `OudsCardStyle.Elevated`. Elevated cards create separation through a shadow, giving the container a raised appearance.

```kotlin
// Content Elevated Card (non-clickable)
OudsElevatedCard(
    alternativeBackground = true
) {
    Column(
        modifier = Modifier.padding(OudsTheme.spaces.fixed.medium),
        verticalArrangement = Arrangement.spacedBy(OudsTheme.spaces.fixed.medium)
    ) {
        OudsHeadingText(text = "Community Workshop")
        OudsBodyText(text = "Join us for an interactive learning session about design systems and best practices.")
        Row(
            modifier = Modifier.padding(top = OudsTheme.spaces.fixed.small),
            horizontalArrangement = Arrangement.spacedBy(OudsTheme.spaces.fixed.small)
        ) {
            OudsTag(label = "Free event", status = OudsTagStatus.Info(), size = OudsTagSize.Small)
            OudsTag(label = "Beginner-friendly", status = OudsTagStatus.Positive(), size = OudsTagSize.Small)
        }
        OudsLabelText(
            text = "Saturday, March 15 at 2:00 PM",
            size = OudsLabelTextSize.Small,
            color = OudsTheme.colorScheme.content.muted
        )
    }
}

// Action Elevated Card (clickable)
OudsElevatedCard(
    onClick = { /* Complete profile */ },
) {
    Column(
        modifier = Modifier.padding(OudsTheme.spaces.fixed.medium),
        verticalArrangement = Arrangement.spacedBy(OudsTheme.spaces.fixed.medium)
    ) {
        OudsHeadingText(text = "Complete Your Profile")
        OudsBodyText(text = "Add your personal information to personalize your experience and unlock additional features.")
        OudsLabelText(
            text = "Profile: 60% complete",
            size = OudsLabelTextSize.Medium,
            weight = OudsTextWeight.Strong
        )
    }
}
```

---

## OutlinedCard

Convenience function for `OudsCard` with `OudsCardStyle.Outlined`. Outlined cards define their boundaries with a border.

```kotlin
// Content Outlined Card (non-clickable)
OudsOutlinedCard {
    Column(
        modifier = Modifier.padding(OudsTheme.spaces.fixed.medium),
        verticalArrangement = Arrangement.spacedBy(OudsTheme.spaces.fixed.medium)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(OudsTheme.spaces.fixed.small)
        ) {
            Icon(
                imageVector = Icons.Outlined.Phone,
                contentDescription = "Contact icon",
                tint = OudsTheme.colorScheme.content.default
            )
            OudsHeadingText(text = "Customer Service")
        }
        OudsBodyText(text = "Our team is available to help you with any questions or concerns you may have.")
        Row(
            modifier = Modifier.padding(top = OudsTheme.spaces.fixed.small),
            horizontalArrangement = Arrangement.spacedBy(OudsTheme.spaces.fixed.small)
        ) {
            OudsTag(label = "24/7 available", status = OudsTagStatus.Positive(), size = OudsTagSize.Small)
            OudsTag(label = "Multilingual", status = OudsTagStatus.Info(), size = OudsTagSize.Small)
        }
        OudsLabelText(
            text = "Average response time: 5 minutes",
            size = OudsLabelTextSize.Small,
            color = OudsTheme.colorScheme.content.muted
        )
    }
}

// Action Outlined Card (clickable)
OudsCard(
    onClick = { /* View offer */ },
    style = OudsCardStyle.Outlined
) {
    Column(
        modifier = Modifier.padding(OudsTheme.spaces.fixed.medium),
        verticalArrangement = Arrangement.spacedBy(OudsTheme.spaces.fixed.medium)
    ) {
        OudsHeadingText(text = "Special Offer")
        OudsBodyText(text = "Get 20% off on your first purchase. Limited time offer for new customers only.")
        Row(
            horizontalArrangement = Arrangement.spacedBy(OudsTheme.spaces.fixed.small)
        ) {
            OudsLabelText(
                text = "Code: WELCOME20",
                size = OudsLabelTextSize.Medium,
                weight = OudsTextWeight.Strong
            )
        }
        OudsInlineAlert(
            label = "Offer ends in 3 days",
            status = OudsInlineAlertStatus.Warning
        )
        OudsButton(
            modifier = Modifier.fillMaxWidth(),
            label = "Shop Now",
            appearance = OudsButtonAppearance.Strong,
            onClick = {}
        )
    }
}
```

---

## ColoredBox

Creates a colored surface where child OUDS components automatically switch to their monochrome variant.

**Colors:** 26 values organized by category:
- **Background** (5): `BackgroundInverseHigh`, `BackgroundInverseLow`, `BackgroundPrimary`, `BackgroundSecondary`, `BackgroundTertiary`
- **Brand** (3): `BrandPrimary`, `BrandSecondary`, `BrandTertiary`
- **Overlay** (3): `OverlayDropdown`, `OverlayModal`, `OverlayTooltip`
- **Status** (10): `StatusAccentEmphasized`, `StatusAccentMuted`, `StatusInfoEmphasized`, `StatusInfoMuted`, `StatusNegativeEmphasized`, `StatusNegativeMuted`, `StatusPositiveEmphasized`, `StatusPositiveMuted`, `StatusWarningEmphasized`, `StatusWarningMuted`
- **Surface** (5): `SurfaceInverseHigh`, `SurfaceInverseLow`, `SurfacePrimary`, `SurfaceSecondary`, `SurfaceTertiary`

> **Note:** Not all colors are supported by all themes. Check `color.isSupported` before using a color in production code.

Sample: [`OudsColoredBoxSample`](../../../core/src/main/java/com/orange/ouds/core/component/samples/OudsColoredBoxSamples.kt).

```kotlin
OudsColoredBox(color = OudsColoredBoxColor.StatusInfoEmphasized) {
    // From this point the theme is automatically adjusted to maximize the contrast with OudsColoredBoxColor.StatusInfoEmphasized
    Text("Text")
}
```

---

## Divider

Sample: [`OudsHorizontalDividerSample`](../../../core/src/main/java/com/orange/ouds/core/component/samples/OudsDividerSamples.kt).

```kotlin
Column(modifier = Modifier.padding(OudsTheme.spaces.fixed.small)) {
    Text(
        text = "Up",
        color = OudsTheme.colorScheme.content.default
    )
    OudsHorizontalDivider(modifier = Modifier.fillMaxWidth())
    Text(
        text = "Down",
        color = OudsTheme.colorScheme.content.default
    )
}
```

Sample: [`OudsVerticalDividerSample`](../../../core/src/main/java/com/orange/ouds/core/component/samples/OudsDividerSamples.kt).

```kotlin
Row(modifier = Modifier.padding(OudsTheme.spaces.fixed.small)) {
    Text(
        modifier = Modifier.weight(1f),
        text = "Start",
        color = OudsTheme.colorScheme.content.default
    )
    OudsVerticalDivider(modifier = Modifier.height(50.dp))
    Text(
        modifier = Modifier.weight(1f),
        text = "End",
        color = OudsTheme.colorScheme.content.default
    )
}
```

---

## Skeleton

A skeleton is a UI element that indicates when content is loading. The skeleton enhances user experience by temporarily replacing content with gray areas or animations that simulate the visual structure of the forthcoming content.

**Usage approaches:**

1. **Atomic skeleton** — Standalone skeleton rectangle
2. **Component skeleton parameter** — Individual component skeletons via `skeleton` parameter
3. **Skeleton provider** — Convenient for displaying multiple skeletons via `OudsSkeletonProvider`

```kotlin
// Atomic skeleton (standalone)
OudsSkeleton(
    modifier = Modifier.size(200.dp, 62.dp)
)

// Timed animation
val state = rememberOudsSkeletonState()
LaunchedEffect(state) {
    delay((OudsSkeletonState.AnimationDuration * 5L).milliseconds)
    state.stopAnimation()
}
OudsSkeleton(
    modifier = Modifier.size(200.dp, 62.dp),
    state = state
)

// Component skeleton parameter
OudsButton(
    label = "Click me",
    onClick = {},
    skeleton = OudsSkeleton(rememberOudsSkeletonState())
)

// Skeleton provider (for multiple components)
OudsSkeletonProvider(skeleton = OudsSkeleton(rememberOudsSkeletonState())) {
    OudsButton(label = "Click me", onClick = {})
    OudsTag(label = "Tag")
}
```

> **Note:** Most OUDS components in version 3.0.0+ support the `skeleton` parameter for loading states.
