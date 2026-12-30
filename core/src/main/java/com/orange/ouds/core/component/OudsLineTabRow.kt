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
import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.PrimaryScrollableTabRow
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.orange.ouds.core.component.common.OudsComponentState
import com.orange.ouds.core.theme.LocalSkeleton
import com.orange.ouds.core.theme.OudsTheme
import com.orange.ouds.core.utilities.OudsPreview
import com.orange.ouds.core.utilities.OudsPreviewDevice
import com.orange.ouds.core.utilities.OudsPreviewLightDark
import com.orange.ouds.core.utilities.OudsPreviewableComponent
import com.orange.ouds.core.utilities.PreviewEnumEntries
import com.orange.ouds.core.utilities.getPreviewEnumEntry
import com.orange.ouds.core.utilities.getPreviewTheme
import com.orange.ouds.foundation.RestrictedOudsApi
import com.orange.ouds.foundation.extensions.orElse
import com.orange.ouds.foundation.utilities.BasicPreviewParameterProvider
import com.orange.ouds.theme.OudsThemeContract

//TODO
// - Add an OudsPrimaryTabRow alias
// - Add an OudsPrimaryScrollableTabRow alias

/**
 * Line tabs is a UI element with an underline style that lets users switch between related views or sections within a page, product, or app.
 * Line tabs can also be used within a page or a defined content area. Their underlined style integrates the tabs into the page or content structure more
 * subtly, without enclosing them in a container.
 *
 * This version corresponds to the **justified** distribution mentioned in Figma. See [OudsLineScrollableTabRow] for a start aligned distribution.
 *
 * An [OudsLineTabRow] contains a row of [OudsLineTab]s, and displays an indicator underneath the currently selected tab. The visible tabs share the width
 * of the row equally, and the content of each tab is centered.
 * See [OudsLineScrollableTabRow] if the tabs can exceed the width of the row and need horizontal scroll.
 *
 * > Design guidelines: [unified-design-system.orange.com](https://r.orange.fr/r/S-ouds-doc-line-tabs)
 *
 * > Design name: Line Tabs
 *
 * > Design version: 0.1
 *
 * @param selectedTabIndex The index of the currently selected tab.
 * @param tabs List of [OudsLineTab] to display in the tab row. It is strongly recommended not to use different tab layout within the same tab row.
 * @param modifier [Modifier] applied to the tab row.
 * @param divider Whether to display a divider below the tab row. Defaults to `true`.
 * @param enabled Whether the row is enabled. When false, all tabs are displayed as disabled; otherwise, each tab retains its own enabled state.
 * @param edgeToEdge Controls how the tab row aligns with the page grid or its surrounding container.
 *   When `true`, the tab row component must span the full width of the frame. The first tab is automatically aligned with the left grid margin, ensuring
 *   consistency with the page layout.
 *   When `false`, the tab row is no longer required to span the full width of the frame. It can be freely positioned within a frame or a restricted-width
 *   container, independently of the page grid margins.
 *   Defaults to `true`.
 * @param skeleton A placeholder state of the component used when the content is not yet available (while loading). The component shows the correct visual
 *   structure but with placeholder elements (grey or shimmering blocks) instead of actual content.
 *   Can be set directly or inherited from [OudsSkeletonProvider]. See [OudsSkeleton] class documentation for all approaches.
 */
