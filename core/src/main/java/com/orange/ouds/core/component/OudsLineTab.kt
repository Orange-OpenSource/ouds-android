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
import androidx.compose.foundation.interaction.Interaction
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.sizeIn
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.drawOutline
import androidx.compose.ui.graphics.drawscope.translate
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.unit.dp
import com.orange.ouds.core.component.common.OudsComponentState
import com.orange.ouds.core.component.content.OudsComponentContent
import com.orange.ouds.core.component.content.OudsComponentIcon
import com.orange.ouds.core.extensions.InteractionState
import com.orange.ouds.core.extensions.collectInteractionStateAsState
import com.orange.ouds.core.theme.OudsTheme
import com.orange.ouds.core.utilities.OudsPreview
import com.orange.ouds.core.utilities.OudsPreviewDevice
import com.orange.ouds.core.utilities.OudsPreviewableComponent
import com.orange.ouds.core.utilities.PreviewEnumEntries
import com.orange.ouds.core.utilities.getPreviewEnumEntry
import com.orange.ouds.core.utilities.getPreviewTheme
import com.orange.ouds.core.utilities.rememberRainbowHeartPainter
import com.orange.ouds.foundation.RestrictedOudsApi
import com.orange.ouds.foundation.extensions.orElse
import com.orange.ouds.foundation.utilities.BasicPreviewParameterProvider
import com.orange.ouds.theme.OudsThemeContract

/**
 * An OUDS line tab, used in an [OudsLineTabRow].
 */
