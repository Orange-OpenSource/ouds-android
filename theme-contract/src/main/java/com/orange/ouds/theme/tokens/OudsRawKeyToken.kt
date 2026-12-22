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

package com.orange.ouds.theme.tokens

import com.orange.ouds.foundation.InternalOudsApi

internal interface OudsRawKeyToken<T> {
    
    val value: T
}

/** @suppress */
@InternalOudsApi
data class OudsRawFloatKeyToken(override val value: Float) : OudsSpaceKeyToken.RowGap, OudsSpaceKeyToken.Scaled, OudsRawKeyToken<Float>
