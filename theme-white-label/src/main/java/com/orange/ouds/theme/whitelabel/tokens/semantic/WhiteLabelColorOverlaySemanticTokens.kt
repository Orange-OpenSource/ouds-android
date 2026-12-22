//
// Software Name: OUDS Android
// SPDX-FileCopyrightText: Copyright (c) Orange SA
// SPDX-License-Identifier: MIT
//
// This software is distributed under the MIT license,
// the text of which is available at https://opensource.org/license/MIT/
// or see the "LICENSE" file for more details.
//
// Software description: Android library of reusable graphical components
//

package com.orange.ouds.theme.whitelabel.tokens.semantic

import androidx.compose.ui.graphics.Color
import com.orange.ouds.theme.tokens.semantic.OudsColorOverlaySemanticTokens

internal class WhiteLabelColorOverlaySemanticTokens(
    override val overlayBackdropDark: Color,
    override val overlayBackdropLight: Color,
    override val overlayDragDark: Color,
    override val overlayDragLight: Color,
    override val overlayDropdownDark: Color,
    override val overlayDropdownLight: Color,
    @Deprecated("") override val overlayModalSheetDark: Color,
    @Deprecated("") override val overlayModalSheetLight: Color,
    @Deprecated("") override val overlayStickyDark: Color,
    @Deprecated("") override val overlayStickyLight: Color,
    override val overlaySurfaceDark: Color,
    override val overlaySurfaceLight: Color,
    override val overlayTooltipDark: Color,
    override val overlayTooltipLight: Color
) : OudsColorOverlaySemanticTokens