class OudsLineTab private constructor(
    val selected: Boolean,
    val onClick: () -> Unit,
    val modifier: Modifier,
    val enabled: Boolean,
    val label: String?,
    val description: String?,
    val icon: OudsTabIcon?,
    val boldLabel: Boolean,
    val interactionSource: MutableInteractionSource?
) : OudsComponentContent<OudsLineTab.ExtraParameters>(ExtraParameters::class.java) {

    /**
     * Extra parameters for [OudsLineTab].
     */
    class ExtraParameters internal constructor(
        internal val rowEnabled: Boolean,
        internal val divider: Boolean
    ) : OudsComponentContent.ExtraParameters()

    /**
     * Creates an instance of [OudsLineTab] with an **asset only** layout.
     * Each tab displays an asset without a label. Use Asset that users recognise without a label.
     *
     * @param selected Whether this tab is selected or not.
     * @param icon The [OudsTabIcon] to display in the tab.
     * @param onClick The callback to be invoked when this tab is clicked.
     * @param modifier The [Modifier] to be applied to this tab.
     * @param enabled Whether this tab is enabled or not.
     * @param interactionSource an optional hoisted [MutableInteractionSource] for observing and
     *   emitting [Interaction]s for this tab. You can use this to change the tab's appearance or
     *   preview the tab in different states. Note that if `null` is provided, interactions will still
     *   happen internally.
     */
    constructor(
        selected: Boolean,
        icon: OudsTabIcon,
        onClick: () -> Unit,
        modifier: Modifier = Modifier,
        enabled: Boolean = true,
        interactionSource: MutableInteractionSource? = null
    ) : this(selected, onClick, modifier, enabled, null, null, icon, Defaults.BoldLabel, interactionSource)

    /**
     * Creates an instance of [OudsLineTab] with an **text only** layout.
     * Each tab displays its label and an optional description, without an asset.
     *
     * @param selected Whether this tab is selected or not.
     * @param label The label displayed in the tab.
     * @param onClick The callback to be invoked when this tab is clicked.
     * @param modifier The [Modifier] to be applied to this tab.
     * @param enabled Whether this tab is enabled or not.
     * @param description The description displayed below the label, providing further context about the associated content.
     *   Note: Mixing tabs with and without descriptive text within the same tab row component is not allowed.
     * @param boldLabel Controls the typographic emphasis of each tab label. This allows to establish a visual hierarchy between primary and secondary
     *   navigation levels.
     *   Note: It is strongly recommended to maintain a consistent label weight across tabs within the same tab row component.
     * @param interactionSource an optional hoisted [MutableInteractionSource] for observing and
     *   emitting [Interaction]s for this tab. You can use this to change the tab's appearance or
     *   preview the tab in different states. Note that if `null` is provided, interactions will still
     *   happen internally.
     */
    constructor(
        selected: Boolean,
        label: String,
        onClick: () -> Unit,
        modifier: Modifier = Modifier,
        enabled: Boolean = true,
        description: String? = null,
        boldLabel: Boolean = Defaults.BoldLabel,
        interactionSource: MutableInteractionSource? = null
    ) : this(selected, onClick, modifier, enabled, label, description, null, boldLabel, interactionSource)

    /**
     * Creates an instance of [OudsLineTab] with an **text + asset** layout.
     * Each tab displays its label and an optional description, along with an asset.
     *
     * @param selected Whether this tab is selected or not.
     * @param label The label displayed in the tab.
     * @param icon The [OudsTabIcon] to display in the tab.
     * @param onClick The callback to be invoked when this tab is clicked.
     * @param modifier The [Modifier] to be applied to this tab.
     * @param enabled Whether this tab is enabled or not.
     * @param description The description displayed below the label, providing further context about the associated content.
     *   Note: Mixing tabs with and without descriptive text within the same tab row component is not allowed.
     * @param boldLabel Controls the typographic emphasis of each tab label. This allows to establish a visual hierarchy between primary and secondary
     *   navigation levels.
     *   Note: It is strongly recommended to maintain a consistent label weight across tabs within the same tab row component.
     * @param interactionSource an optional hoisted [MutableInteractionSource] for observing and
     *   emitting [Interaction]s for this tab. You can use this to change the tab's appearance or
     *   preview the tab in different states. Note that if `null` is provided, interactions will still
     *   happen internally.
     */
    constructor(
        selected: Boolean,
        label: String,
        icon: OudsTabIcon,
        onClick: () -> Unit,
        modifier: Modifier = Modifier,
        enabled: Boolean = true,
        description: String? = null,
        boldLabel: Boolean = Defaults.BoldLabel,
        interactionSource: MutableInteractionSource? = null
    ) : this(selected, onClick, modifier, enabled, label, description, icon, boldLabel, interactionSource)

    @Composable
    override fun Content(modifier: Modifier) {
        val rowEnabled = extraParameters.rowEnabled
        val divider = extraParameters.divider
        val iconSize = OudsTheme.sizes.icon.withBody.large.sizeMedium

        @Suppress("NAME_SHADOWING") val interactionSource = interactionSource ?: remember { MutableInteractionSource() }
        val interactionState by interactionSource.collectInteractionStateAsState()
        val tabsTokens = OudsTheme.components.tabs

        val backgroundColor = rememberInteractionColor(interactionState = interactionState) { tabInteractionState ->
            val tabState = getTabState(enabled = enabled && rowEnabled, interactionState = tabInteractionState)
            backgroundColor(state = tabState, selected = selected)
        }

        val contentColor = rememberInteractionColor(interactionState = interactionState) { tabInteractionState ->
            val tabState = getTabState(enabled = enabled && rowEnabled, interactionState = tabInteractionState)
            textColor(state = tabState, selected = selected)
        }
        val descriptionColor = rememberInteractionColor(interactionState = interactionState) { tabInteractionState ->
            val tabState = getTabState(enabled = enabled && rowEnabled, interactionState = tabInteractionState)
            textColor(state = tabState, selected = selected, description = true)
        }

        val indicatorColor = rememberInteractionColor(interactionState = interactionState) { tabInteractionState ->
            val tabState = getTabState(enabled = enabled && rowEnabled, interactionState = tabInteractionState)
            indicatorColor(state = tabState, selected = selected)
        }

        with(OudsTheme.components.lineTabs) {
            val tabShape = RoundedCornerShape(
                topStart = border.radius.topTab,
                topEnd = border.radius.topTab,
                bottomStart = border.radius.bottomTab,
                bottomEnd = border.radius.bottomTab
            )
            val indicatorShape = RoundedCornerShape(
                topStart = border.radius.topCurrentIndicator,
                topEnd = border.radius.topCurrentIndicator,
                bottomStart = border.radius.bottomCurrentIndicator,
                bottomEnd = border.radius.bottomCurrentIndicator
            )
            val indicatorHeight = size.height.currentIndicator
            val dividerColor = if (enabled && rowEnabled) OudsTheme.colorScheme.border.default else OudsTheme.colorScheme.action.disabled

            Column(
                modifier = modifier
                    .widthIn(min = OudsTheme.sizes.minInteractiveAreaDefault)
                    .drawWithContent {
                        drawContent()
                        val indicatorHeightPx = indicatorHeight.toPx()
                        val indicatorOutline = indicatorShape.createOutline(
                            size = Size(width = size.width, height = indicatorHeightPx),
                            layoutDirection = layoutDirection,
                            density = this
                        )
                        val dividerThickness = 1.dp.roundToPx().toFloat()
                        val dividerY = size.height - dividerThickness / 2

                        translate(top = size.height - indicatorHeightPx) {
                            drawOutline(indicatorOutline, indicatorColor.value)
                        }
                        if (divider && indicatorColor.value == Color.Transparent) {
                            drawLine(
                                color = dividerColor,
                                start = androidx.compose.ui.geometry.Offset(0f, dividerY),
                                end = androidx.compose.ui.geometry.Offset(size.width, dividerY),
                                strokeWidth = dividerThickness
                            )
                        }
                    }
                    .selectable(
                        selected = selected,
                        interactionSource = interactionSource,
                        indication = interactionValuesIndication(backgroundColor, contentColor, descriptionColor, indicatorColor),
                        enabled = enabled && rowEnabled,
                        onClick = onClick
                    ),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                val tabIconExtraParameters = OudsTabIcon.ExtraParameters(tint = contentColor.value)

                // Content
                if (icon != null && label != null) {
                    when (icon.position) {
                        OudsTabIconPosition.Top -> {
                            Column(
                                modifier = Modifier
                                    .sizeIn(minWidth = OudsTheme.sizes.minInteractiveAreaDefault, minHeight = OudsTheme.sizes.minInteractiveAreaDefault)
                                    .fillMaxWidth()
                                    .background(color = backgroundColor.value, shape = tabShape)
                                    .padding(
                                        horizontal = space.paddingInline.tabVerticalMobile,
                                        vertical = space.paddingBlock.tab
                                    ), // TODO: Manage tablet values
                                verticalArrangement = Arrangement.spacedBy(tabsTokens.space.rowGap.icon),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                icon.Content(modifier = Modifier.size(iconSize), extraParameters = tabIconExtraParameters)
                                Texts(label = label, description = description, labelColor = contentColor.value, descriptionColor = descriptionColor.value)
                            }
                        }
                        OudsTabIconPosition.Start -> {
                            Box(
                                modifier = Modifier
                                    .sizeIn(minWidth = OudsTheme.sizes.minInteractiveAreaDefault, minHeight = OudsTheme.sizes.minInteractiveAreaDefault)
                                    .fillMaxWidth()
                                    .background(color = backgroundColor.value, shape = tabShape)
                                    .padding(vertical = space.paddingBlock.tab)
                                    .padding(
                                        start = space.paddingInline.tabHorizontalIconStartMobile,
                                        end = space.paddingInline.tabHorizontalMobile
                                    ), // TODO manage tablet
                                contentAlignment = Alignment.Center
                            ) {
                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(tabsTokens.space.columnGap.icon),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    icon.Content(modifier = Modifier.size(iconSize), extraParameters = tabIconExtraParameters)
                                    Column {
                                        Texts(
                                            label = label,
                                            description = description,
                                            labelColor = contentColor.value,
                                            descriptionColor = descriptionColor.value
                                        )
                                    }
                                }
                            }
                        }
                    }
                } else {
                    val scale = LocalConfiguration.current.fontScale
                    Column(
                        modifier = Modifier
                            .sizeIn(minWidth = OudsTheme.sizes.minInteractiveAreaDefault, minHeight = OudsTheme.sizes.minInteractiveAreaDefault)
                            .fillMaxWidth()
                            .background(color = backgroundColor.value, shape = tabShape)
                            .padding(
                                horizontal = if (icon != null) space.paddingInline.tabVerticalMobile else space.paddingInline.tabHorizontalMobile, // TODO: Manage tablet values
                                vertical = space.paddingBlock.tab
                            ),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        icon?.Content(
                            modifier = Modifier.size(iconSize * scale),
                            extraParameters = tabIconExtraParameters
                        )
                        label?.let {
                            Texts(label = label, description = description, labelColor = contentColor.value, descriptionColor = descriptionColor.value)
                        }
                    }
                }

                Spacer(modifier = Modifier
                    .fillMaxWidth()
                    .height(indicatorHeight)) // Reserve space for indicator
            }
        }
    }

    /**
     * Default values for [OudsLineTab].
     */
    internal object Defaults {

        /**
         * Default bold label value of an [OudsLineTab].
         */
        val BoldLabel = true
    }

    @Composable
    private fun ColumnScope.Texts(label: String, description: String?, labelColor: Color, descriptionColor: Color) {
        OudsBodyText(
            text = label,
            weight = if (boldLabel) OudsTextWeight.Strong else OudsTextWeight.Default,
            color = labelColor
        )
        description?.let {
            OudsBodyText(
                text = description,
                size = OudsBodyTextSize.Medium,
                color = descriptionColor
            )
        }
    }

    @Composable
    private fun backgroundColor(state: OudsTabState, selected: Boolean): Color {
        return with(OudsTheme.components.lineTabs) {
            when (state) {
                OudsTabState.Enabled -> if (selected) color.background.selected.enabled else Color.Transparent
                OudsTabState.Hovered -> if (selected) color.background.selected.hover else color.background.unselected.hover
                OudsTabState.Pressed -> if (selected) color.background.selected.pressed else color.background.unselected.pressed
                OudsTabState.Focused -> if (selected) color.background.selected.focus else color.background.unselected.focus
                OudsTabState.Disabled -> if (selected) color.background.selected.disabled else Color.Transparent
            }
        }
    }

    @Composable
    private fun textColor(state: OudsTabState, selected: Boolean, description: Boolean = false): Color {
        return with(OudsTheme.components.lineTabs) {
            when (state) {
                OudsTabState.Enabled -> if (selected) {
                    if (description) color.content.selected.enabledDescription else color.content.selected.enabled
                } else {
                    if (description) color.content.unselected.enabledDescription else color.content.unselected.enabled
                }
                OudsTabState.Hovered -> if (selected) color.content.selected.hover else color.content.unselected.hover
                OudsTabState.Pressed -> if (selected) color.content.selected.pressed else color.content.unselected.pressed
                OudsTabState.Focused -> if (selected) color.content.selected.focus else color.content.unselected.focus
                OudsTabState.Disabled -> OudsTheme.colorScheme.action.disabled
            }
        }
    }

    @Composable
    private fun indicatorColor(state: OudsTabState, selected: Boolean): Color {
        return with(OudsTheme.colorScheme.action) {
            if (!selected && OudsTheme.components.lineTabs.opacity.currentIndicatorUnselected == 0f) {
                Color.Transparent
            } else {
                when (state) {
                    OudsTabState.Enabled -> if (selected) this.selected else Color.Transparent
                    OudsTabState.Hovered -> hover
                    OudsTabState.Pressed -> pressed
                    OudsTabState.Focused -> focus
                    OudsTabState.Disabled -> if (selected) disabled else Color.Transparent
                }
            }
        }
    }
}

