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
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.Interaction
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CardElevation
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.compositeOver
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.orange.ouds.core.component.common.OudsComponentState
import com.orange.ouds.core.component.common.bottomBorder
import com.orange.ouds.core.component.common.outerBorder
import com.orange.ouds.core.extensions.InteractionState
import com.orange.ouds.core.extensions.collectInteractionStateAsState
import com.orange.ouds.core.extensions.visible
import com.orange.ouds.core.theme.LocalParentBackgroundColor
import com.orange.ouds.core.theme.LocalParentEnabled
import com.orange.ouds.core.theme.LocalSkeleton
import com.orange.ouds.core.theme.LocalThemeSettings
import com.orange.ouds.core.theme.OudsTheme
import com.orange.ouds.core.utilities.OudsPreview
import com.orange.ouds.core.utilities.OudsPreviewDevice
import com.orange.ouds.core.utilities.OudsPreviewableComponent
import com.orange.ouds.core.utilities.PreviewEnumEntries
import com.orange.ouds.core.utilities.PreviewFlowRow
import com.orange.ouds.core.utilities.PreviewPaddingDefault
import com.orange.ouds.core.utilities.getPreviewEnumEntry
import com.orange.ouds.core.utilities.getPreviewTheme
import com.orange.ouds.core.utilities.mapSettings
import com.orange.ouds.foundation.RestrictedOudsApi
import com.orange.ouds.foundation.extensions.ifNotNull
import com.orange.ouds.foundation.extensions.orElse
import com.orange.ouds.foundation.utilities.BasicPreviewParameterProvider
import com.orange.ouds.theme.OudsThemeContract

/**
 * A Content Container Card groups related information within a single surface. The card itself is not interactive, but it can contain independently
 * interactive elements, such as buttons and links. Its content is customizable through a slot, allowing designers to adapt the internal layout without
 * changing the behavior of the container.
 *
 * This version of the card is *non-clickable*. Use other overload for a clickable card.
 *
 * > Design guidelines: [unified-design-system.orange.com](https://r.orange.fr/r/S-ouds-doc-content-card)
 *
 * > Design name: Card
 *
 * > Design version: 1.0.0
 *
 * @param modifier The [Modifier] to be applied to this card.
 * @param style Style of the card among [OudsCardStyle] values.
 * @param enabled Controls the enabled state of the card. When `false`, the OUDS components inside will be in disabled state.
 * @param skeleton A placeholder state of the component used when the content is not yet available (while loading). The component shows the correct visual
 *    structure but with placeholder elements (grey or shimmering blocks) instead of actual content.
 *    Can be set directly or inherited from [OudsSkeletonProvider]. See [OudsSkeleton] class documentation for all approaches.
 * @param content The content displayed on the card. The [OudsCardScope] receiver provides access to the current card state through [OudsCardScope.state].
 *
 * @sample com.orange.ouds.core.component.samples.OudsCardSample
 * @sample com.orange.ouds.core.component.samples.OudsFilledCardSample
 */
@Composable
fun OudsCard(
    modifier: Modifier = Modifier,
    style: OudsCardStyle = OudsCardDefaults.Style,
    enabled: Boolean = true,
    skeleton: OudsSkeleton? = LocalSkeleton.current,
    content: @Composable OudsCardScope.() -> Unit = { },
) {
    OudsCard(
        nullableOnClick = null,
        modifier = modifier,
        style = style,
        enabled = enabled,
        skeleton = skeleton,
        interactionSource = null,
        content = content
    )
}

/**
 * An Action card is an interactive surface that groups related content around one primary action or navigation. The available card surface acts as the primary
 * interaction target. When supported, the card may also contain independent secondary actions. Each action must remain accessible and behave independently.
 * Unlike the Card component, the Action card always provides a primary interaction.
 *
 * This version of the card is *clickable*. Use other overload for a non-clickable card.
 *
 * > Design guidelines: [unified-design-system.orange.com](https://r.orange.fr/r/S-ouds-doc-action-card)
 *
 * > Design name: Action Card
 *
 * > Design version: 1.0.0
 *
 * @param onClick The action to perform when this card is clicked.
 * @param modifier The [Modifier] to be applied to this card.
 * @param style Style of the card among [OudsCardStyle] values.
 * @param enabled Controls the enabled state of the card. When `false`, the OUDS components inside will be in disabled state.
 * @param loader An optional loading progress indicator displayed in place of the card's content to indicate an ongoing operation.
 * @param skeleton A placeholder state of the component used when the content is not yet available (while loading). The component shows the correct visual
 *    structure but with placeholder elements (grey or shimmering blocks) instead of actual content.
 *    Can be set directly or inherited from [OudsSkeletonProvider]. See [OudsSkeleton] class documentation for all approaches.
 * @param interactionSource An optional hoisted [MutableInteractionSource] for observing and emitting [Interaction]s for this card. Note that if `null`
 *    is provided, interactions will still happen internally.
 * @param content The content displayed on the card. The [OudsCardScope] receiver provides access to the current card state through [OudsCardScope.state].
 *
 * @sample com.orange.ouds.core.component.samples.OudsFilledActionCardSample
 */
