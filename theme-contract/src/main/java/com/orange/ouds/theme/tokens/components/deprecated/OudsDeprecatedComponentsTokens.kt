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

package com.orange.ouds.theme.tokens.components.deprecated

import com.orange.ouds.foundation.InternalOudsApi

/** @suppress */
@InternalOudsApi
interface OudsDeprecatedComponentsTokens {

    @InternalOudsApi
    companion object {

        val Default = object : OudsDeprecatedComponentsTokens {
            override val bar: OudsDeprecatedBarTokens = OudsDeprecatedBarTokens.Default
            override val icon: OudsDeprecatedIconsTokens = OudsDeprecatedIconsTokens.Default
        }
    }

    val bar: OudsDeprecatedBarTokens

    val icon: OudsDeprecatedIconsTokens
}
