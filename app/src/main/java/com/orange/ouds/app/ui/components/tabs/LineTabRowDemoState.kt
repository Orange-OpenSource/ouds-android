/*
 * Software Name: OUDS Android
 * SPDX-FileCopyrightText: Copyright (c) Orange SA
 * SPDX-License-Identifier: MIT
 *a
 * This software is distributed under the MIT license,
 * the text of which is available at https://opensource.org/license/MIT/
 * or see the "LICENSE" file for more details.
 *
 * Software description: Android library of reusable graphical components
 */

package com.orange.ouds.app.ui.components.tabs

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.listSaver
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue

@Composable
fun rememberLineTabRowDemoState(
    tabCount: Int = LineTabRowDemoState.DefaultTabCount,
    selectedTabIndex: Int = 0,
    divider: Boolean = true,
    enabled: Boolean = true,
    layout: LineTabRowDemoState.TabLayout = LineTabRowDemoState.TabLayout.TextOnly,
    boldLabel: Boolean = true,
    edgeToEdge: Boolean = false,
    icon: LineTabRowDemoState.Icon = LineTabRowDemoState.Icon.Tinted,
    skeleton: Boolean = false
) = rememberSaveable(
    tabCount,
    selectedTabIndex,
    divider,
    enabled,
    layout,
    boldLabel,
    edgeToEdge,
    icon,
    skeleton,
    saver = LineTabRowDemoState.Saver
) {
    LineTabRowDemoState(
        tabCount,
        selectedTabIndex,
        divider,
        enabled,
        layout,
        boldLabel,
        edgeToEdge,
        icon,
        skeleton
    )
}

class LineTabRowDemoState(
    tabCount: Int,
    selectedTabIndex: Int,
    divider: Boolean,
    enabled: Boolean,
    layout: TabLayout,
    boldLabel: Boolean,
    edgeToEdge: Boolean,
    icon: Icon,
    skeleton: Boolean
) {

    companion object {
        const val MinTabCount = 2
        const val MaxTabCount = 6
        const val MaxTabCountLineTabRow = 3
        const val DefaultTabCount = 3

        val tabCountValues = (MinTabCount..MaxTabCount).toList()
        val tabCountValuesLineTabRow = (MinTabCount..MaxTabCountLineTabRow).toList()

        val Saver = listSaver(
            save = { state ->
                with(state) {
                    listOf(
                        tabCount,
                        selectedTabIndex,
                        divider,
                        enabled,
                        layout,
                        boldLabel,
                        edgeToEdge,
                        icon,
                        skeleton
                    )
                }
            },
            restore = { list: List<Any?> ->
                LineTabRowDemoState(
                    tabCount = list[0] as Int,
                    selectedTabIndex = list[1] as Int,
                    divider = list[2] as Boolean,
                    enabled = list[3] as Boolean,
                    layout = list[4] as TabLayout,
                    boldLabel = list[5] as Boolean,
                    edgeToEdge = list[6] as Boolean,
                    icon = list[7] as Icon,
                    skeleton = list[8] as Boolean
                )
            }
        )
    }

    var tabCount: Int by mutableIntStateOf(tabCount)

    var selectedTabIndex: Int by mutableIntStateOf(selectedTabIndex)

    var divider: Boolean by mutableStateOf(divider)

    var enabled: Boolean by mutableStateOf(enabled)

    var layout: TabLayout by mutableStateOf(layout)

    var boldLabel: Boolean by mutableStateOf(boldLabel)

    var edgeToEdge: Boolean by mutableStateOf(edgeToEdge)

    var icon: Icon by  mutableStateOf(icon)

    val iconEnabled: Boolean
        get() = layout != TabLayout.TextOnly

    var skeleton: Boolean by mutableStateOf(skeleton)

    val hasLabel: Boolean
        get() = layout != TabLayout.IconOnly

    enum class TabLayout {
        TextOnly,
        IconOnly,
        TextAndIconTop,
        TextAndIconStart
    }

    enum class Icon {
        Tinted,
        Untinted
    }
}
