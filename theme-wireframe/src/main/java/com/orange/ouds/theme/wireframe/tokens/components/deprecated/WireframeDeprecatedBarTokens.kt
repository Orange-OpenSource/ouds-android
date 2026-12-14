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

package com.orange.ouds.theme.wireframe.tokens.components.deprecated

import com.orange.ouds.theme.tokens.OudsColorKeyToken
import com.orange.ouds.theme.tokens.components.deprecated.OudsDeprecatedBarTokens

@Suppress("OVERRIDE_DEPRECATION")
internal class WireframeDeprecatedBarTokens : OudsDeprecatedBarTokens {

    override val colorCurrentIndicatorAndroidSelectedDisabled: OudsColorKeyToken = OudsColorKeyToken.Action.Support.Disabled
    override val colorCurrentIndicatorAndroidUnselectedDisabled: OudsColorKeyToken = OudsColorKeyToken.Action.Support.Disabled
}