/**
 * An icon in an [OudsLineTab].
 */
class OudsTabIcon private constructor(
    graphicsObject: Any,
    val contentDescription: String,
    val position: OudsTabIconPosition,
    override val tinted: Boolean
) : OudsComponentIcon<OudsTabIcon.ExtraParameters, OudsTabIcon>(ExtraParameters::class.java, graphicsObject, contentDescription) {

    class ExtraParameters internal constructor(
        internal val tint: Color
    ) : OudsComponentContent.ExtraParameters()

    /**
     * Creates an instance of [OudsTabIcon].
     *
     * @param painter Painter of the icon.
     * @param contentDescription The content description associated with this [OudsTabIcon]. This value is ignored if the tab also contains label.
     * @param position The position of this [OudsTabIcon] in the tab. See [OudsTabIconPosition] for allowed values.
     * @param tinted Controls whether the icon should be tinted with the theme color. Defaults to `true`.
     *   When set to `false`, the icon is displayed with its original colors (e.g., for multicolor icons).
     *   Note that untinted icons must ensure sufficient contrast with the background for accessibility reasons.
     */
    constructor(
        painter: Painter,
        contentDescription: String,
        position: OudsTabIconPosition = OudsTabIconPosition.Top,
        tinted: Boolean = true
    ) : this(painter as Any, contentDescription, position, tinted)

    /**
     * Creates an instance of [OudsTabIcon].
     *
     * @param imageVector Image vector of the icon.
     * @param contentDescription The content description associated with this [OudsTabIcon]. This value is ignored if the tab also contains label.
     * @param position The position of this [OudsTabIcon] in the tab. See [OudsTabIconPosition] for allowed values.
     * @param tinted Controls whether the icon should be tinted with the theme color. Defaults to `true`.
     *   When set to `false`, the icon is displayed with its original colors (e.g., for multicolor icons).
     *   Note that untinted icons must ensure sufficient contrast with the background for accessibility reasons.
     */
    constructor(
        imageVector: ImageVector,
        contentDescription: String,
        position: OudsTabIconPosition = OudsTabIconPosition.Top,
        tinted: Boolean = true
    ) : this(imageVector as Any, contentDescription, position, tinted)

    /**
     * Creates an instance of [OudsTabIcon].
     *
     * @param bitmap Image bitmap of the icon.
     * @param contentDescription The content description associated with this [OudsTabIcon]. This value is ignored if the tab also contains label.
     * @param position The position of this [OudsTabIcon] in the tab. See [OudsTabIconPosition] for allowed values.
     * @param tinted Controls whether the icon should be tinted with the theme color. Defaults to `true`.
     *   When set to `false`, the icon is displayed with its original colors (e.g., for multicolor icons).
     *   Note that untinted icons must ensure sufficient contrast with the background for accessibility reasons.
     */
    constructor(
        bitmap: ImageBitmap,
        contentDescription: String,
        position: OudsTabIconPosition = OudsTabIconPosition.Top,
        tinted: Boolean = true
    ) : this(bitmap as Any, contentDescription, position, tinted)

    override val tint: Color?
        @Composable
        get() = extraParameters.tint
}