@Composable
fun OudsLineTabRow(
    selectedTabIndex: Int,
    tabs: List<OudsLineTab>,
    modifier: Modifier = Modifier,
    divider: Boolean = true,
    enabled: Boolean = true,
    edgeToEdge: Boolean = false,
    skeleton: OudsSkeleton? = LocalSkeleton.current
) {
    val state = getTabRowState(enabled = enabled, skeleton = skeleton)
    val gridMargin = OudsTheme.grids.margin

    SkeletonLayout(
        modifier = modifier,
        componentState = state,
        state = skeleton?.state,
        securityMargin = false,
    ) { contentModifier ->
        Box(modifier = contentModifier, contentAlignment = Alignment.BottomStart) {
            PrimaryTabRow(
                selectedTabIndex = selectedTabIndex,
                modifier = Modifier.padding(horizontal = if (edgeToEdge) 0.dp else gridMargin),
                indicator = {},
                divider = {}, // Divider is managed in tabs to avoid to display it behind the indicator which is not always opaque
            ) {
                tabs.forEachIndexed { index, tab ->
                    tab.Content(
                        modifier = Modifier
                            .padding(horizontal = if (tab.selected && divider) OudsTheme.components.lineTabs.space.columnGap.tabsContainerJustified else 0.dp)
                            .width(IntrinsicSize.Max),
                        extraParameters = OudsLineTab.ExtraParameters(
                            rowEnabled = state != OudsTabRowState.Disabled,
                            divider = divider
                        )
                    )
                }
            }
            if (divider && !edgeToEdge) {
                Row(modifier = Modifier.fillMaxWidth()) {
                    TabRowDivider(enabled = enabled, width = gridMargin)
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f)
                    )
                    TabRowDivider(enabled = enabled, width = gridMargin)
                }
            }
        }
    }
}

/**
 * Line tabs is a UI element with an underline style that lets users switch between related views or sections within a page, product, or app.
 * Line tabs can also be used within a page or a defined content area. Their underlined style integrates the tabs into the page or content structure more
 * subtly, without enclosing them in a container.
 *
 * This version corresponds to the **start aligned** distribution mentioned in Figma. See [OudsLineTabRow] for a justified distribution.
 *
 * An [OudsLineScrollableTabRow] contains a row of [OudsLineTab]s, and displays an indicator underneath the currently selected tab.
 * It places its tabs offset from the starting edge, and allows scrolling to tabs that are placed off-screen.
 * For a fixed line tab row that does not allow scrolling, and evenly places its tabs, see [OudsLineTabRow].
 *
 * > Design guidelines: [unified-design-system.orange.com](https://r.orange.fr/r/S-ouds-doc-line-tabs)
 *
 * > Design name: Line Tabs
 *
 * > Design version: 0.1
 *
 * @param selectedTabIndex The index of the currently selected tab.
 * @param tabs List of [OudsLineTab] to display in the tab row. It is strongly recommended not to use different tab layout within the same tab row.
 * @param modifier [Modifier] applied to the tab row.
 * @param scrollState The [ScrollState] of this tab row.
 * @param divider Whether to display a divider below the tab row. Defaults to `true`.
 * @param enabled Whether the row is enabled. When false, all tabs are displayed as disabled; otherwise, each tab retains its own enabled state.
 * @param edgeToEdge Controls how the tab row aligns with the page grid or its surrounding container.
 *    When `true`, the tab row component must span the full width of the frame. The first tab is automatically aligned with the left grid margin, ensuring
 *    consistency with the page layout.
 *    When `false`, the tab row is no longer required to span the full width of the frame. It can be freely positioned within a frame or a restricted-width
 *    container, independently of the page grid margins.
 *    Defaults to `true`.
 * @param skeleton A placeholder state of the component used when the content is not yet available (while loading). The component shows the correct visual
 *   structure but with placeholder elements (grey or shimmering blocks) instead of actual content.
 *   Can be set directly or inherited from [OudsSkeletonProvider]. See [OudsSkeleton] class documentation for all approaches.
 */