@Composable
fun OudsCard(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    style: OudsCardStyle = OudsCardDefaults.Style,
    enabled: Boolean = true,
    loader: OudsCardLoader? = null,
    skeleton: OudsSkeleton? = LocalSkeleton.current,
    interactionSource: MutableInteractionSource? = null,
    content: @Composable OudsCardScope.() -> Unit = { },
) {
    OudsCard(
        nullableOnClick = onClick,
        modifier = modifier,
        style = style,
        enabled = enabled,
        loader = loader,
        skeleton = skeleton,
        interactionSource = interactionSource,
        content = content
    )
}

/**
 * This is a convenience function for [OudsCard] with [OudsCardStyle.Elevated]. Elevated cards create separation through a shadow, giving the container
 * a raised appearance.
 *
 * This version of the elevated card is *non-clickable*. Use other overload for a clickable elevated card.
 *
 * > Design guidelines: [unified-design-system.orange.com](https://r.orange.fr/r/S-ouds-doc-content-card)
 *
 * > Design name: Card
 *
 * > Design version: 1.0.0
 *
 * @param modifier The [Modifier] to be applied to this card.
 * @param alternativeBackground Controls the display of the alternative color background which provide a different visual appearance. Defaults to `false`.
 * @param onBackgroundColor The background color on which the elevated card is displayed among [OudsCardOnBackgroundColor].
 * @param enabled Controls the enabled state of the card. When `false`, the OUDS components inside will be in disabled state.
 * @param skeleton A placeholder state of the component used when the content is not yet available (while loading). The component shows the correct visual
 *    structure but with placeholder elements (grey or shimmering blocks) instead of actual content.
 *    Can be set directly or inherited from [OudsSkeletonProvider]. See [OudsSkeleton] class documentation for all approaches.
 * @param content The content displayed on the card. The [OudsCardScope] receiver provides access to the current card state through [OudsCardScope.state].
 *
 * @sample com.orange.ouds.core.component.samples.OudsElevatedCardSample
 *
 * @see OudsCard
 */
@Composable
fun OudsElevatedCard(
    modifier: Modifier = Modifier,
    alternativeBackground: Boolean = OudsCardDefaults.AlternativeBackground,
    onBackgroundColor: OudsCardOnBackgroundColor = OudsCardDefaults.OnBackgroundColor,
    enabled: Boolean = true,
    skeleton: OudsSkeleton? = LocalSkeleton.current,
    content: @Composable OudsCardScope.() -> Unit = { },
) {
    OudsCard(
        modifier = modifier,
        style = OudsCardStyle.Elevated(alternativeBackground = alternativeBackground, onBackgroundColor = onBackgroundColor),
        enabled = enabled,
        skeleton = skeleton,
        content = content
    )
}

/**
 * This is a convenience function for [OudsCard] with [OudsCardStyle.Elevated]. Elevated cards create separation through a shadow, giving the container
 * a raised appearance.
 *
 * This version of the elevated card is *clickable*. Use other overload for a non-clickable elevated card.
 *
 * > Design guidelines: [unified-design-system.orange.com](https://r.orange.fr/r/S-ouds-doc-action-card)
 *
 * > Design name: Action Card
 *
 * > Design version: 1.0.0
 *
 * @param onClick The action to perform when this card is clicked.
 * @param modifier The [Modifier] to be applied to this card.
 * @param alternativeBackground Controls the display of the alternative color background. Defaults to `false`.
 * @param onBackgroundColor The background color on which the elevated card is displayed among [OudsCardOnBackgroundColor].
 * @param enabled Controls the enabled state of the card. When `false`, the OUDS components inside will be in disabled state.
 * @param loader An optional loading progress indicator displayed in place of the card's content to indicate an ongoing operation.
 * @param skeleton A placeholder state of the component used when the content is not yet available (while loading). The component shows the correct visual
 *    structure but with placeholder elements (grey or shimmering blocks) instead of actual content.
 *    Can be set directly or inherited from [OudsSkeletonProvider]. See [OudsSkeleton] class documentation for all approaches.
 * @param interactionSource An optional hoisted [MutableInteractionSource] for observing and emitting [Interaction]s for this card. Note that if `null`
 *    is provided, interactions will still happen internally.
 * @param content The content displayed on the card. The [OudsCardScope] receiver provides access to the current card state through [OudsCardScope.state].
 *
 * @sample com.orange.ouds.core.component.samples.OudsElevatedActionCardSample
 *
 * @see OudsCard
 */