/**
 * The position of an [OudsTabIcon] in a tab.
 */
enum class OudsTabIconPosition {
    /**
     * The asset is displayed above the label of the tab, and the row is taller than with the other position.
     */
    Top,

    /**
     * The asset is displayed before the label of the tab.
     */
    Start
}

@Composable
private fun getTabState(interactionState: InteractionState, enabled: Boolean): OudsTabState {
    return getPreviewEnumEntry<OudsTabState>().orElse {
        when {
            !enabled -> OudsTabState.Disabled
            interactionState == InteractionState.Hovered -> OudsTabState.Hovered
            interactionState == InteractionState.Pressed -> OudsTabState.Pressed
            interactionState == InteractionState.Focused -> OudsTabState.Focused
            else -> OudsTabState.Enabled
        }
    }
}

private enum class OudsTabState : OudsComponentState {
    Enabled, Hovered, Pressed, Focused, Disabled
}

@Preview(name = "Light", widthDp = OudsPreviewableComponent.LineTab.PreviewWidthDp, device = OudsPreviewDevice)
@Preview(
    name = "Dark",
    uiMode = UI_MODE_NIGHT_YES or UI_MODE_TYPE_NORMAL,
    widthDp = OudsPreviewableComponent.LineTab.PreviewWidthDp,
    device = OudsPreviewDevice
)
@Composable
@Suppress("PreviewShouldNotBeCalledRecursively")
private fun PreviewOudsLineTab(@PreviewParameter(OudsLineTabPreviewParameterProvider::class) parameter: OudsLineTabPreviewParameter) {
    PreviewOudsLineTab(
        theme = getPreviewTheme(),
        darkThemeEnabled = isSystemInDarkTheme(),
        parameter = parameter
    )
}

