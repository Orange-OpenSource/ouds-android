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

package com.orange.ouds.app.ui.components.tabs

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.PreviewLightDark
import com.orange.ouds.app.R
import com.orange.ouds.app.ui.components.Variant
import com.orange.ouds.app.ui.components.enabledArgument
import com.orange.ouds.app.ui.components.onClickArgument
import com.orange.ouds.app.ui.components.painterArgument
import com.orange.ouds.app.ui.components.skeletonArgument
import com.orange.ouds.app.ui.components.tintedArgument
import com.orange.ouds.app.ui.utilities.Code
import com.orange.ouds.app.ui.utilities.FunctionCall
import com.orange.ouds.app.ui.utilities.LocalThemeDrawableResources
import com.orange.ouds.app.ui.utilities.ThemeDrawableResources
import com.orange.ouds.app.ui.utilities.composable.AppPreview
import com.orange.ouds.app.ui.utilities.composable.CustomizationDropdownMenu
import com.orange.ouds.app.ui.utilities.composable.CustomizationDropdownMenuItem
import com.orange.ouds.app.ui.utilities.composable.CustomizationFilterChip
import com.orange.ouds.app.ui.utilities.composable.CustomizationFilterChips
import com.orange.ouds.app.ui.utilities.composable.CustomizationSwitchItem
import com.orange.ouds.app.ui.utilities.composable.DemoScreen
import com.orange.ouds.app.ui.utilities.rememberUntintedIconPainter
import com.orange.ouds.core.component.OudsLineTab
import com.orange.ouds.core.component.OudsLineTabRow
import com.orange.ouds.core.component.OudsSkeleton
import com.orange.ouds.core.component.OudsTabIcon
import com.orange.ouds.core.component.OudsTabIconPosition
import com.orange.ouds.core.component.rememberOudsSkeletonState
import com.orange.ouds.foundation.InternalOudsApi
import com.orange.ouds.foundation.extensions.toSentenceCase
import com.orange.ouds.theme.OudsVersion

@OptIn(InternalOudsApi::class)
@Composable
fun LineTabRowDemoScreen() {
    val state = rememberLineTabRowDemoState()
    val themeDrawableResources = LocalThemeDrawableResources.current
    DemoScreen(
        description = stringResource(id = Variant.LineTabRow.descriptionRes),
        bottomSheetContent = {
            LineTabRowDemoBottomSheetContent(
                state = state,
                tabCountValues = LineTabRowDemoState.tabCountValuesLineTabRow
            )
        },
        codeSnippet = { lineTabRowDemoCodeSnippet(state = state, themeDrawableResources = themeDrawableResources) },
        demoContent = { LineTabRowDemoContent(state = state) },
        version = OudsVersion.Component.LineTabs
    )
}

@Composable
internal fun LineTabRowDemoBottomSheetContent(
    state: LineTabRowDemoState,
    tabCountValues: List<Int> = LineTabRowDemoState.tabCountValues
) {
    LineTabRowTabCountCustomization(state = state, tabCountValues = tabCountValues)
    LineTabRowLayoutCustomization(state = state)
    LineTabRowDividerCustomization(state = state)
    LineTabRowEnabledCustomization(state = state)
    LineTabRowBoldLabelCustomization(state = state)
    LineTabRowEdgeToEdgeCustomization(state = state)
    LineTabRowIconCustomization(state = state)
    LineTabRowSkeletonCustomization(state = state)
}

@Composable
private fun LineTabRowTabCountCustomization(state: LineTabRowDemoState, tabCountValues: List<Int>) {
    with(state) {
        CustomizationFilterChips(
            applyTopPadding = false,
            label = stringResource(R.string.app_components_tabs_tabCount_tech),
            chipLabels = tabCountValues.map { it.toString() },
            selectedChipIndex = tabCountValues.indexOf(tabCount),
            onSelectionChange = { index ->
                tabCount = tabCountValues[index]
                if (selectedTabIndex >= tabCount) {
                    selectedTabIndex = tabCount - 1
                }
            }
        )
    }
}