@Composable
fun OudsLineScrollableTabRow(
    selectedTabIndex: Int,
    tabs: List<OudsLineTab>,
    modifier: Modifier = Modifier,
    scrollState: ScrollState = rememberScrollState(),
    divider: Boolean = true,
    enabled: Boolean = true,
    edgeToEdge: Boolean = false,
    skeleton: OudsSkeleton? = LocalSkeleton.current
) {
    val state = getTabRowState(enabled = enabled, skeleton = skeleton)
    val gridMargin = OudsTheme.grids.margin

    SkeletonLayout(
        modifier = modifier,
        componentState = state,
        state = skeleton?.state,
        securityMargin = false,
    ) { contentModifier ->
        PrimaryScrollableTabRow(
            selectedTabIndex = selectedTabIndex,
            modifier = contentModifier,
            scrollState = scrollState,
            edgePadding = if (!edgeToEdge && !divider) gridMargin else 0.dp,
            indicator = {},
            divider = {},
            minTabWidth = OudsTheme.sizes.minInteractiveAreaDefault
        ) {
            val showEdgeDividers = divider && !edgeToEdge
            tabs.forEachIndexed { index, tab ->
                Row(verticalAlignment = Alignment.Bottom) {
                    if (index == 0 && showEdgeDividers) {
                        TabRowDivider(enabled = enabled, width = gridMargin)
                    }
                    tab.Content(
                        extraParameters = OudsLineTab.ExtraParameters(
                            rowEnabled = state != OudsTabRowState.Disabled,
                            divider = divider
                        )
                    )
                    if (index < tabs.lastIndex) {
                        val spaceBetweenTabs = OudsTheme.components.lineTabs.space.columnGap.tabsContainerLeftAlignedMobile // TODO: tablet
                        if (divider) {
                            TabRowDivider(enabled = enabled, width = spaceBetweenTabs)
                        } else {
                            Spacer(modifier = Modifier.width(spaceBetweenTabs))
                        }
                    }
                    if (index == tabs.lastIndex && showEdgeDividers) {
                        TabRowDivider(enabled = enabled, width = gridMargin)
                    }
                }
            }
        }
    }
}

@Composable
private fun TabRowDivider(enabled: Boolean, width: Dp) {
    with(OudsTheme.colorScheme) {
        HorizontalDivider(
            modifier = Modifier.width(width),
            color = if (enabled) border.default else action.disabled,
            thickness = 1.dp
        )
    }
}

@Composable
private fun getTabRowState(enabled: Boolean, skeleton: OudsSkeleton?): OudsTabRowState {
    return getPreviewEnumEntry<OudsTabRowState>().orElse {
        when {
            skeleton != null -> OudsTabRowState.Skeleton
            !enabled -> OudsTabRowState.Disabled
            else -> OudsTabRowState.Enabled
        }
    }
}

private enum class OudsTabRowState : OudsComponentState {
    Enabled, Disabled, Skeleton
}

@Preview(name = "Light", widthDp = OudsPreviewableComponent.LineTabRow.PreviewWidthDp, device = OudsPreviewDevice)
@Preview(
    name = "Dark",
    uiMode = UI_MODE_NIGHT_YES or UI_MODE_TYPE_NORMAL,
    widthDp = OudsPreviewableComponent.LineTabRow.PreviewWidthDp,
    device = OudsPreviewDevice
)
@Composable
@Suppress("PreviewShouldNotBeCalledRecursively")
private fun PreviewOudsLineTabRow(@PreviewParameter(OudsLineTabRowPreviewParameterProvider::class) parameter: OudsLineTabRowPreviewParameter) {
    PreviewOudsLineTabRow(
        theme = getPreviewTheme(),
        darkThemeEnabled = isSystemInDarkTheme(),
        parameter = parameter
    )
}

@Composable
internal fun PreviewOudsLineTabRow(
    theme: OudsThemeContract,
    darkThemeEnabled: Boolean,
    parameter: OudsLineTabRowPreviewParameter
) = OudsPreview(theme = theme, darkThemeEnabled = darkThemeEnabled) {
    with(parameter) {
        PreviewEnumEntries<OudsTabRowState>(maxEnumEntriesInEachRow = 1) {
            OudsLineTabRow(
                selectedTabIndex = 0,
                tabs = getPreviewLineTabs(iconPosition),
                divider = divider,
                enabled = enabled
            )
        }
    }
}