@Composable
fun OudsElevatedCard(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    alternativeBackground: Boolean = OudsCardDefaults.AlternativeBackground,
    onBackgroundColor: OudsCardOnBackgroundColor = OudsCardDefaults.OnBackgroundColor,
    enabled: Boolean = true,
    loader: OudsCardLoader? = null,
    skeleton: OudsSkeleton? = LocalSkeleton.current,
    interactionSource: MutableInteractionSource? = null,
    content: @Composable OudsCardScope.() -> Unit = { },
) {
    OudsCard(
        onClick = onClick,
        modifier = modifier,
        style = OudsCardStyle.Elevated(alternativeBackground = alternativeBackground, onBackgroundColor = onBackgroundColor),
        enabled = enabled,
        loader = loader,
        skeleton = skeleton,
        interactionSource = interactionSource,
        content = content
    )
}

/**
 * This is a convenience function for [OudsCard] with [OudsCardStyle.Outlined]. Outlined cards define their boundaries with a border.
 *
 * This version of the outlined card is *non-clickable*. Use other overload for a clickable outlined card.
 *
 * > Design guidelines: [unified-design-system.orange.com](https://r.orange.fr/r/S-ouds-doc-content-card)
 *
 * > Design name: Card
 *
 * > Design version: 1.0.0
 *
 * @param modifier The [Modifier] to be applied to this card.
 * @param enabled Controls the enabled state of the card. When `false`, the OUDS components inside will be in disabled state.
 * @param skeleton A placeholder state of the component used when the content is not yet available (while loading). The component shows the correct visual
 *    structure but with placeholder elements (grey or shimmering blocks) instead of actual content.
 *    Can be set directly or inherited from [OudsSkeletonProvider]. See [OudsSkeleton] class documentation for all approaches.
 * @param content The content displayed on the card. The [OudsCardScope] receiver provides access to the current card state through [OudsCardScope.state].
 *
 * @sample com.orange.ouds.core.component.samples.OudsOutlinedCardSample
 *
 * @see OudsCard
 */
@Composable
fun OudsOutlinedCard(
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    skeleton: OudsSkeleton? = LocalSkeleton.current,
    content: @Composable OudsCardScope.() -> Unit = { },
) {
    OudsCard(
        modifier = modifier,
        style = OudsCardStyle.Outlined,
        enabled = enabled,
        skeleton = skeleton,
        content = content
    )
}

/**
 * This is a convenience function for [OudsCard] with [OudsCardStyle.Outlined]. Outlined cards define their boundaries with a border.
 *
 * This version of the outlined card is *clickable*. Use other overload for a non-clickable outlined card.
 *
 * > Design guidelines: [unified-design-system.orange.com](https://r.orange.fr/r/S-ouds-doc-action-card)
 *
 * > Design name: Action Card
 *
 * > Design version: 1.0.0
 *
 * @param onClick The action to perform when this card is clicked.
 * @param modifier The [Modifier] to be applied to this card.
 * @param enabled Controls the enabled state of the card. When `false`, the OUDS components inside will be in disabled state.
 * @param loader An optional loading progress indicator displayed in place of the card's content to indicate an ongoing operation.
 * @param skeleton A placeholder state of the component used when the content is not yet available (while loading). The component shows the correct visual
 *    structure but with placeholder elements (grey or shimmering blocks) instead of actual content.
 *    Can be set directly or inherited from [OudsSkeletonProvider]. See [OudsSkeleton] class documentation for all approaches.
 * @param interactionSource An optional hoisted [MutableInteractionSource] for observing and emitting [Interaction]s for this card. Note that if `null`
 *    is provided, interactions will still happen internally.
 * @param content The content displayed on the card. The [OudsCardScope] receiver provides access to the current card state through [OudsCardScope.state].
 *
 * @sample com.orange.ouds.core.component.samples.OudsOutlinedActionCardSample
 *
 * @see OudsCard
 */