@Composable
private fun LineTabRowLayoutCustomization(state: LineTabRowDemoState) {
    with(state) {
        val layoutItems = LineTabRowDemoState.TabLayout.entries.map { tabLayout ->
            CustomizationDropdownMenuItem(label = getLayoutLabel(tabLayout))
        }
        CustomizationDropdownMenu(
            applyTopPadding = true,
            label = stringResource(id = R.string.app_components_tabs_tabLayout_tech),
            items = layoutItems,
            selectedItemIndex = LineTabRowDemoState.TabLayout.entries.indexOf(layout),
            onSelectionChange = { layout = LineTabRowDemoState.TabLayout.entries[it] }
        )
    }
}

@Composable
private fun getLayoutLabel(layout: LineTabRowDemoState.TabLayout): String {
    return when (layout) {
        LineTabRowDemoState.TabLayout.TextOnly -> stringResource(R.string.app_components_common_textOnlyLayout_tech)
        LineTabRowDemoState.TabLayout.IconOnly -> stringResource(R.string.app_components_common_iconOnlyLayout_tech)
        LineTabRowDemoState.TabLayout.TextAndIconTop -> "${stringResource(R.string.app_components_common_textAndIconLayout_tech)} (${OudsTabIconPosition.Top.name.toSentenceCase()})"
        LineTabRowDemoState.TabLayout.TextAndIconStart -> "${stringResource(R.string.app_components_common_textAndIconLayout_tech)} (${OudsTabIconPosition.Start.name.toSentenceCase()})"
    }
}

@Composable
private fun LineTabRowDividerCustomization(state: LineTabRowDemoState) {
    with(state) {
        CustomizationSwitchItem(
            label = stringResource(R.string.app_components_common_divider_tech),
            checked = divider,
            onCheckedChange = { divider = it }
        )
    }
}

@Composable
private fun LineTabRowEnabledCustomization(state: LineTabRowDemoState) {
    with(state) {
        CustomizationSwitchItem(
            label = stringResource(R.string.app_common_enabled_tech),
            checked = enabled,
            onCheckedChange = { enabled = it }
        )
    }
}

@Composable
private fun LineTabRowBoldLabelCustomization(state: LineTabRowDemoState) {
    with(state) {
        CustomizationSwitchItem(
            label = stringResource(R.string.app_components_common_boldLabel_tech),
            checked = boldLabel,
            onCheckedChange = { boldLabel = it },
            enabled = hasLabel
        )
    }
}

@Composable
private fun LineTabRowEdgeToEdgeCustomization(state: LineTabRowDemoState) {
    with(state) {
        CustomizationSwitchItem(
            label = stringResource(R.string.app_components_common_edgeToEdge_tech),
            checked = edgeToEdge,
            onCheckedChange = { edgeToEdge = it }
        )
    }
}

@Composable
private fun LineTabRowIconCustomization(state: LineTabRowDemoState) {
    with(state) {
        CustomizationFilterChips(
            applyTopPadding = true,
            label = stringResource(R.string.app_components_common_icon_tech),
            chips = LineTabRowDemoState.Icon.entries.map { CustomizationFilterChip(it.name.toSentenceCase(), iconEnabled) },
            selectedChipIndex = LineTabRowDemoState.Icon.entries.indexOf(icon),
            onSelectionChange = { index -> icon = LineTabRowDemoState.Icon.entries[index] }
        )
    }
}

@Composable
private fun LineTabRowSkeletonCustomization(state: LineTabRowDemoState) {
    with(state) {
        CustomizationSwitchItem(
            label = stringResource(R.string.app_components_common_skeleton_tech),
            checked = skeleton,
            onCheckedChange = { skeleton = it }
        )
    }
}

@Composable
private fun LineTabRowDemoContent(state: LineTabRowDemoState) {
    with(state) {
        val tabs = buildTabs(state)
        val tabRowSkeleton = if (skeleton) OudsSkeleton(rememberOudsSkeletonState()) else null

        OudsLineTabRow(
            selectedTabIndex = selectedTabIndex,
            tabs = tabs,
            divider = divider,
            enabled = enabled,
            edgeToEdge = edgeToEdge,
            skeleton = tabRowSkeleton
        )
    }
}

