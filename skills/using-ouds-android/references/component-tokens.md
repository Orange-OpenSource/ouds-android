# OUDS Android — Component Tokens Reference

Component tokens are accessed through `OudsTheme.components` inside composables wrapped in `OudsTheme`.
They require `@OptIn(RestrictedOudsApi::class)` from `com.orange.ouds.foundation`.

Prefer standard [components](components-index.md) and [semantic tokens](tokens.md). Use component tokens only when implementing custom components that need component-specific design values.

## Available Categories

These are the accessors exposed by [`OudsComponents`](../../../core/src/main/java/com/orange/ouds/core/theme/OudsComponents.kt).
Each category has its own structure; do not assume every component has `color`, `typography`, or `elevation` groups.

| Accessor | Content |
|----------|---------|
| `OudsTheme.components.alert` | Shared alert borders, sizes, and spacing |
| `OudsTheme.components.alertMessage` | Alert message borders and spacing |
| `OudsTheme.components.badge` | Badge sizes and inline padding |
| `OudsTheme.components.bar` | Bar borders, colors, effects, opacities, and sizes |
| `OudsTheme.components.bulletList` | Bullet list spacing |
| `OudsTheme.components.button` | Button borders, colors, sizes, and spacing |
| `OudsTheme.components.buttonMonochrome` | Monochrome button colors |
| `OudsTheme.components.card` | Card corner radii and elevated background colors |
| `OudsTheme.components.checkbox` | Checkbox borders and sizes |
| `OudsTheme.components.chip` | Chip badges, borders, colors, sizes, and spacing |
| `OudsTheme.components.controlItem` | Control item borders, colors, fonts, opacities, sizes, and spacing |
| `OudsTheme.components.divider` | Divider borders |
| `OudsTheme.components.icon` | Shared icon colors |
| `OudsTheme.components.inputTag` | Input tag borders and colors |
| `OudsTheme.components.link` | Link colors, sizes, and spacing |
| `OudsTheme.components.linkMonochrome` | Monochrome link colors |
| `OudsTheme.components.listItem` | List item borders, colors, fonts, opacities, sizes, and spacing |
| `OudsTheme.components.pinCodeInput` | PIN digit input widths and spacing |
| `OudsTheme.components.progressIndicator` | Progress indicator borders, colors, sizes, and spacing |
| `OudsTheme.components.progressIndicatorMonochrome` | Monochrome progress indicator colors |
| `OudsTheme.components.radioButton` | Radio button borders and sizes |
| `OudsTheme.components.skeleton` | Skeleton colors |
| `OudsTheme.components.switch` | Switch borders, colors, opacities, sizes, and spacing |
| `OudsTheme.components.tag` | Tag borders, sizes, and spacing |
| `OudsTheme.components.textArea` | Text area sizes and spacing |
| `OudsTheme.components.textInput` | Text input borders, colors, sizes, and spacing |
| `OudsTheme.components.typography` | Typography colors, large heading marker, and spacing |

`OudsChatInput` and `OudsAssistantChatInput` reuse `textInput`, `textArea`, and `button` tokens; there is no dedicated chat-input token category.

## Usage

```kotlin
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.orange.ouds.core.theme.OudsTheme
import com.orange.ouds.foundation.RestrictedOudsApi

@OptIn(RestrictedOudsApi::class)
@Composable
fun CustomButtonContent(content: @Composable () -> Unit) {
    Box(
        modifier = Modifier.padding(
            horizontal = OudsTheme.components.button.space.paddingInline.iconNoneDefault
        )
    ) {
        content()
    }
}
```

Examples of concrete token paths:

| Token | Usage |
|-------|-------|
| `OudsTheme.components.button.border.radius.rounded` | Rounded button corner radius |
| `OudsTheme.components.button.color.background.brand.enabled` | Enabled brand button background |
| `OudsTheme.components.card.border.radius.default` | Default card corner radius |
| `OudsTheme.components.card.color.background.elevatedEnabled` | Enabled elevated card background |
| `OudsTheme.components.card.color.background.elevatedDisabled` | Disabled elevated card background |
| `OudsTheme.components.chip.size.minHeight` | Minimum chip height |
| `OudsTheme.components.pinCodeInput.size.minWidthDigitInput` | Minimum PIN digit input width |
| `OudsTheme.components.pinCodeInput.size.maxWidthDigitInput` | Maximum PIN digit input width |

## Deprecations

With token specification 2.9.0, the disabled Android current-indicator tokens were removed from `OudsBarTokens`.
The compatibility accessors `OudsTheme.components.bar.color.currentIndicator.android.selected.disabled` and
`OudsTheme.components.bar.color.currentIndicator.android.unselected.disabled` are deprecated and no longer used.
Do not use them in new custom components.

## References

- [Semantic tokens](tokens.md)
- [Component index](components-index.md)
- [Generated component token interfaces](../../../theme-contract/src/main/java/com/orange/ouds/theme/tokens/components/)