@Composable
fun OudsOutlinedCard(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    loader: OudsCardLoader? = null,
    skeleton: OudsSkeleton? = LocalSkeleton.current,
    interactionSource: MutableInteractionSource? = null,
    content: @Composable OudsCardScope.() -> Unit = { },
) {
    OudsCard(
        onClick = onClick,
        modifier = modifier,
        style = OudsCardStyle.Outlined,
        enabled = enabled,
        loader = loader,
        skeleton = skeleton,
        interactionSource = interactionSource,
        content = content
    )
}

@Composable
@JvmName("OudsCardNullableOnClick")
internal fun OudsCard(
    nullableOnClick: (() -> Unit)?,
    modifier: Modifier,
    style: OudsCardStyle,
    enabled: Boolean,
    loader: OudsCardLoader? = null,
    skeleton: OudsSkeleton?,
    interactionSource: MutableInteractionSource?,
    content: @Composable (OudsCardScope.() -> Unit)
) {
    val enabled = LocalParentEnabled.current && enabled
    @Suppress("NAME_SHADOWING") val interactionSource = interactionSource ?: remember { MutableInteractionSource() }
    val interactionState by interactionSource.collectInteractionStateAsState()
    val state = getCardState(enabled = enabled, loader = loader, skeleton = skeleton, interactionState = interactionState)

    with(OudsTheme.components.card) {
        val borderRadius = if (LocalThemeSettings.current.roundedCornerCards == true) border.radius.rounded else border.radius.default
        val shape = RoundedCornerShape(borderRadius)

        val borderColor = rememberNullableInteractionColor(interactionState = interactionState) { cardInteractionState ->
            val cardState = getCardState(enabled = enabled, loader = loader, skeleton = skeleton, interactionState = cardInteractionState)
            borderColor(style = style, state = cardState)
        }
        val backgroundColor = rememberNullableInteractionColor(interactionState = interactionState) { cardInteractionState ->
            val cardState = getCardState(enabled = enabled, loader = loader, skeleton = skeleton, interactionState = cardInteractionState)
            backgroundColor(style = style, state = cardState)
        }

        val clickableModifier = if (nullableOnClick != null) {
            Modifier.clickable(
                enabled = state.areInteractionsEnabled,
                interactionSource = interactionSource,
                indication = interactionValuesIndication(borderColor, backgroundColor),
                onClick = nullableOnClick
            )
        } else {
            Modifier
        }

        val scope = remember { OudsCardScope() }

        SkeletonLayout(
            modifier = modifier,
            componentState = state,
            state = skeleton?.state,
            securityMargin = false,
            shape = shape
        ) { contentModifier ->
            Card(
                modifier = contentModifier
                    .then(clickableModifier)
                    .cardDivider(style = style, borderRadius = borderRadius)
                    .outerBorder(state = state, shape = shape),
                shape = shape,
                colors = CardDefaults.cardColors(
                    containerColor = backgroundColor.value.orElse { Color.Unspecified }
                ),
                elevation = cardElevation(style = style),
                border = borderColor.value?.let { borderColor ->
                    BorderStroke(width = OudsTheme.borders.width.default, color = borderColor)
                }
            ) {
                Box {
                    Box(
                        modifier = Modifier.visible(state != OudsCardState.Loading)
                    ) {
                        CompositionLocalProvider(LocalParentEnabled provides enabled) {
                            with(scope) {
                                this.state = state
                                content()
                            }
                        }
                    }
                    if (state == OudsCardState.Loading) {
                        Box(modifier = Modifier.matchParentSize()) {
                            OudsCircularProgressIndicator(
                                modifier = Modifier.align(Alignment.Center),
                                status = OudsProgressIndicatorStatus.Accent,
                                nullableProgress = loader?.progress?.let { { it } },
                                track = false,
                                indicatorSize = 40.dp
                            )
                        }
                    }
                }
            }
        }
    }
}

/**
 * Default values for [OudsCard].
 */
object OudsCardDefaults {

    val AlternativeBackground = false

    val Background = true

    val OnBackgroundColor = OudsCardOnBackgroundColor.Default

    val Style = OudsCardStyle.Filled()
}

/**
 * Represents the possible background colors on which an [OudsCard] can be displayed.
 */
