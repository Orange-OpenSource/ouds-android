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

package com.orange.ouds.theme

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

/**
 * Theme settings.
 *
 * @property roundedCornerButtons Indicates if rounded corners should be applied to every button.
 *   Set to `false` for a default finish, or `true` for a finish with rounded corner.
 *   To be favored in more emotional, immersive contexts or those tied to specific visual identities.
 *   For standard or business-oriented journeys, keep the default corners.
 *   This evolution addresses the need for flexibility in adapting the design to certain brand contexts.
 *   Set to `null` if this setting has no effect on the associated theme (theme has always the same appearance managed by tokens).
 * @property roundedCornerTextInputs Indicates if rounded corners should be applied to every text input.
 *   Set to `false` for a square finish, or `true` for a finish with rounded corner.
 *   To be favored in more emotional, immersive contexts or those tied to specific visual identities.
 *   For standard or business-oriented journeys, keep the default corners.
 *   This evolution addresses the need for flexibility in adapting the design to certain brand contexts.
 *   Set to `null` if this setting has no effect on the associated theme (theme has always the same appearance managed by tokens).
 * @property roundedCornerAlertMessages Indicates if rounded corners should be applied to every alert message.
 *   Set to `false` for a square finish, or `true` for a finish with rounded corner.
 *   To be favored in more emotional, immersive contexts or those tied to specific visual identities.
 *   For standard or business-oriented journeys, keep the default corners.
 *   This evolution addresses the need for flexibility in adapting the design to certain brand contexts.
 *   Set to `null` if this setting has no effect on the associated theme (theme has always the same appearance managed by tokens).
 * @property roundedCornerProgressIndicators Indicates if rounded corners should be applied to every progress indicator.
 *   Set to `false` for a square finish, or `true` for a finish with rounded corner.
 *   To be favored in more emotional, immersive contexts or those tied to specific visual identities.
 *   For standard or business-oriented journeys, keep the default corners.
 *   This evolution addresses the need for flexibility in adapting the design to certain brand contexts.
 *   Set to `null` if this setting has no effect on the associated theme (theme has always the same appearance managed by tokens).
 * @property roundedCornerCardItems Indicates if rounded corners should be applied to every card item.
 *   Set to `false` for a square finish, or `true` for a finish with rounded corner.
 *   To be favored in more emotional, immersive contexts or those tied to specific visual identities.
 *   For standard or business-oriented journeys, keep the default corners.
 *   This evolution addresses the need for flexibility in adapting the design to certain brand contexts.
 *   Set to `null` if this setting has no effect on the associated theme (theme has always the same appearance managed by tokens).
 * @property roundedCornerCards Indicates if rounded corners should be applied to every card.
 *   Set to `false` for a square finish, or `true` for a finish with rounded corner.
 *   To be favored in more emotional, immersive contexts or those tied to specific visual identities.
 *   For standard or business-oriented journeys, keep the default corners.
 *   This evolution addresses the need for flexibility in adapting the design to certain brand contexts.
 *   Set to `null` if this setting has no effect on the associated theme (theme has always the same appearance managed by tokens).
 * @property roundedCornerChatInputs  Indicates if rounded corners should be applied to every chat inputs.
 *   Set to `false` for a square finish, or `true` for a finish with rounded corner.
 *   To be favored in more emotional, immersive contexts or those tied to specific visual identities.
 *   For standard or business-oriented journeys, keep the default corners.
 *   This evolution addresses the need for flexibility in adapting the design to certain brand contexts.
 *   Set to `null` if this setting has no effect on the associated theme (theme has always the same appearance managed by tokens).
 * @constructor Creates an instance of [OudsThemeSettings].
 */
@Parcelize
class OudsThemeSettings @OptIn(ExperimentalVersionOverloading::class) constructor(
    val roundedCornerButtons: Boolean? = null,
    val roundedCornerTextInputs: Boolean? = null,
    @IntroducedAt("1.3.0") val roundedCornerAlertMessages: Boolean? = null,
    @IntroducedAt("1.6.0") val roundedCornerProgressIndicators: Boolean? = null,
    @IntroducedAt("2.0.0") val roundedCornerCardItems: Boolean? = null,
    @IntroducedAt("3.0.0") val roundedCornerCards: Boolean? = null,
    @IntroducedAt("3.1.0-Unreleased") val roundedCornerChatInputs: Boolean? = null
) : Parcelable {

    // This constructor overload has been added to avoid binary compatibility issues following the replacement of @JvmOverloads with @IntroducedAt
    @Deprecated(
        "Maintained for binary compatibility. Use overload with additional parameters.",
        level = DeprecationLevel.HIDDEN
    )
    constructor(roundedCornerButtons: Boolean?) : this(roundedCornerButtons, null, null, null, null, null, null)

    @OptIn(ExperimentalVersionOverloading::class)
    fun copy(
        roundedCornerButtons: Boolean? = this.roundedCornerButtons,
        roundedCornerTextInputs: Boolean? = this.roundedCornerTextInputs,
        roundedCornerAlertMessages: Boolean? = this.roundedCornerAlertMessages,
        roundedCornerProgressIndicators: Boolean? = this.roundedCornerProgressIndicators,
        roundedCornerCardItems: Boolean? = this.roundedCornerCardItems,
        @IntroducedAt("3.0.0") roundedCornerCards: Boolean? = this.roundedCornerCards,
        @IntroducedAt("3.1.0-Unreleased") roundedCornerChatInputs: Boolean? = this.roundedCornerChatInputs
    ) = OudsThemeSettings(
        roundedCornerButtons,
        roundedCornerTextInputs,
        roundedCornerAlertMessages,
        roundedCornerProgressIndicators,
        roundedCornerCardItems,
        roundedCornerCards,
        roundedCornerChatInputs
    )
}