@OudsPreview
@Composable
@Suppress("PreviewShouldNotBeCalledRecursively")
private fun PreviewOudsLineTabRowEdgeToEdge() = PreviewOudsLineTabRowEdgeToEdge(theme = getPreviewTheme())

@Composable
internal fun PreviewOudsLineTabRowEdgeToEdge(theme: OudsThemeContract) = OudsPreview(theme = theme) {
    OudsLineTabRow(
        selectedTabIndex = 0,
        tabs = getPreviewLineTabs(OudsTabIconPosition.Top),
        edgeToEdge = true
    )
}

@OudsPreviewLightDark
@Composable
@Suppress("PreviewShouldNotBeCalledRecursively")
private fun PreviewOudsLineScrollableTabRow(@PreviewParameter(OudsLineTabRowPreviewParameterProvider::class) parameter: OudsLineTabRowPreviewParameter) {
    PreviewOudsLineScrollableTabRow(
        theme = getPreviewTheme(),
        darkThemeEnabled = isSystemInDarkTheme(),
        parameter = parameter
    )
}

@Composable
internal fun PreviewOudsLineScrollableTabRow(
    theme: OudsThemeContract,
    darkThemeEnabled: Boolean,
    parameter: OudsLineTabRowPreviewParameter
) = OudsPreview(theme = theme, darkThemeEnabled = darkThemeEnabled) {
    with(parameter) {
        PreviewEnumEntries<OudsTabRowState>(maxEnumEntriesInEachRow = 1) {
            OudsLineScrollableTabRow(
                selectedTabIndex = 0,
                tabs = getPreviewLineTabs(iconPosition),
                divider = divider,
                enabled = enabled
            )
        }
    }
}

@OudsPreview
@Composable
@Suppress("PreviewShouldNotBeCalledRecursively")
private fun PreviewOudsLineScrollableTabRowEdgeToEdge() = PreviewOudsLineScrollableTabRowEdgeToEdge(theme = getPreviewTheme())

@Composable
internal fun PreviewOudsLineScrollableTabRowEdgeToEdge(theme: OudsThemeContract) = OudsPreview(theme = theme) {
    OudsLineScrollableTabRow(
        selectedTabIndex = 0,
        tabs = getPreviewLineTabs(OudsTabIconPosition.Start),
        divider = true,
        edgeToEdge = true
    )
}

private fun getPreviewLineTabs(iconPosition: OudsTabIconPosition?): List<OudsLineTab> {
    val icon = when (iconPosition) {
        OudsTabIconPosition.Top -> previewOudsTabIconTop
        OudsTabIconPosition.Start -> previewOudsTabIconStart
        else -> null
    }
    return List(3) { index ->
        val label = "Label"
        val selected = index == 0
        icon?.let {
            OudsLineTab(
                selected = selected,
                label = label,
                description = if (iconPosition == OudsTabIconPosition.Top) "Description" else null,
                icon = icon,
                onClick = {}
            )
        }.orElse {
            OudsLineTab(
                selected = selected,
                label = label,
                onClick = {}
            )
        }
    }
}

internal data class OudsLineTabRowPreviewParameter(
    val iconPosition: OudsTabIconPosition? = null,
    val divider: Boolean = true,
    val enabled: Boolean = true,
)

internal class OudsLineTabRowPreviewParameterProvider :
    BasicPreviewParameterProvider<OudsLineTabRowPreviewParameter>(*lineTabRowPreviewParameterValues)

private val lineTabRowPreviewParameterValues = arrayOf(
    OudsLineTabRowPreviewParameter(divider = false),
    OudsLineTabRowPreviewParameter(iconPosition = OudsTabIconPosition.Top, divider = false),
    OudsLineTabRowPreviewParameter(iconPosition = OudsTabIconPosition.Start, divider = true),
    OudsLineTabRowPreviewParameter(iconPosition = OudsTabIconPosition.Top, divider = true, enabled = false)
)