enum class OudsCardOnBackgroundColor {
    /**
     * Color is automatically detected when the card is placed on an [OudsColoredBox], an [OudsModalBottomSheet] or an [OudsBottomSheetScaffold].
     * Otherwise, the background primary color is used.
     */
    Default,
    BackgroundPrimary,
    BackgroundSecondary,
    BackgroundTertiary,
    BackgroundInverseLow,
    BackgroundInverseHigh,

    @Deprecated("Please use OverlaySurface instead.", ReplaceWith("OudsCardOnBackgroundColor.OverlaySurface"))
    OverlayModalSheet,
    OverlaySurface;

    val value: Color
        @Composable
        @Suppress("DEPRECATION")
        get() = with(OudsTheme.colorScheme) {
            when (this@OudsCardOnBackgroundColor) {
                BackgroundPrimary -> background.primary
                BackgroundSecondary -> background.secondary
                BackgroundTertiary -> background.tertiary
                BackgroundInverseLow -> background.inverseLow
                BackgroundInverseHigh -> background.inverseHigh
                OverlayModalSheet -> overlay.modalSheet
                OverlaySurface -> overlay.surface
                Default -> {
                    val parentBackgroundColor = LocalParentBackgroundColor.current
                    ifNotNull(LocalColoredBoxColor.current?.toOnBackgroundColor(), parentBackgroundColor) { _, parentBackgroundColor ->
                        parentBackgroundColor
                    }.orElse {
                        background.primary
                    }
                }
            }
        }
}

private fun OudsColoredBoxColor.toOnBackgroundColor(): OudsCardOnBackgroundColor? =
    @Suppress("DEPRECATION")
    when (this) {
        OudsColoredBoxColor.BackgroundInverseHigh -> OudsCardOnBackgroundColor.BackgroundInverseHigh
        OudsColoredBoxColor.BackgroundInverseLow -> OudsCardOnBackgroundColor.BackgroundInverseLow
        OudsColoredBoxColor.BackgroundPrimary -> OudsCardOnBackgroundColor.BackgroundPrimary
        OudsColoredBoxColor.BackgroundSecondary -> OudsCardOnBackgroundColor.BackgroundSecondary
        OudsColoredBoxColor.BackgroundTertiary -> OudsCardOnBackgroundColor.BackgroundTertiary
        OudsColoredBoxColor.OverlayModal -> OudsCardOnBackgroundColor.OverlayModalSheet
        OudsColoredBoxColor.OverlaySurface -> OudsCardOnBackgroundColor.OverlaySurface
        else -> null
    }

sealed class OudsCardStyle {
    /**
     * Filled cards use an additional background layer to visually separate their content from the surrounding interface. The card itself can remain
     * transparent, allowing the underlying surface to show through.
     *
     * @param background Controls the display of the predefined color background. Defaults to `true`.
     * @param divider Controls the display of a divider at the bottom of the card. Defaults to `false`.
     */
    class Filled(
        val background: Boolean = OudsCardDefaults.Background,
        val divider: Boolean = false
    ) : OudsCardStyle()

    /**
     * Outlined cards define their boundaries with a border.
     */
    object Outlined : OudsCardStyle()

    /**
     * Elevated cards create separation through a shadow, giving the container a raised appearance.
     *
     * @param alternativeBackground Controls the display of the alternative color background which provide a different visual appearance. Defaults to `false`.
     * @param onBackgroundColor The background color on which the card is displayed.
     */
    class Elevated(
        val alternativeBackground: Boolean = OudsCardDefaults.AlternativeBackground,
        val onBackgroundColor: OudsCardOnBackgroundColor = OudsCardDefaults.OnBackgroundColor
    ) : OudsCardStyle()

}

/**
 * State of an [OudsCard].
 */
enum class OudsCardState : OudsComponentState {
    Enabled, Hovered, Focused, Pressed, Loading, Disabled, Skeleton
}

/**
 * Scope for the content of an [OudsCard].
 *
 * @property state The current state of the card.
 */
class OudsCardScope {
    var state: OudsCardState by mutableStateOf(OudsCardState.Enabled)
        internal set
}

/**
 * A circular loading indicator displayed in an [OudsCard].
 *
 * @param progress The loading progress, where 0.0 represents no progress and 1.0 represents full progress.
 *   Values outside of this range are coerced into the range.
 *   Set this value to `null` to display a circular indeterminate progress indicator.
 */
class OudsCardLoader(val progress: Float? = null)

