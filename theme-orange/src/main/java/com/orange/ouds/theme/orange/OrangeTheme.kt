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

package com.orange.ouds.theme.orange

import androidx.compose.ui.text.font.FontFamily
import com.orange.ouds.theme.OudsDrawableResources
import com.orange.ouds.theme.OudsThemeContract
import com.orange.ouds.theme.OudsThemeSettings
import com.orange.ouds.theme.orange.tokens.components.OrangeComponentsTokens
import com.orange.ouds.theme.orange.tokens.deprecated.OrangeDeprecatedTokens
import com.orange.ouds.theme.orange.tokens.material.OrangeMaterialColorTokens
import com.orange.ouds.theme.orange.tokens.semantic.OrangeBorderSemanticTokens
import com.orange.ouds.theme.orange.tokens.semantic.OrangeColorSemanticTokens
import com.orange.ouds.theme.orange.tokens.semantic.OrangeEffectSemanticTokens
import com.orange.ouds.theme.orange.tokens.semantic.OrangeElevationSemanticTokens
import com.orange.ouds.theme.orange.tokens.semantic.OrangeFontSemanticTokens
import com.orange.ouds.theme.orange.tokens.semantic.OrangeGridSemanticTokens
import com.orange.ouds.theme.orange.tokens.semantic.OrangeOpacitySemanticTokens
import com.orange.ouds.theme.orange.tokens.semantic.OrangeSizeSemanticTokens
import com.orange.ouds.theme.orange.tokens.semantic.OrangeSpaceSemanticTokens
import com.orange.ouds.theme.tokens.components.OudsComponentsTokens
import com.orange.ouds.theme.tokens.deprecated.OudsDeprecatedTokens
import com.orange.ouds.theme.tokens.material.OudsMaterialColorTokens
import com.orange.ouds.theme.tokens.semantic.OudsBorderSemanticTokens
import com.orange.ouds.theme.tokens.semantic.OudsColorSemanticTokens
import com.orange.ouds.theme.tokens.semantic.OudsEffectSemanticTokens
import com.orange.ouds.theme.tokens.semantic.OudsElevationSemanticTokens
import com.orange.ouds.theme.tokens.semantic.OudsFontSemanticTokens
import com.orange.ouds.theme.tokens.semantic.OudsGridSemanticTokens
import com.orange.ouds.theme.tokens.semantic.OudsOpacitySemanticTokens
import com.orange.ouds.theme.tokens.semantic.OudsSizeSemanticTokens
import com.orange.ouds.theme.tokens.semantic.OudsSpaceSemanticTokens
import java.util.Locale

const val ORANGE_THEME_NAME = "Orange"

