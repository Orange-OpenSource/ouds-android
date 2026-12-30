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
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.PreviewLightDark
import com.orange.ouds.app.ui.components.Variant
import com.orange.ouds.app.ui.utilities.Code
import com.orange.ouds.app.ui.utilities.LocalThemeDrawableResources
import com.orange.ouds.app.ui.utilities.ThemeDrawableResources
import com.orange.ouds.app.ui.utilities.composable.AppPreview
import com.orange.ouds.app.ui.utilities.composable.DemoScreen
import com.orange.ouds.core.component.OudsLineScrollableTabRow
import com.orange.ouds.core.component.OudsSkeleton
import com.orange.ouds.core.component.rememberOudsSkeletonState
import com.orange.ouds.foundation.InternalOudsApi
import com.orange.ouds.theme.OudsVersion

@OptIn(InternalOudsApi::class)
@Composable
fun LineScrollableTabRowDemoScreen() {
    val state = rememberLineTabRowDemoState()
    val themeDrawableResources = LocalThemeDrawableResources.current
    DemoScreen(
        description = stringResource(id = Variant.LineScrollableTabRow.descriptionRes),
        bottomSheetContent = { LineTabRowDemoBottomSheetContent(state = state) },
        codeSnippet = { lineScrollableTabRowDemoCodeSnippet(state = state, themeDrawableResources = themeDrawableResources) },
        demoContent = { LineScrollableTabRowDemoContent(state = state) },
        version = OudsVersion.Component.LineTabs
    )
}

@Composable
private fun LineScrollableTabRowDemoContent(state: LineTabRowDemoState) {
    with(state) {
        val tabs = buildTabs(state)
        val tabRowSkeleton = if (skeleton) OudsSkeleton(rememberOudsSkeletonState()) else null

        OudsLineScrollableTabRow(
            selectedTabIndex = selectedTabIndex,
            tabs = tabs,
            divider = divider,
            enabled = enabled,
            edgeToEdge = edgeToEdge,
            skeleton = tabRowSkeleton
        )
    }
}

private fun Code.Builder.lineScrollableTabRowDemoCodeSnippet(state: LineTabRowDemoState, themeDrawableResources: ThemeDrawableResources) {
    functionCall("OudsLineScrollableTabRow") {
        lineTabRowCodeSnippetArguments(state, themeDrawableResources)
    }
}

@PreviewLightDark
@Composable
private fun PreviewLineScrollableTabRowDemoScreen() = AppPreview {
    LineScrollableTabRowDemoScreen()
}