@Composable
private fun cardElevation(style: OudsCardStyle): CardElevation {
    with(OudsTheme.elevations) {
        val elevation = when (style) {
            is OudsCardStyle.Filled, OudsCardStyle.Outlined -> none.value.dp
            is OudsCardStyle.Elevated -> raised.value.dp
        }
        return CardDefaults.cardElevation(
            defaultElevation = elevation,
            pressedElevation = elevation,
            focusedElevation = elevation,
            hoveredElevation = elevation,
            draggedElevation = elevation,
            disabledElevation = elevation
        )
    }
}

@Composable
private fun borderColor(style: OudsCardStyle, state: OudsCardState) = with(OudsTheme.colorScheme) {
    when (style) {
        OudsCardStyle.Outlined -> {
            when (state) {
                OudsCardState.Enabled -> border.default
                OudsCardState.Hovered -> action.hover
                OudsCardState.Focused -> action.focus
                OudsCardState.Pressed -> action.pressed
                OudsCardState.Loading -> action.loading
                OudsCardState.Disabled -> action.disabled
                OudsCardState.Skeleton -> null
            }
        }
        is OudsCardStyle.Filled, is OudsCardStyle.Elevated -> null
    }
}

@Composable
private fun Modifier.cardDivider(style: OudsCardStyle, borderRadius: Dp): Modifier {
    return if (style is OudsCardStyle.Filled && style.divider) {
        bottomBorder(width = 1.dp, color = OudsTheme.colorScheme.border.muted, cornerRadius = borderRadius)
    } else {
        this
    }
}

@Composable
private fun backgroundColor(style: OudsCardStyle, state: OudsCardState) = with(OudsTheme.colorScheme.action.support) {
    when (style) {
        OudsCardStyle.Outlined -> Color.Transparent
        is OudsCardStyle.Filled -> {
            when (state) {
                OudsCardState.Enabled -> if (style.background) enabled else Color.Transparent
                OudsCardState.Disabled -> disabled
                OudsCardState.Hovered -> hover
                OudsCardState.Focused -> focus
                OudsCardState.Pressed -> pressed
                OudsCardState.Loading -> loading
                OudsCardState.Skeleton -> null
            }
        }
        is OudsCardStyle.Elevated -> {
            when (state) {
                OudsCardState.Enabled -> if (style.alternativeBackground) enabled else OudsTheme.components.card.color.background.elevatedEnabled
                OudsCardState.Disabled -> if (style.alternativeBackground) disabled else OudsTheme.components.card.color.background.elevatedDisabled
                OudsCardState.Hovered -> hover
                OudsCardState.Focused -> focus
                OudsCardState.Pressed -> pressed
                OudsCardState.Loading -> loading
                OudsCardState.Skeleton -> null
            }?.compositeOver(style.onBackgroundColor.value) // Blend with an opaque color to avoid issues with elevated shadow being visible inside the card
        }
    }
}

@Composable
private fun getCardState(enabled: Boolean, loader: OudsCardLoader?, skeleton: OudsSkeleton?, interactionState: InteractionState): OudsCardState {
    return getPreviewEnumEntry<OudsCardState>().orElse {
        when {
            skeleton != null -> OudsCardState.Skeleton
            !enabled -> OudsCardState.Disabled
            loader != null -> OudsCardState.Loading
            interactionState == InteractionState.Hovered -> OudsCardState.Hovered
            interactionState == InteractionState.Pressed -> OudsCardState.Pressed
            interactionState == InteractionState.Focused -> OudsCardState.Focused
            else -> OudsCardState.Enabled
        }
    }
}

@Preview(
    name = "Light",
    heightDp = OudsPreviewableComponent.Card.ActionFilled.PreviewHeightDp,
    widthDp = OudsPreviewableComponent.Card.ActionFilled.PreviewWidthDp,
    device = OudsPreviewDevice
)
@Preview(
    name = "Dark",
    uiMode = UI_MODE_NIGHT_YES or UI_MODE_TYPE_NORMAL,
    heightDp = OudsPreviewableComponent.Card.ActionFilled.PreviewHeightDp,
    widthDp = OudsPreviewableComponent.Card.ActionFilled.PreviewWidthDp,
    device = OudsPreviewDevice
)
@Composable
private fun PreviewOudsActionCardFilled(@PreviewParameter(OudsCardWithRoundedCornersPreviewParameterProvider::class) roundedCorners: Boolean) {
    PreviewOudsActionCard(
        theme = getPreviewTheme(),
        darkThemeEnabled = isSystemInDarkTheme(),
        roundedCorners = roundedCorners,
        styleName = OudsCardStyle.Filled::class.simpleName
    )
}

