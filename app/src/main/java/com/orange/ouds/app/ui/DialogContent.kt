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

package com.orange.ouds.app.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalWindowInfo
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.toSize
import com.orange.ouds.app.ui.utilities.composable.AppPreview
import com.orange.ouds.core.component.OudsHeadingText
import com.orange.ouds.core.component.OudsHeadingTextSize
import com.orange.ouds.core.theme.OudsTheme
import com.orange.ouds.core.theme.OudsThemeTweak

@Composable
fun DialogContent(
    title: String,
    contentPadding: PaddingValues = PaddingValues(0.dp),
    actions: (@Composable ColumnScope.() -> Unit)? = null,
    content: @Composable ColumnScope.() -> Unit
) {
    val contentScrollState = rememberScrollState()
    Column(
        modifier = Modifier
            .heightIn(max = with(LocalDensity.current) { LocalWindowInfo.current.containerSize.toSize().toDpSize().height } * 0.9f)
            .clip(shape = RoundedCornerShape(28.dp))
            .background(OudsTheme.colorScheme.background.primary)
    ) {
        OudsHeadingText(
            text = title,
            modifier = Modifier.padding(horizontal = OudsTheme.grids.margin, vertical = OudsTheme.spaces.fixed.large),
            size = OudsHeadingTextSize.Medium
        )
        Column(
            modifier = Modifier
                .weight(weight = 1f, fill = false)
                .verticalScroll(contentScrollState)
                .padding(contentPadding)
        ) {
            content()
        }
        actions?.let {
            Column {
                actions()
            }
        }
    }
}

@Composable
fun PreviewDialogContent(content: @Composable () -> Unit) = AppPreview {
    OudsThemeTweak(tweak = OudsTheme.Tweak.Invert) {
        Box(
            modifier = Modifier
                .background(OudsTheme.colorScheme.background.primary)
                .padding(all = 10.dp)
        ) {
            OudsThemeTweak(
                tweak = OudsTheme.Tweak.Invert,
                content = content
            )
        }
    }
}