@Composable
internal fun buildTabs(state: LineTabRowDemoState): List<OudsLineTab> {
    with(state) {
        val themeDrawableResources = LocalThemeDrawableResources.current
        return List(tabCount) { index ->
            val selected = index == selectedTabIndex
            val label = stringResource(R.string.app_components_tabs_tab_label, index + 1)
            val icon = OudsTabIcon(
                painter = when (icon) {
                    LineTabRowDemoState.Icon.Tinted -> painterResource(themeDrawableResources.tipsAndTricks)
                    LineTabRowDemoState.Icon.Untinted -> rememberUntintedIconPainter()
                },
                contentDescription = if (layout == LineTabRowDemoState.TabLayout.IconOnly) label else "",
                position = when (layout) {
                    LineTabRowDemoState.TabLayout.TextAndIconStart -> OudsTabIconPosition.Start
                    else -> OudsTabIconPosition.Top
                },
                tinted = icon == LineTabRowDemoState.Icon.Tinted
            )

            when (layout) {
                LineTabRowDemoState.TabLayout.TextOnly -> OudsLineTab(
                    selected = selected,
                    label = label,
                    onClick = { selectedTabIndex = index },
                    enabled = enabled,
                    boldLabel = boldLabel
                )
                LineTabRowDemoState.TabLayout.IconOnly -> OudsLineTab(
                    selected = selected,
                    icon = icon,
                    onClick = { selectedTabIndex = index },
                    enabled = enabled
                )
                LineTabRowDemoState.TabLayout.TextAndIconTop,
                LineTabRowDemoState.TabLayout.TextAndIconStart -> OudsLineTab(
                    selected = selected,
                    label = label,
                    icon = icon,
                    onClick = { selectedTabIndex = index },
                    enabled = enabled,
                    boldLabel = boldLabel
                )
            }
        }
    }
}

private fun Code.Builder.lineTabRowDemoCodeSnippet(state: LineTabRowDemoState, themeDrawableResources: ThemeDrawableResources) {
    functionCall("OudsLineTabRow") {
        lineTabRowCodeSnippetArguments(state, themeDrawableResources)
    }
}

internal fun FunctionCall.Builder.lineTabRowCodeSnippetArguments(state: LineTabRowDemoState, themeDrawableResources: ThemeDrawableResources) {
    with(state) {
        typedArgument("selectedTabIndex", selectedTabIndex)
        functionCallArgument("tabs", "listOf") {
            for (i in 0 until tabCount) {
                val label = "Tab ${i + 1}"
                functionCallArgument(null, "OudsLineTab") {
                    typedArgument("selected", i == selectedTabIndex)
                    if (layout != LineTabRowDemoState.TabLayout.IconOnly) {
                        typedArgument("label", label)
                        if (!boldLabel) typedArgument("boldLabel", false)
                    }
                    if (layout != LineTabRowDemoState.TabLayout.TextOnly) {
                        functionCallArgument("icon", "OudsTabIcon") {
                            painterArgument(if (icon == LineTabRowDemoState.Icon.Tinted) themeDrawableResources.tipsAndTricks else R.drawable.ic_untinted_square)
                            typedArgument("contentDescription", if (layout == LineTabRowDemoState.TabLayout.IconOnly) label else "")
                            if (layout == LineTabRowDemoState.TabLayout.TextAndIconStart) {
                                rawArgument("position", "OudsTabIconPosition.Start")
                            }
                            tintedArgument(icon == LineTabRowDemoState.Icon.Tinted)
                        }
                    }
                    onClickArgument { }
                }
            }
        }
        if (!divider) typedArgument("divider", false)
        if (!enabled) enabledArgument(false)
        if (edgeToEdge) typedArgument("edgeToEdge", true)
        if (skeleton) skeletonArgument()
    }
}

@PreviewLightDark
@Composable
private fun PreviewLineTabRowDemoScreen() = AppPreview {
    LineTabRowDemoScreen()
}
