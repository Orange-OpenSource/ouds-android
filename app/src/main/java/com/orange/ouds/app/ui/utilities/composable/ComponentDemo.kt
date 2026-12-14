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

package com.orange.ouds.app.ui.utilities.composable

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.orange.ouds.app.R
import com.orange.ouds.core.component.OudsColoredBox
import com.orange.ouds.core.component.OudsColoredBoxColor
import com.orange.ouds.core.component.OudsLabelText
import com.orange.ouds.core.component.OudsLabelTextSize
import com.orange.ouds.core.component.OudsTextWeight
import com.orange.ouds.core.theme.OudsTheme
import com.orange.ouds.core.theme.OudsThemeTweak
import com.orange.ouds.foundation.extensions.orElse

@Composable
fun CustomContentDemo(enabled: Boolean, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .fillMaxHeight()
            .background(if (enabled) OudsTheme.colorScheme.surface.status.info.muted else OudsTheme.colorScheme.action.disabled)
            .padding(all = OudsTheme.spaces.fixed.twoExtraSmall),
        contentAlignment = Alignment.Center
    ) {
        OudsLabelText(
            text = stringResource(R.string.app_components_common_content_tech),
            size = OudsLabelTextSize.Small,
            weight = OudsTextWeight.Strong,
            color = if (enabled) OudsTheme.colorScheme.content.onStatus.info.muted else OudsTheme.colorScheme.content.onAction.disabled
        )
    }
}

@Composable
fun LightDarkDemo(modifier: Modifier = Modifier, content: @Composable () -> Unit) {
    ComponentDemoBox(modifier = modifier) {
        content()
    }
    OudsThemeTweak(OudsTheme.Tweak.Invert) {
        ComponentDemoBox(modifier = modifier) {
            content()
        }
    }
}

@Composable
fun OnColoredBoxDemo(modifier: Modifier = Modifier, color: OudsColoredBoxColor? = null, content: @Composable () -> Unit) {
    ComponentDemoBox(modifier = modifier, color = color ?: OudsColoredBoxColor.BrandPrimary) {
        content()
    }
}

@Composable
private fun ComponentDemoBox(modifier: Modifier = Modifier, color: OudsColoredBoxColor? = null, content: @Composable BoxScope.() -> Unit) {
    @Suppress("NAME_SHADOWING")
    val modifier = modifier
        .padding(vertical = OudsTheme.spaces.fixed.medium)
        .fillMaxWidth()
    val contentAlignment = Alignment.Center
    color?.let {
        OudsColoredBox(
            modifier = modifier,
            color = color,
            contentAlignment = contentAlignment,
            content = content
        )
    }.orElse {
        Box(
            modifier = Modifier
                .background(OudsTheme.colorScheme.background.primary)
                .then(modifier),
            contentAlignment = contentAlignment,
            content = content
        )
    }
}