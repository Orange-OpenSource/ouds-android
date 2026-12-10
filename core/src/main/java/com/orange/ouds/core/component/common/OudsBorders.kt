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

package com.orange.ouds.core.component.common

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.drawOutline
import androidx.compose.ui.graphics.drawscope.ContentDrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.translate
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.orange.ouds.core.theme.LocalHighContrastModeEnabled
import com.orange.ouds.core.theme.OudsTheme
import com.orange.ouds.core.theme.outerBorder
import com.orange.ouds.core.theme.takeUnlessHairline
import com.orange.ouds.foundation.extensions.orElse

@Composable
internal fun <T> Modifier.outerBorder(
    state: T,
    shape: Shape = RectangleShape,
    handleHighContrastMode: Boolean = false
): Modifier where T : Enum<T>, T : OudsComponentState {
    // To be able to distinguish the enabled and the hover states when high contrast mode is activated,
    // the hover state must display the focus border in this case
    return if (state.name == OudsComponentState.Focused || (state.name == OudsComponentState.Hovered && handleHighContrastMode && LocalHighContrastModeEnabled.current)) {
        OudsTheme.borders.width.focus.takeUnlessHairline?.let { width ->
            outerBorder(
                width = width,
                color = OudsTheme.colorScheme.border.focus,
                shape = shape,
                insetWidth = OudsTheme.borders.width.focusInset.takeUnlessHairline.orElse { Dp.Unspecified },
                insetColor = OudsTheme.colorScheme.border.focusInset
            )
        }.orElse {
            this
        }
    } else {
        this
    }
}

internal fun Modifier.bottomBorder(width: Dp, color: Color, cornerRadius: Dp): Modifier {
    return drawWithContent {
        drawContent()
        drawBottomBorder(width = width, color = color, cornerRadius = cornerRadius)
    }
}

@Composable
internal fun Modifier.aiBorder(
    width: Dp,
    shape: Shape,
    cornerRadius: Dp,
    outlined: Boolean
): Modifier {
    val aiColors = OudsTheme.colorScheme.ai
    val colorStops = remember(aiColors) {
        val gradientColors = listOf(
            0.01f to aiColors.quaternary,
            0.10f to aiColors.quaternary,
            0.10f to aiColors.primary,
            0.50f to aiColors.primary,
            0.50f to aiColors.secondary,
            0.70f to aiColors.secondary,
            0.70f to aiColors.tertiary,
            0.90f to aiColors.tertiary,
            0.90f to aiColors.quaternary,
            1.00f to aiColors.quaternary
        )
        buildList {
            gradientColors.forEach { (position, color) ->
                add(position / 2f to color)
            }
            gradientColors.forEach { (position, color) ->
                add((position + 1f) / 2f to color)
            }
        }.toTypedArray()
    }
    val angularColorStops = remember(colorStops) {
        colorStops
            .map { (position, color) -> ((position + 0.25f) % 1f) to color }
            .sortedBy { it.first }
            .toTypedArray()
    }

    return drawWithContent {
        drawContent()
        val strokeWidth = width.toPx()
        val gradient = if (outlined) {
            Brush.sweepGradient(colorStops = angularColorStops)
        } else {
            Brush.linearGradient(
                colorStops = colorStops,
                start = Offset.Zero,
                end = Offset(size.width, 0f)
            )
        }
        if (outlined) {
            val inset = strokeWidth / 2f
            val outline = shape.createOutline(
                size = Size(size.width - strokeWidth, size.height - strokeWidth),
                layoutDirection = layoutDirection,
                density = this
            )
            translate(left = inset, top = inset) {
                drawOutline(
                    outline = outline,
                    style = Stroke(width = strokeWidth),
                    brush = gradient
                )
            }
        } else {
            drawBottomBorder(width = width, cornerRadius = cornerRadius, brush = gradient)
        }
    }
}

private fun ContentDrawScope.drawBottomBorder(width: Dp, cornerRadius: Dp, color: Color = Color.Unspecified, brush: Brush? = null) {
    if (cornerRadius > 0.dp) {
        val cornerRadiusPx = cornerRadius.toPx()
        val path = Path().apply {
            arcTo(
                rect = Rect(
                    top = size.height - 2 * cornerRadiusPx,
                    left = 0f,
                    bottom = size.height,
                    right = 2 * cornerRadiusPx
                ),
                startAngleDegrees = 180f,
                sweepAngleDegrees = -90f,
                forceMoveTo = false
            )
            arcTo(
                rect = Rect(
                    top = size.height - 2 * cornerRadiusPx,
                    left = size.width - 2 * cornerRadiusPx,
                    bottom = size.height,
                    right = size.width,
                ),
                startAngleDegrees = 90f,
                sweepAngleDegrees = -90f,
                forceMoveTo = false
            )
            arcTo(
                rect = Rect(
                    top = size.height - 2 * cornerRadiusPx,
                    left = size.width - 2 * cornerRadiusPx,
                    bottom = size.height - width.toPx(),
                    right = size.width,
                ),
                startAngleDegrees = 0f,
                sweepAngleDegrees = 90f,
                forceMoveTo = false
            )
            arcTo(
                rect = Rect(
                    top = size.height - 2 * cornerRadiusPx,
                    left = 0f,
                    right = 2 * cornerRadiusPx,
                    bottom = size.height - width.toPx()
                ),
                startAngleDegrees = 90f,
                sweepAngleDegrees = 90f,
                forceMoveTo = false
            )
            close()
        }
        brush?.let {
            drawPath(path, brush = brush)
        }.orElse {
            drawPath(path, color = color)
        }
    } else {
        val lineY = size.height - (width.toPx() / 2)
        val start = Offset(0f, lineY)
        val end = Offset(size.width, lineY)
        val strokeWidth = width.toPx()
        brush?.let {
            drawLine(
                brush = brush,
                start = start,
                end = end,
                strokeWidth = strokeWidth
            )
        }.orElse {
            drawLine(
                color = color,
                start = start,
                end = end,
                strokeWidth = width.toPx()
            )
        }
    }
}