/**
 * The Orange theme.
 *
 * This theme uses the Helvetica Neue font family. **Due to legal issues Helvetica Neue font files are not bundled with this library.**
 *
 * The Helvetica Neue font files for the Orange theme can be downloaded at the following links for their Latin version:
 * - [https://assets.orange.com/pm_12751_491_491559-ngke9h7d3m-HelveticaNeue-Roman.ttf](https://assets.orange.com/pm_12751_491_491559-ngke9h7d3m-HelveticaNeue-Roman.ttf)
 * - [https://assets.orange.com/pm_12751_491_491556-bd333uw5x5-HelveticaNeue-Medium.ttf](https://assets.orange.com/pm_12751_491_491556-bd333uw5x5-HelveticaNeue-Medium.ttf)
 * - [https://assets.orange.com/pm_12751_491_491553-29arstkwm3-HelveticaNeue-Bold.ttf](https://assets.orange.com/pm_12751_491_491553-29arstkwm3-HelveticaNeue-Bold.ttf)
 * Their Arabic version can be downloaded at the following links:
 * - [https://assets.orange.com/pm_12751_502_502368-657u3r24tf-HelveticaNeueW20-Arabic-45Light.ttf](https://assets.orange.com/pm_12751_502_502368-657u3r24tf-HelveticaNeueW20-Arabic-45Light.ttf)
 * - [https://assets.orange.com/pm_12751_502_502371-4jrbp3k3ec-HelveticaNeueW20-Arabic-55Roman.ttf](https://assets.orange.com/pm_12751_502_502371-4jrbp3k3ec-HelveticaNeueW20-Arabic-55Roman.ttf)
 * - [https://assets.orange.com/pm_12751_502_502374-hak4nhssgj-HelveticaNeueW20-Arabic-75Bold.ttf](https://assets.orange.com/pm_12751_502_502374-hak4nhssgj-HelveticaNeueW20-Arabic-75Bold.ttf)
 *
 * The Helvetica Neue font family can be used by copying the `ttf` files in the `res/font` directory of the project and by using an implementation of
 * [OrangeBundledFontFamily] ([OrangeHelveticaNeueLatin.Bundled] or [OrangeHelveticaNeueArabic.Bundled]) when creating the [OrangeFontFamily] instance passed
 * as the [OrangeTheme.orangeFontFamily] parameter:
 *
 * ```
 * OrangeTheme(
 *     orangeFontFamily = OrangeFontFamily(
 *         latin = OrangeHelveticaNeueLatin.Bundled(
 *             R.font.helvetica_neue_latin_roman,
 *             R.font.helvetica_neue_latin_medium,
 *             R.font.helvetica_neue_latin_bold
 *         ),
 *         arabic = OrangeHelveticaNeueArabic.Bundled(
 *             R.font.helvetica_neue_arabic_light,
 *             R.font.helvetica_neue_arabic_roman,
 *             R.font.helvetica_neue_arabic_bold,
 *         )
 *     )
 * )
 * ```
 *
 * Although the preferred way of using the Helvetica Neue font is configuring bundled font files, there are some cases where this is not possible,
 * for instance in open source projects where the font files cannot be bundled due to legal issues. In these cases, the font files can
 * alternatively be downloaded through the Android Downloadable Fonts feature by using an implementation of
 * [OrangeDownloadableFontFamily] ([OrangeHelveticaNeueLatin.Downloadable] or [OrangeHelveticaNeueArabic.Downloadable]) instead:
 *
 * ```
 * OrangeTheme(
 *     orangeFontFamily = OrangeFontFamily(
 *         latin = OrangeHelveticaNeueLatin.Downloadable,
 *         arabic = OrangeHelveticaNeueArabic.Downloadable
 *     )
 * )
 * ```
 *
 * In order to enable the Android Downloadable Fonts feature for the Orange theme, please also add [OrangeFontProvider] as a provider in your app manifest:
 *
 * ```
 * <provider
 *     android:name="com.orange.ouds.theme.orange.OrangeFontProvider"
 *     android:authorities="com.orange.ouds.theme.orange.fontprovider"
 *     android:exported="false" />
 * ```
 *
 * As well as the following permission:
 *
 * ```
 * <uses-permission android:name="android.permission.INTERNET" />
 * ```
 *
 * Finally, call the [OrangeFontFamily.preloadDownloadableFontFamilies] method in the `onCreate` method of your application singleton or main activity,
 * and use the `onComplete` parameter to update your UI when preload is complete:
 *
 * ```
 * var areDownloadableOrangeFontFamiliesPreloaded by mutableStateOf(false)
 *     private set
 * ```
 * ```
 * OrangeFontFamily.preloadDownloadableFontFamilies(this, listOf(OrangeHelveticaNeueLatin.Downloadable, OrangeHelveticaNeueArabic.Downloadable)) {
 *     areDownloadableOrangeFontFamiliesPreloaded = true
 * }
 * ```
 *
 * Please note that the Android Downloadable Font feature works asynchronously, whether the font is already downloaded or not,
 * and that [FontFamily.Default] will be used if download fails.
 *
 * @param orangeFontFamily The Helvetica Neue font family to use for the Orange theme.
 *   If an [OrangeBundledFontFamily] is used, the resource identifiers should reference Helvetica Neue font files.
 *   If an [OrangeDownloadableFontFamily] is used, the [OrangeFontFamily.preloadDownloadableFontFamilies] method should be called to download the Helvetica Neue font files through the Android Downloadable Fonts feature.
 * @param roundedCornerButtons Whether buttons have rounded corners.
 * @param roundedCornerTextInputs Whether text inputs have rounded corners.
 * @param roundedCornerAlertMessages Whether alert messages have rounded corners.
 * @param roundedCornerProgressIndicators Whether progress indicators have rounded corners.
 * @param roundedCornerCardItems Whether card items have rounded corners.
 * @param roundedCornerCards Whether cards have rounded corners.
 * @param roundedCornerChatInputs Whether chat inputs have rounded corners.
 */