@Preview(
    name = "Light",
    heightDp = OudsPreviewableComponent.Card.ActionOutlined.PreviewHeightDp,
    widthDp = OudsPreviewableComponent.Card.ActionOutlined.PreviewWidthDp,
    device = OudsPreviewDevice
)
@Preview(
    name = "Dark",
    uiMode = UI_MODE_NIGHT_YES or UI_MODE_TYPE_NORMAL,
    heightDp = OudsPreviewableComponent.Card.ActionOutlined.PreviewHeightDp,
    widthDp = OudsPreviewableComponent.Card.ActionOutlined.PreviewWidthDp,
    device = OudsPreviewDevice
)
@Composable
private fun PreviewOudsActionCardOutlined(@PreviewParameter(OudsCardWithRoundedCornersPreviewParameterProvider::class) roundedCorners: Boolean) {
    PreviewOudsActionCard(
        theme = getPreviewTheme(),
        darkThemeEnabled = isSystemInDarkTheme(),
        roundedCorners = roundedCorners,
        styleName = OudsCardStyle.Outlined::class.simpleName
    )
}

@Preview(
    name = "Light",
    heightDp = OudsPreviewableComponent.Card.ActionElevated.PreviewHeightDp,
    widthDp = OudsPreviewableComponent.Card.ActionElevated.PreviewWidthDp,
    device = OudsPreviewDevice
)
@Preview(
    name = "Dark",
    uiMode = UI_MODE_NIGHT_YES or UI_MODE_TYPE_NORMAL,
    heightDp = OudsPreviewableComponent.Card.ActionElevated.PreviewHeightDp,
    widthDp = OudsPreviewableComponent.Card.ActionElevated.PreviewWidthDp,
    device = OudsPreviewDevice
)
@Composable
private fun PreviewOudsActionCardElevated(@PreviewParameter(OudsCardWithRoundedCornersPreviewParameterProvider::class) roundedCorners: Boolean) {
    PreviewOudsActionCard(
        theme = getPreviewTheme(),
        darkThemeEnabled = isSystemInDarkTheme(),
        roundedCorners = roundedCorners,
        styleName = OudsCardStyle.Elevated::class.simpleName
    )
}


@Composable
internal fun PreviewOudsActionCard(
    theme: OudsThemeContract,
    darkThemeEnabled: Boolean,
    roundedCorners: Boolean,
    styleName: String?
) = OudsPreview(theme = theme.mapSettings { it.copy(roundedCornerCards = roundedCorners) }, darkThemeEnabled = darkThemeEnabled) {
    val style = when (styleName) {
        OudsCardStyle.Filled::class.simpleName -> OudsCardStyle.Filled(divider = true)
        OudsCardStyle.Outlined::class.simpleName -> OudsCardStyle.Outlined
        OudsCardStyle.Elevated::class.simpleName -> OudsCardStyle.Elevated()
        else -> error("Unknown card style $styleName.")
    }
    PreviewEnumEntries<OudsCardState>(maxEnumEntriesInEachRow = 4) { state ->
        OudsCard(
            modifier = Modifier.width(360.dp),
            onClick = {},
            style = style,
            enabled = state != OudsCardState.Disabled,
        ) {
            PreviewCardContent()
        }
    }
}

@Preview(
    name = "Light",
    widthDp = OudsPreviewableComponent.Card.Content.PreviewWidthDp,
    device = OudsPreviewDevice
)
@Preview(
    name = "Dark",
    uiMode = UI_MODE_NIGHT_YES or UI_MODE_TYPE_NORMAL,
    widthDp = OudsPreviewableComponent.Card.Content.PreviewWidthDp,
    device = OudsPreviewDevice
)
@Composable
@Suppress("PreviewShouldNotBeCalledRecursively")
private fun PreviewOudsContentCard(@PreviewParameter(OudsCardWithRoundedCornersPreviewParameterProvider::class) roundedCorners: Boolean) {
    PreviewOudsContentCard(theme = getPreviewTheme(), darkThemeEnabled = isSystemInDarkTheme(), roundedCorners = roundedCorners)
}