@Composable
internal fun PreviewOudsLineTab(
    theme: OudsThemeContract,
    darkThemeEnabled: Boolean,
    parameter: OudsLineTabPreviewParameter
) = OudsPreview(theme = theme, darkThemeEnabled = darkThemeEnabled) {
    with(parameter) {
        Row {
            val item = when {
                label != null && icon != null -> OudsLineTab(
                    selected = selected,
                    onClick = {},
                    icon = icon,
                    label = label,
                    description = description,
                    boldLabel = boldLabel,
                    enabled = enabled
                )
                label != null -> OudsLineTab(
                    selected = selected,
                    onClick = {},
                    label = label,
                    description = description,
                    boldLabel = boldLabel,
                    enabled = enabled
                )
                icon != null -> OudsLineTab(
                    selected = selected,
                    onClick = {},
                    icon = icon,
                    enabled = enabled
                )
                else -> null
            }
            PreviewEnumEntries<OudsTabState> {
                item?.Content(modifier = Modifier.width(IntrinsicSize.Max), extraParameters = OudsLineTab.ExtraParameters(rowEnabled = true, divider = false))
            }
        }
    }
}

@OudsPreview
@Composable
@Suppress("PreviewShouldNotBeCalledRecursively")
private fun PreviewOudsLineTabWithUntintedIconAndDivider() = PreviewOudsLineTabWithUntintedIconAndDivider(getPreviewTheme())

