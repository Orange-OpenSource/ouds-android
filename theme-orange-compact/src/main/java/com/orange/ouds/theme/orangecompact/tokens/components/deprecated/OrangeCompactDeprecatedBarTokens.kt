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

package com.orange.ouds.theme.orangecompact.tokens.components.deprecated

import com.orange.ouds.theme.tokens.OudsColorKeyToken
import com.orange.ouds.theme.tokens.components.deprecated.OudsDeprecatedBarTokens

@Suppress("OVERRIDE_DEPRECATION")
internal class OrangeCompactDeprecatedBarTokens : OudsDeprecatedBarTokens {

    override val colorCurrentIndicatorAndroidSelectedDisabled: OudsColorKeyToken = OudsColorKeyToken.Opacity.Transparent
    override val colorCurrentIndicatorAndroidUnselectedDisabled: OudsColorKeyToken = OudsColorKeyToken.Opacity.Transparent
}