open class OrangeTheme @OptIn(ExperimentalVersionOverloading::class) constructor(
    private val orangeFontFamily: OrangeFontFamily,
    private val roundedCornerButtons: Boolean = false,
    private val roundedCornerTextInputs: Boolean = false,
    @IntroducedAt("1.3.0") private val roundedCornerAlertMessages: Boolean = false,
    @IntroducedAt("1.6.0") private val roundedCornerProgressIndicators: Boolean = false,
    @IntroducedAt("2.0.0") private val roundedCornerCardItems: Boolean = false,
    @IntroducedAt("3.0.0") private val roundedCornerCards: Boolean = false,
    @IntroducedAt("3.1.0-Unreleased") val roundedCornerChatInputs: Boolean = true
) : OudsThemeContract {

    /**
     * Creates a new Orange theme.
     *
     * @param roundedCornerButtons Whether buttons have rounded corners.
     * @param roundedCornerTextInputs Whether text inputs have rounded corners.
     */
    @Deprecated(
        "Use constructor with orangeFontFamily parameter instead.",
        ReplaceWith("OrangeTheme(OrangeFontFamily(OrangeHelveticaNeueLatin.Downloadable, OrangeHelveticaNeueArabic.Downloadable), roundedCornerButtons, roundedCornerTextInputs, roundedCornerAlertMessages, roundedCornerProgressIndicators)")
    )
    constructor(
        roundedCornerButtons: Boolean = false,
        roundedCornerTextInputs: Boolean = false,
    ) : this(OrangeFontFamily(OrangeHelveticaNeueLatin.Downloadable, OrangeHelveticaNeueArabic.Downloadable), roundedCornerButtons, roundedCornerTextInputs)

    // These constructor overloads have been added to avoid binary compatibility issues following the replacement of @JvmOverloads with @IntroducedAt
    @Deprecated(
        "Maintained for binary compatibility. Use overload with additional parameters.",
        level = DeprecationLevel.HIDDEN
    )
    constructor(orangeFontFamily: OrangeFontFamily) : this(orangeFontFamily, false, false, false, false, false)

    @Deprecated(
        "Maintained for binary compatibility. Use overload with additional parameters.",
        level = DeprecationLevel.HIDDEN
    )
    constructor(orangeFontFamily: OrangeFontFamily, roundedCornerButtons: Boolean) : this(orangeFontFamily, roundedCornerButtons, false, false, false, false)

    override val name: String
        get() = ORANGE_THEME_NAME

    override fun getFontFamily(locale: Locale): FontFamily {
        return orangeFontFamily.getFontFamily(locale)
    }

    override val settings: OudsThemeSettings
        get() = OudsThemeSettings(
            roundedCornerButtons,
            roundedCornerTextInputs,
            roundedCornerAlertMessages,
            roundedCornerProgressIndicators,
            roundedCornerCardItems,
            roundedCornerCards,
            roundedCornerChatInputs
        )

    override val colorTokens: OudsColorSemanticTokens
        get() = OrangeColorSemanticTokens()

    override val materialColorTokens: OudsMaterialColorTokens
        get() = OrangeMaterialColorTokens()

    override val borderTokens: OudsBorderSemanticTokens
        get() = OrangeBorderSemanticTokens()

    override val effectTokens: OudsEffectSemanticTokens
        get() = OrangeEffectSemanticTokens()

    override val elevationTokens: OudsElevationSemanticTokens
        get() = OrangeElevationSemanticTokens()

    override val fontTokens: OudsFontSemanticTokens
        get() = OrangeFontSemanticTokens()

    override val gridTokens: OudsGridSemanticTokens
        get() = OrangeGridSemanticTokens()

    override val opacityTokens: OudsOpacitySemanticTokens
        get() = OrangeOpacitySemanticTokens()

    override val sizeTokens: OudsSizeSemanticTokens
        get() = OrangeSizeSemanticTokens()

    override val spaceTokens: OudsSpaceSemanticTokens
        get() = OrangeSpaceSemanticTokens()

    override val componentsTokens: OudsComponentsTokens
        get() = OrangeComponentsTokens()

    override val drawableResources: OudsDrawableResources
        get() = OrangeDrawableResources()

    override val deprecatedTokens: OudsDeprecatedTokens
        get() = OrangeDeprecatedTokens()
}
