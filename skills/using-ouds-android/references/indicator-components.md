# OUDS Android — Indicator Components

All components are in the `com.orange.ouds.core.component` package.  
Use `stringResource(R.string.*)` for user-visible strings in applications. Official samples below retain their original demonstration strings.

> **Naming Convention:** All OUDS components follow the `Ouds*` prefix naming pattern (e.g., `OudsButton`, `OudsTag`, `OudsTextInput`).

## Table of Contents

- [OudsBadge](#badge) — Count and status badges
- [OudsCircularProgressIndicator](#circularprogressindicator) — Circular loading indicator
- [OudsLinearProgressIndicator](#linearprogressindicator) — Linear loading indicator
- [OudsTag](#tag) — Status and category tags

---

## Tag

**Statuses:** `OudsTagStatus` — `Neutral`, `Accent`, `Positive`, `Warning`, `Negative`, `Info`  
**Assets:** `OudsTagAsset.Bullet` · `OudsTagAsset.Icon(…)` · `OudsTagAsset.Icon.Default` (functional icon per status)  
**Appearances:** `OudsTagAppearance` — `Emphasized` (default), `Muted`  
**Sizes:** `OudsTagSize` — `Default`, `Small`

Sample: [`OudsTagSample`](../../../core/src/main/java/com/orange/ouds/core/component/samples/OudsTagSamples.kt).

```kotlin
OudsTag(
    label = "Tag",
    status = OudsTagStatus.Positive(),
    size = OudsTagSize.Small
)
```

Sample: [`OudsTagWithBulletSample`](../../../core/src/main/java/com/orange/ouds/core/component/samples/OudsTagSamples.kt).

```kotlin
OudsTag(
    label = "Tag",
    status = OudsTagStatus.Positive(asset = OudsTagAsset.Bullet)
)
```

Sample: [`OudsTagWithDefaultIconSample`](../../../core/src/main/java/com/orange/ouds/core/component/samples/OudsTagSamples.kt).

```kotlin
OudsTag(
    label = "Tag",
    status = OudsTagStatus.Positive(asset = OudsTagAsset.Icon.Default)
)
```

---

## Badge

**Statuses (plain/count):** `OudsBadgeStatus` — `Neutral`, `Accent`, `Positive`, `Warning`, `Negative`, `Info`  
**Statuses (icon):** `OudsIconBadgeStatus` — `Neutral(icon?)`, `Accent(icon?)`, `Positive`, `Warning`, `Negative`, `Info`  
**Sizes:** `OudsBadgeSize` — `ExtraSmall`, `Small`, `Medium`, `Large`  
**Note:** Always provide a `contentDescription` via `Modifier.semantics { contentDescription = "…" }`.

Sample: [`OudsBadgeSample`](../../../core/src/main/java/com/orange/ouds/core/component/samples/OudsBadgeSamples.kt).

```kotlin
OudsBadge(
    modifier = Modifier.semantics {
        contentDescription = "Information"
    },
    status = OudsBadgeStatus.Info,
    size = OudsBadgeSize.Small
)
```

Sample: [`OudsBadgeWithCountSample`](../../../core/src/main/java/com/orange/ouds/core/component/samples/OudsBadgeSamples.kt).

```kotlin
val count = 10
OudsBadge(
    modifier = Modifier.semantics {
        contentDescription = "$count unread emails"
    },
    status = OudsBadgeStatus.Info,
    count = count
)
```

Sample: [`OudsBadgeWithDefaultIconSample`](../../../core/src/main/java/com/orange/ouds/core/component/samples/OudsBadgeSamples.kt).

```kotlin
OudsBadge(
    modifier = Modifier.semantics {
        contentDescription = "Information"
    },
    status = OudsIconBadgeStatus.Info,
    size = OudsBadgeSize.Large
)
```

---

## CircularProgressIndicator

**Statuses:** `OudsProgressIndicatorStatus` — `Accent` (default), `Neutral`  
**Variants:** Determinate (with progress value) · Indeterminate (loading animation)  
**Track:** Optional background track for better visibility

```kotlin
// Indeterminate (loading)
OudsCircularProgressIndicator()

// Determinate (with progress)
OudsCircularProgressIndicator(progress = { 0.75f })

// With status
OudsCircularProgressIndicator(
    progress = { 0.5f },
    status = OudsProgressIndicatorStatus.Neutral
)

// Without track (minimal)
OudsCircularProgressIndicator(
    progress = { 0.75f },
    track = false
)

// Custom size
OudsCircularProgressIndicator(
    modifier = Modifier.size(64.dp),
    progress = { 0.75f }
)
```

---

## LinearProgressIndicator

**Statuses:** `OudsProgressIndicatorStatus` — `Accent` (default), `Neutral`  
**Variants:** Determinate (with progress value) · Indeterminate (loading animation)  
**Track:** Optional background track for better visibility  
**Stop Indicator:** Optional end marker for accessibility (required if contrast < 3:1)

Sample: [`OudsLinearProgressIndicatorDeterminateSample`](../../../core/src/main/java/com/orange/ouds/core/component/samples/OudsLinearProgressIndicatorSamples.kt).

```kotlin
OudsLinearProgressIndicator(
    progress = { 0.75f },
    status = OudsProgressIndicatorStatus.Accent
)
```

Sample: [`OudsLinearProgressIndicatorIndeterminateSample`](../../../core/src/main/java/com/orange/ouds/core/component/samples/OudsLinearProgressIndicatorSamples.kt).

```kotlin
OudsLinearProgressIndicator()
```