@Composable
internal fun PreviewOudsContentCard(
    theme: OudsThemeContract,
    darkThemeEnabled: Boolean,
    roundedCorners: Boolean
) = OudsPreview(theme = theme.mapSettings { it.copy(roundedCornerCards = roundedCorners) }, darkThemeEnabled = darkThemeEnabled) {
    PreviewFlowRow(
        items = previewOudsCardRowNames,
        maxItemsInEachRow = 3
    ) { item ->
        val style = when (item) {
            OudsCardStyle.Filled::class.simpleName -> OudsCardStyle.Filled(divider = true)
            OudsCardStyle.Outlined::class.simpleName -> OudsCardStyle.Outlined
            OudsCardStyle.Elevated::class.simpleName -> OudsCardStyle.Elevated()
            else -> error("Unknown item $item.")
        }
        OudsCard(
            modifier = Modifier.width(360.dp),
            style = style,
        ) {
            PreviewCardContent()
        }
    }
}

@Composable
private fun PreviewCardContent() {
    Column(modifier = Modifier.padding(all = OudsTheme.spaces.fixed.medium), verticalArrangement = Arrangement.spacedBy(OudsTheme.spaces.fixed.medium)) {
        OudsHeadingText(text = "Before activating your eSIM")
        OudsBodyText(text = "Make sure your device is connected to Wi-Fi and compatible with eSIM. Once activation starts, it may take a few minutes to complete.")
        OudsButton(label = "Activate eSIM", appearance = OudsButtonAppearance.Strong, onClick = {})
    }
}

private val previewOudsCardRowNames = listOf(
    OudsCardStyle.Filled::class,
    OudsCardStyle.Outlined::class,
    OudsCardStyle.Elevated::class,
).map { it.simpleName.orEmpty() }

internal class OudsCardWithRoundedCornersPreviewParameterProvider : BasicPreviewParameterProvider<Boolean>(false, true)

@Suppress("PreviewShouldNotBeCalledRecursively")
@Preview(
    name = "Light",
    heightDp = OudsPreviewableComponent.Card.DisabledWithComponents.PreviewHeightDp,
    device = OudsPreviewDevice
)
@Preview(
    name = "Dark",
    uiMode = UI_MODE_NIGHT_YES or UI_MODE_TYPE_NORMAL,
    heightDp = OudsPreviewableComponent.Card.DisabledWithComponents.PreviewHeightDp,
    device = OudsPreviewDevice
)
@Composable
private fun PreviewOudsCardDisabledWithComponents() {
    PreviewOudsCardDisabledWithComponents(theme = getPreviewTheme(), darkThemeEnabled = isSystemInDarkTheme())
}

@Composable
internal fun PreviewOudsCardDisabledWithComponents(theme: OudsThemeContract, darkThemeEnabled: Boolean) {
    OudsPreview(modifier = Modifier.padding(all = PreviewPaddingDefault), theme = theme, darkThemeEnabled = darkThemeEnabled) {
        OudsCard(
            modifier = Modifier.width(360.dp),
            enabled = false,
            style = OudsCardStyle.Filled()
        ) {
            Column(
                modifier = Modifier.padding(OudsTheme.spaces.fixed.medium),
                verticalArrangement = Arrangement.spacedBy(OudsTheme.spaces.fixed.medium)
            ) {
                OudsHeadingText(text = "Disabled Card")
                OudsBadge(count = 279)
                OudsBodyText(text = "All components below should appear disabled.")
                OudsButton(label = "Button", onClick = {})
                OudsCard(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                ) {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        OudsBodyText(text = "Card content")
                    }
                }
                OudsCheckbox(checked = false, onCheckedChange = {})
                OudsCheckboxItem(checked = true, label = "Checkbox Item", onCheckedChange = null)
                OudsFilterChip(selected = true, label = "Filter Chip", onClick = {})
                OudsInputTag(label = "Input Tag", onClick = {})
                OudsLink(label = "Link", indicator = OudsLinkIndicator.Next, onClick = {})
                OudsListItem(label = "List Item", onClick = {}, edgeToEdge = false)
                OudsPasswordInput(state = rememberOudsPasswordInputState("password"), label = "Password Input")
                OudsRadioButton(selected = false, onClick = {})
                OudsRadioButtonItem(selected = true, label = "Radio Button Item", onClick = null)
                OudsSwitch(checked = false, onCheckedChange = {})
                OudsSwitchItem(checked = true, label = "Switch Item", onCheckedChange = null)
                OudsTag(label = "Tag")
                OudsTextArea(textFieldState = rememberTextFieldState("Text area content"), label = "Text Area")
                OudsTextInput(textFieldState = rememberTextFieldState("Text input value"), label = "Text Input")
            }
        }
    }
}