@Composable
internal fun PreviewOudsLineTabWithUntintedIconAndDivider(theme: OudsThemeContract) = OudsPreview(theme = theme) {
    PreviewEnumEntries<OudsTabState> {
        OudsLineTab(
            selected = false,
            icon = OudsTabIcon(
                painter = rememberRainbowHeartPainter(),
                contentDescription = "",
                tinted = false
            ),
            onClick = {},
        ).Content(modifier = Modifier.width(IntrinsicSize.Max), extraParameters = OudsLineTab.ExtraParameters(rowEnabled = true, divider = true))
    }
}

internal val previewOudsTabIconStart: OudsTabIcon
    get() = OudsTabIcon(Icons.Outlined.FavoriteBorder, contentDescription = "", position = OudsTabIconPosition.Start)

internal val previewOudsTabIconTop: OudsTabIcon
    get() = OudsTabIcon(Icons.Outlined.FavoriteBorder, contentDescription = "")

internal data class OudsLineTabPreviewParameter(
    val selected: Boolean = false,
    val enabled: Boolean = true,
    val label: String? = null,
    val description: String? = null,
    val icon: OudsTabIcon? = null,
    val boldLabel: Boolean = OudsLineTab.Defaults.BoldLabel,
)

internal class OudsLineTabPreviewParameterProvider : BasicPreviewParameterProvider<OudsLineTabPreviewParameter>(*lineTabPreviewParameterValues.toTypedArray())

private val lineTabPreviewParameterValues: List<OudsLineTabPreviewParameter>
    get() {
        val label = "Label"
        val description = "Description"

        return listOf(
            OudsLineTabPreviewParameter(label = label),
            OudsLineTabPreviewParameter(selected = true, label = label, description = description, icon = previewOudsTabIconTop),
            OudsLineTabPreviewParameter(selected = true, label = label, description = description, icon = previewOudsTabIconStart),
            OudsLineTabPreviewParameter(enabled = false, label = label, icon = previewOudsTabIconTop, boldLabel = false)
        )
    }