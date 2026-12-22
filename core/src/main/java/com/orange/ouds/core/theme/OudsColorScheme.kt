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

package com.orange.ouds.core.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.Stable
import androidx.compose.ui.graphics.Color
import com.orange.ouds.foundation.InternalOudsApi
import com.orange.ouds.theme.tokens.OudsColorKeyToken
import com.orange.ouds.theme.tokens.OudsLightDarkColorKeyToken
import com.orange.ouds.theme.tokens.material.OudsMaterialColorTokens
import com.orange.ouds.theme.tokens.semantic.OudsColorSemanticTokens
import com.orange.ouds.theme.tokens.semantic.deprecated.OudsDeprecatedColorSemanticTokens

/**
 * Holds all the colour-related properties defined in the OUDS theme.
 *
 * Colour reinforces our brand identity and ensures consistency across all product experiences.
 *
 * > Design guidelines: [Color tokens documentation](https://r.orange.fr/r/S-ouds-doc-token-color)
 *
 * @property action Colors associated with interactive elements and actions.
 * @property ai Colors associated with AI-related elements and features.
 * @property always Colors that remain constant regardless of the theme (Light/Dark).
 * @property background Colors used for the underlying layers of the interface.
 * @property border Colors applied to borders and dividers.
 * @property content Colors used for text, icons, and other foreground elements.
 * @property opacity Colors representing various levels of opacity (transparency).
 * @property overlay Colors used for overlay elements like modals or tooltips.
 * @property surface Colors used for surface elements like cards or banners.
 */
class OudsColorScheme internal constructor(
    val action: Action,
    val ai: Ai,
    val always: Always,
    val background: Background,
    val border: Border,
    val content: Content,
    val opacity: Opacity,
    val overlay: Overlay,
    internal val repository: Repository,
    val surface: Surface,
    internal val modes: Modes
) {

    /**
     * Colors associated with interactive elements and actions.
     *
     * @property disabled Color for disabled interactive elements.
     * @property enabled Default color for enabled interactive elements.
     * @property focus Color indicating focus state.
     * @property highlighted Color for highlighted elements.
     * @property hover Color for hover state.
     * @property loading Color used during loading states within actions.
     * @property negative Colors for destructive or negative actions.
     * @property pressed Color for pressed state.
     * @property readOnly Colors for read-only elements.
     * @property selected Color for selected state.
     * @property support Colors for supportive or secondary actions.
     * @property visited Color for visited links.
     */
    class Action internal constructor(
        val disabled: Color,
        val enabled: Color,
        val focus: Color,
        val highlighted: Color,
        val hover: Color,
        val loading: Color,
        val negative: Negative,
        val pressed: Color,
        val readOnly: ReadOnly,
        val selected: Color,
        val support: Support,
        val visited: Color
    ) {

        /**
         * Colors for destructive or negative actions.
         *
         * @property enabled Default color for negative actions.
         * @property focus Color for focused negative actions.
         * @property hover Color for hovered negative actions.
         * @property loading Color for loading state in negative actions.
         * @property pressed Color for pressed negative actions.
         */
        class Negative internal constructor(
            val enabled: Color,
            val focus: Color,
            val hover: Color,
            val loading: Color,
            val pressed: Color
        )

        /**
         * Colors for read-only elements.
         *
         * @property primary Primary read-only color.
         * @property secondary Secondary read-only color.
         */
        class ReadOnly internal constructor(
            val primary: Color,
            val secondary: Color
        )

        /**
         * Colors for supportive or secondary actions.
         *
         * @property disabled Color for disabled supportive actions.
         * @property enabled Default color for supportive actions.
         * @property focus Color for focused supportive actions.
         * @property hover Color for hovered supportive actions.
         * @property loading Color for loading state in supportive actions.
         * @property pressed Color for pressed supportive actions.
         */
        class Support internal constructor(
            val disabled: Color,
            val enabled: Color,
            val focus: Color,
            val hover: Color,
            val loading: Color,
            val pressed: Color
        )
    }

    /**
     * Colors associated with AI-related elements and features.
     *
     * @property primary Primary AI color.
     * @property secondary Secondary AI color.
     * @property tertiary Tertiary AI color.
     * @property quaternary Quaternary AI color.
     */
    class Ai internal constructor(
        val primary: Color,
        val secondary: Color,
        val tertiary: Color,
        val quaternary: Color
    )

    /**
     * Colors that remain constant regardless of the theme (Light/Dark).
     *
     * @property black Absolute black.
     * @property onBlack Content color on black background.
     * @property onWhite Content color on white background.
     * @property white Absolute white.
     */
    class Always internal constructor(
        val black: Color,
        val onBlack: Color,
        val onWhite: Color,
        val white: Color
    )

    /**
     * Colors used for the underlying layers of the interface.
     *
     * @property inverseHigh High contrast inverse background color.
     * @property inverseLow Low contrast inverse background color.
     * @property primary Primary background color (page background).
     * @property secondary Secondary background color.
     * @property tertiary Tertiary background color.
     */
    class Background internal constructor(
        val inverseHigh: Color,
        val inverseLow: Color,
        val primary: Color,
        val secondary: Color,
        val tertiary: Color
    )

    /**
     * Colors applied to borders and dividers.
     *
     * @property brandPrimary Primary brand border color.
     * @property brandSecondary Secondary brand border color.
     * @property brandTertiary Tertiary brand border color.
     * @property default Default border color.
     * @property emphasized Emphasized border color for better visibility.
     * @property focus Border color indicating focus.
     * @property focusInset Inner border color for focus indication.
     * @property minimal Minimal visibility border color.
     * @property muted Muted border color.
     * @property onBrand Border colors used specifically on brand backgrounds.
     * @property status Border colors associated with specific statuses.
     */
    class Border internal constructor(
        val brandPrimary: Color,
        val brandSecondary: Color,
        val brandTertiary: Color,
        val default: Color,
        val emphasized: Color,
        val focus: Color,
        val focusInset: Color,
        val minimal: Color,
        val muted: Color,
        val onBrand: OnBrand,
        val status: Status
    ) {
        /**
         * Border colors used specifically on brand backgrounds.
         *
         * @property primary Primary border on brand background.
         * @property secondary Secondary border on brand background.
         * @property tertiary Tertiary border on brand background.
         */
        class OnBrand internal constructor(
            val primary: Color,
            val secondary: Color,
            val tertiary: Color
        )

        /**
         * Border colors associated with specific statuses.
         *
         * @property accent Accent status border.
         * @property info Info status border.
         * @property negative Negative/Error status border.
         * @property positive Positive/Success status border.
         * @property warning Warning status border.
         */
        class Status internal constructor(
            val accent: Color,
            val info: Color,
            val negative: Color,
            val positive: Color,
            val warning: Color
        )
    }


    /**
     * Colors used for text, icons, and other foreground elements.
     *
     * @property brandPrimary Primary brand content color.
     * @property brandSecondary Secondary brand content color.
     * @property brandTertiary Tertiary brand content color.
     * @property default Default content color (e.g., main text).
     * @property disabled Content color for disabled states.
     * @property inverse Inverse content color for contrast.
     * @property muted Muted content color (e.g., secondary text).
     * @property onAction Content colors displayed on top of action backgrounds.
     * @property onBrand Content colors displayed on top of brand backgrounds.
     * @property onStatus Content colors displayed on top of status backgrounds.
     * @property status Content colors representing statuses directly (e.g. colored text).
     */
    class Content internal constructor(
        val brandPrimary: Color,
        val brandSecondary: Color,
        val brandTertiary: Color,
        val default: Color,
        val disabled: Color,
        val inverse: Color,
        val muted: Color,
        val onAction: OnAction,
        val onBrand: OnBrand,
        val onStatus: OnStatus,
        val status: Status
    ) {
        /**
         * Content colors displayed on top of action backgrounds.
         *
         * @property disabled On-action color for disabled state.
         * @property enabled On-action color for enabled state.
         * @property focus On-action color for focused state.
         * @property highlighted On-action color for highlighted state.
         * @property hover On-action color for hover state.
         * @property loading On-action color for loading state.
         * @property pressed On-action color for pressed state.
         * @property selected On-action color for selected state.
         */
        class OnAction internal constructor(
            val disabled: Color,
            val enabled: Color,
            val focus: Color,
            val highlighted: Color,
            val hover: Color,
            val loading: Color,
            val pressed: Color,
            val selected: Color,
        )

        /**
         * Content colors displayed on top of brand backgrounds.
         *
         * @property primary Primary content on brand background.
         * @property secondary Secondary content on brand background.
         * @property tertiary Tertiary content on brand background.
         */
        class OnBrand internal constructor(
            val primary: Color,
            val secondary: Color,
            val tertiary: Color
        )

        /**
         * Content colors displayed on top of status backgrounds.
         *
         * @property positive Content on positive status background.
         * @property info Content on info status background.
         * @property warning Content on warning status background.
         * @property negative Content on negative status background.
         * @property accent Content on accent status background.
         */
        class OnStatus internal constructor(
            val positive: Positive,
            val info: Info,
            val warning: Warning,
            val negative: Negative,
            val accent: Accent
        ) {
            /**
             * Content colors displayed on top of positive status backgrounds.
             *
             * @property emphasized Emphasized content color on positive status.
             * @property muted Muted content color on positive status.
             */
            class Positive internal constructor(
                val emphasized: Color,
                val muted: Color
            )

            /**
             * Content colors displayed on top of info status backgrounds.
             *
             * @property emphasized Emphasized content color on info status.
             * @property muted Muted content color on info status.
             */
            class Info internal constructor(
                val emphasized: Color,
                val muted: Color
            )

            /**
             * Content colors displayed on top of warning status backgrounds.
             *
             * @property emphasized Emphasized content color on warning status.
             * @property muted Muted content color on warning status.
             */
            class Warning internal constructor(
                val emphasized: Color,
                val muted: Color
            )

            /**
             * Content colors displayed on top of negative status backgrounds.
             *
             * @property emphasized Emphasized content color on negative status.
             * @property muted Muted content color on negative status.
             */
            class Negative internal constructor(
                val emphasized: Color,
                val muted: Color
            )

            /**
             * Content colors displayed on top of accent status backgrounds.
             *
             * @property emphasized Emphasized content color on accent status.
             * @property muted Muted content color on accent status.
             */
            class Accent internal constructor(
                val emphasized: Color,
                val muted: Color
            )
        }

        /**
         * Content colors representing statuses directly (e.g. colored text).
         *
         * @property accent Accent status content color.
         * @property info Info status content color.
         * @property negative Negative/Error status content color.
         * @property positive Positive/Success status content color.
         * @property warning Warning status content color.
         */
        class Status internal constructor(
            val accent: Color,
            val info: Color,
            @Deprecated("These tokens are no longer used in OUDS.")
            @Suppress("DEPRECATION")
            val inverse: Inverse,
            val negative: Color,
            val positive: Color,
            val warning: Color
        ) {

            /**
             * Inverse content colors for status elements in inverse contexts.
             *
             * @property info Inverse info status content color.
             * @property negative Inverse negative status content color.
             * @property positive Inverse positive status content color.
             * @property warning Inverse warning status content color.
             */
            @Deprecated("These tokens are no longer used in OUDS.")
            class Inverse internal constructor(
                @Deprecated("This token is no longer used in OUDS.")
                val info: Color,
                @Deprecated("This token is no longer used in OUDS.")
                val negative: Color,
                @Deprecated("This token is no longer used in OUDS.")
                val positive: Color,
                @Deprecated("This token is no longer used in OUDS.")
                val warning: Color
            )
        }
    }

    /**
     * Colors representing various levels of opacity (transparency).
     *
     * @property transparent Fully transparent color.
     * @property transparentInverse Fully transparent color for inverse contexts.
     * @property lowest Very high transparency.
     * @property lower High transparency.
     */
    class Opacity internal constructor(
        val transparent: Color,
        @Deprecated("This token is no longer used in OUDS.")
        val transparentInverse: Color,
        val lowest: Color,
        val lower: Color
    )

    /**
     * Colors used for overlay elements like modals or tooltips.
     *
     * @property backdrop Scrim color used behind dialogs or modals.
     * @property dropdown Background color for dropdowns.
     * @property drag Background color for dragged items.
     * @property floating Background color for floating elements.
     * @property modal Background color for modal dialogs.
     * @property modalSheet Background color for sheets.
     * @property sticky Background color for sticky elements.
     * @property surface Background color for surfaces.
     * @property tooltip Background color for tooltips.
     */
    class Overlay internal constructor(
        val backdrop: Color,
        val dropdown: Color,
        val drag: Color,
        @Deprecated("This token is no longer used in OUDS.")
        val floating: Color,
        @Deprecated("This token is no longer used in OUDS.")
        val modal: Color,
        @Deprecated("This token is no longer used in OUDS.")
        val modalSheet: Color,
        @Deprecated("This token is no longer used in OUDS.")
        val sticky: Color,
        val surface: Color,
        val tooltip: Color
    )

    /**
     * @suppress
     */
    internal class Repository(
        val accent: Accent,
        val info: Info,
        val negative: Negative,
        val neutral: Neutral,
        val opacity: Opacity,
        val positive: Positive,
        val primary: Primary,
        val secondary: Secondary,
        val tertiary: Tertiary,
        val warning: Warning
    ) {
        class Accent(
            val high: Color,
            val higher: Color,
            val highest: Color,
            val low: Color,
            val lower: Color,
            val lowest: Color,
            val medium: Color
        )

        class Info(
            val high: Color,
            val higher: Color,
            val highest: Color,
            val low: Color,
            val lower: Color,
            val lowest: Color,
            val medium: Color
        )

        class Negative(
            val high: Color,
            val higher: Color,
            val highest: Color,
            val low: Color,
            val lower: Color,
            val lowest: Color,
            val medium: Color
        )

        class Neutral(
            val emphasized: Emphasized,
            val muted: Muted
        ) {
            class Emphasized(
                val black: Color,
                val high: Color,
                val higher: Color,
                val highest: Color,
                val low: Color,
                val lower: Color,
                val lowest: Color,
                val medium: Color
            )

            class Muted(
                val high: Color,
                val higher: Color,
                val highest: Color,
                val low: Color,
                val lower: Color,
                val lowest: Color,
                val medium: Color,
                val white: Color
            )
        }

        class Opacity(
            val accent: Accent,
            val black: Black,
            val info: Info,
            val negative: Negative,
            val positive: Positive,
            val primary: Primary,
            val warning: Warning,
            val white: White
        ) {
            class Accent(
                val low: Color,
                val medium: Color,
            )

            class Black(
                val high: Color,
                val higher: Color,
                val highest: Color,
                val low: Color,
                val lower: Color,
                val lowest: Color,
                val medium: Color,
                val mediumHigh: Color,
                val mediumLow: Color,
                val transparent: Color
            )

            class Info(
                val low: Color,
                val medium: Color,
            )

            class Negative(
                val low: Color,
                val medium: Color,
            )

            class Positive(
                val low: Color,
                val medium: Color,
            )

            class Primary(
                val high: Color,
                val higher: Color,
                val highest: Color,
                val low: Color,
                val lower: Color,
                val lowest: Color,
                val medium: Color,
                val transparent: Color
            )

            class Warning(
                val low: Color,
                val medium: Color,
            )

            class White(
                val high: Color,
                val higher: Color,
                val highest: Color,
                val low: Color,
                val lower: Color,
                val lowest: Color,
                val medium: Color,
                val mediumLow: Color,
                val transparent: Color
            )
        }

        class Positive(
            val high: Color,
            val higher: Color,
            val highest: Color,
            val low: Color,
            val lower: Color,
            val lowest: Color,
            val medium: Color
        )

        class Primary(
            val high: Color,
            val higher: Color,
            val highest: Color,
            val low: Color,
            val lower: Color,
            val lowest: Color,
            val medium: Color
        )

        class Secondary(
            val high: Color,
            @Deprecated("Please use higherHigh or higherLow instead.")
            val higher: Color,
            val higherHigh: Color,
            val higherLow: Color,
            val highest: Color,
            val low: Color,
            val lower: Color,
            val lowest: Color,
            val medium: Color
        )

        class Tertiary(
            val high: Color,
            val higher: Color,
            val highest: Color,
            val low: Color,
            val lower: Color,
            val lowest: Color,
            val medium: Color
        )

        class Warning(
            val high: Color,
            val higher: Color,
            val highest: Color,
            val low: Color,
            val lower: Color,
            val lowest: Color,
            val medium: Color
        )
    }

    /**
     * Colors used for surface elements like cards or banners.
     *
     * @property brand Surfaces using brand colors.
     * @property inverseHigh High contrast inverse surface color.
     * @property inverseLow Low contrast inverse surface color.
     * @property primary Primary surface color.
     * @property secondary Secondary surface color.
     * @property status Surfaces using status colors.
     * @property tertiary Tertiary surface color.
     */
    class Surface internal constructor(
        val brand: Brand,
        val inverseHigh: Color,
        val inverseLow: Color,
        val primary: Color,
        val secondary: Color,
        val status: Status,
        val tertiary: Color
    ) {
        /**
         * Surfaces using brand colors.
         *
         * @property primary Primary brand surface.
         * @property secondary Secondary brand surface.
         * @property tertiary Tertiary brand surface.
         */
        class Brand internal constructor(
            val primary: Color,
            val secondary: Color,
            val tertiary: Color
        )

        /**
         * Surfaces using status colors.
         *
         * @property accent Accent status surface colors.
         * @property info Info status surface colors.
         * @property negative Negative/Error status surface colors.
         * @property positive Positive/Success status surface colors.
         * @property warning Warning status surface colors.
         */
        class Status internal constructor(
            val accent: Accent,
            val info: Info,
            val negative: Negative,
            val positive: Positive,
            val warning: Warning
        ) {
            /**
             * Accent status surface colors.
             *
             * @property emphasized Emphasized content color on accent status.
             * @property muted Muted content color on accent status.
             */
            class Accent internal constructor(
                val emphasized: Color,
                val muted: Color
            )

            /**
             * Info status surface colors.
             *
             * @property emphasized Emphasized content color on info status.
             * @property muted Muted content color on info status.
             */
            class Info internal constructor(
                val emphasized: Color,
                val muted: Color
            )

            /**
             * Negative status surface colors.
             *
             * @property emphasized Emphasized content color on negative status.
             * @property muted Muted content color on negative status.
             */
            class Negative internal constructor(
                val emphasized: Color,
                val muted: Color
            )

            /**
             * Positive status surface colors.
             *
             * @property emphasized Emphasized content color on positive status.
             * @property muted Muted content color on positive status.
             */
            class Positive internal constructor(
                val emphasized: Color,
                val muted: Color
            )

            /**
             * Warning status surface colors.
             *
             * @property emphasized Emphasized content color on warning status.
             * @property muted Muted content color on warning status.
             */
            class Warning internal constructor(
                val emphasized: Color,
                val muted: Color
            )
        }
    }

    internal class Modes(
        val navigationBar: OudsColorMode,
        val onBackground: OnBackground,
        val onBrand: OnBrand,
        val onOverlay: OnOverlay,
        val onStatus: OnStatus,
        val onSurface: OnSurface,
    ) {

        class OnBackground(
            val inverseHigh: OudsColorMode,
            val inverseLow: OudsColorMode,
            val primary: OudsColorMode,
            val secondary: OudsColorMode,
            val tertiary: OudsColorMode
        )

        class OnBrand(
            val primary: OudsColorMode,
            val secondary: OudsColorMode,
            val tertiary: OudsColorMode
        )

        class OnOverlay(
            val dropdown: OudsColorMode,
            val surface: OudsColorMode,
            val tooltip: OudsColorMode
        )

        class OnStatus(
            val accent: Accent,
            val info: Info,
            val negative: Negative,
            val positive: Positive,
            val warning: Warning
        ) {
            class Accent(
                val emphasized: OudsColorMode,
                val muted: OudsColorMode
            )

            class Info(
                val emphasized: OudsColorMode,
                val muted: OudsColorMode
            )

            class Negative(
                val emphasized: OudsColorMode,
                val muted: OudsColorMode
            )

            class Positive(
                val emphasized: OudsColorMode,
                val muted: OudsColorMode
            )

            class Warning(
                val emphasized: OudsColorMode,
                val muted: OudsColorMode
            )
        }

        class OnSurface(
            val inverseHigh: OudsColorMode,
            val inverseLow: OudsColorMode,
            val primary: OudsColorMode,
            val secondary: OudsColorMode,
            val tertiary: OudsColorMode
        )
    }
}

internal fun OudsColorSemanticTokens.getLightColorScheme(deprecated: OudsDeprecatedColorSemanticTokens): OudsColorScheme {
    return OudsColorScheme(
        action = with(actionColorTokens) {
            OudsColorScheme.Action(
                disabled = actionDisabledLight,
                negative = OudsColorScheme.Action.Negative(
                    enabled = actionNegativeEnabledLight,
                    focus = actionNegativeFocusLight,
                    hover = actionNegativeHoverLight,
                    loading = actionNegativeLoadingLight,
                    pressed = actionNegativePressedLight,
                ),
                enabled = actionEnabledLight,
                focus = actionFocusLight,
                highlighted = actionHighlightedLight,
                hover = actionHoverLight,
                loading = actionLoadingLight,
                pressed = actionPressedLight,
                readOnly = OudsColorScheme.Action.ReadOnly(
                    primary = actionReadOnlyPrimaryLight,
                    secondary = actionReadOnlySecondaryLight
                ),
                support = OudsColorScheme.Action.Support(
                    disabled = actionSupportDisabledLight,
                    enabled = actionSupportEnabledLight,
                    focus = actionSupportFocusLight,
                    hover = actionSupportHoverLight,
                    loading = actionSupportLoadingLight,
                    pressed = actionSupportPressedLight,
                ),
                selected = actionSelectedLight,
                visited = actionVisitedLight,
            )
        },
        ai = with(aiColorTokens) {
            OudsColorScheme.Ai(
                primary = aiPrimaryLight,
                secondary = aiSecondaryLight,
                tertiary = aiTertiaryLight,
                quaternary = aiQuaternaryLight
            )
        },
        always = alwaysColorScheme,
        background = with(backgroundColorTokens) {
            OudsColorScheme.Background(
                inverseHigh = bgInverseHighLight,
                inverseLow = bgInverseLowLight,
                primary = bgPrimaryLight,
                secondary = bgSecondaryLight,
                tertiary = bgTertiaryLight,
            )
        },
        border = with(borderColorTokens) {
            OudsColorScheme.Border(
                brandPrimary = borderBrandPrimaryLight,
                brandSecondary = borderBrandSecondaryLight,
                brandTertiary = borderBrandTertiaryLight,
                default = borderDefaultLight,
                emphasized = borderEmphasizedLight,
                focus = borderFocusLight,
                focusInset = borderFocusInsetLight,
                minimal = borderMinimalLight,
                muted = borderMutedLight,
                onBrand = OudsColorScheme.Border.OnBrand(
                    primary = borderOnBrandPrimaryLight,
                    secondary = borderOnBrandSecondaryLight,
                    tertiary = borderOnBrandTertiaryLight,
                ),
                status = OudsColorScheme.Border.Status(
                    accent = borderStatusAccentLight,
                    info = borderStatusInfoLight,
                    negative = borderStatusNegativeLight,
                    positive = borderStatusPositiveLight,
                    warning = borderStatusWarningLight,
                ),
            )
        },
        content = with(contentColorTokens) {
            OudsColorScheme.Content(
                brandPrimary = contentBrandPrimaryLight,
                brandSecondary = contentBrandSecondaryLight,
                brandTertiary = contentBrandTertiaryLight,
                default = contentDefaultLight,
                disabled = contentDisabledLight,
                inverse = contentInverseLight,
                muted = contentMutedLight,
                onAction = OudsColorScheme.Content.OnAction(
                    disabled = contentOnActionDisabledLight,
                    enabled = contentOnActionEnabledLight,
                    focus = contentOnActionFocusLight,
                    highlighted = contentOnActionHighlightedLight,
                    hover = contentOnActionHoverLight,
                    loading = contentOnActionLoadingLight,
                    pressed = contentOnActionPressedLight,
                    selected = contentOnActionSelectedLight,
                ),
                onBrand = OudsColorScheme.Content.OnBrand(
                    primary = contentOnBrandPrimaryLight,
                    secondary = contentOnBrandSecondaryLight,
                    tertiary = contentOnBrandTertiaryLight
                ),
                onStatus = OudsColorScheme.Content.OnStatus(
                    positive = OudsColorScheme.Content.OnStatus.Positive(
                        emphasized = contentOnStatusPositiveEmphasizedLight,
                        muted = contentOnStatusPositiveMutedLight
                    ),
                    info = OudsColorScheme.Content.OnStatus.Info(
                        emphasized = contentOnStatusInfoEmphasizedLight,
                        muted = contentOnStatusInfoMutedLight
                    ),
                    warning = OudsColorScheme.Content.OnStatus.Warning(
                        emphasized = contentOnStatusWarningEmphasizedLight,
                        muted = contentOnStatusWarningMutedLight
                    ),
                    negative = OudsColorScheme.Content.OnStatus.Negative(
                        emphasized = contentOnStatusNegativeEmphasizedLight,
                        muted = contentOnStatusNegativeMutedLight
                    ),
                    accent = OudsColorScheme.Content.OnStatus.Accent(
                        emphasized = contentOnStatusAccentEmphasizedLight,
                        muted = contentOnStatusAccentMutedLight
                    )
                ),
                status = OudsColorScheme.Content.Status(
                    accent = contentStatusAccentLight,
                    info = contentStatusInfoLight,
                    inverse = with(deprecated.content) {
                        @Suppress("DEPRECATION") OudsColorScheme.Content.Status.Inverse(
                            info = contentStatusInverseInfoLight,
                            negative = contentStatusInverseNegativeLight,
                            positive = contentStatusInversePositiveLight,
                            warning = contentStatusInverseWarningLight,
                        )
                    },
                    negative = contentStatusNegativeLight,
                    positive = contentStatusPositiveLight,
                    warning = contentStatusWarningLight,
                ),
            )
        },
        opacity = with(opacityColorTokens) {
            OudsColorScheme.Opacity(
                transparent = opacityTransparentLight,
                transparentInverse = @Suppress("DEPRECATION") deprecated.opacity.opacityTransparentInverseLight,
                lowest = opacityLowestLight,
                lower = opacityLowerLight,
            )
        },
        overlay = with(overlayColorTokens) {
            OudsColorScheme.Overlay(
                backdrop = overlayBackdropLight,
                dropdown = overlayDropdownLight,
                drag = overlayDragLight,
                floating = @Suppress("DEPRECATION") overlayStickyLight,
                modal = @Suppress("DEPRECATION") overlayModalSheetLight,
                modalSheet = @Suppress("DEPRECATION") overlayModalSheetLight,
                sticky = @Suppress("DEPRECATION") overlayStickyLight,
                surface = overlaySurfaceLight,
                tooltip = overlayTooltipLight
            )
        },
        repository = repositoryColorScheme,
        surface = with(surfaceColorTokens) {
            OudsColorScheme.Surface(
                brand = OudsColorScheme.Surface.Brand(
                    primary = surfaceBrandPrimaryLight,
                    secondary = surfaceBrandSecondaryLight,
                    tertiary = surfaceBrandTertiaryLight,
                ),
                inverseHigh = surfaceInverseHighLight,
                inverseLow = surfaceInverseLowLight,
                primary = surfacePrimaryLight,
                secondary = surfaceSecondaryLight,
                tertiary = surfaceTertiaryLight,
                status = OudsColorScheme.Surface.Status(
                    accent = OudsColorScheme.Surface.Status.Accent(
                        emphasized = surfaceStatusAccentEmphasizedLight,
                        muted = surfaceStatusAccentMutedLight,
                    ),
                    info = OudsColorScheme.Surface.Status.Info(
                        emphasized = surfaceStatusInfoEmphasizedLight,
                        muted = surfaceStatusInfoMutedLight,
                    ),
                    negative = OudsColorScheme.Surface.Status.Negative(
                        emphasized = surfaceStatusNegativeEmphasizedLight,
                        muted = surfaceStatusNegativeMutedLight,
                    ),
                    positive = OudsColorScheme.Surface.Status.Positive(
                        emphasized = surfaceStatusPositiveEmphasizedLight,
                        muted = surfaceStatusPositiveMutedLight,
                    ),
                    warning = OudsColorScheme.Surface.Status.Warning(
                        emphasized = surfaceStatusWarningEmphasizedLight,
                        muted = surfaceStatusWarningMutedLight,
                    )
                ),
            )
        },
        modes = with(colorModeTokens) {
            OudsColorScheme.Modes(
                navigationBar = OudsColorMode.fromString(navigationBarLight),
                onBackground = OudsColorScheme.Modes.OnBackground(
                    inverseHigh = OudsColorMode.fromString(onBgInverseHighLight),
                    inverseLow = OudsColorMode.fromString(onBgInverseLowLight),
                    primary = OudsColorMode.fromString(onBgPrimaryLight),
                    secondary = OudsColorMode.fromString(onBgSecondaryLight),
                    tertiary = OudsColorMode.fromString(onBgTertiaryLight)
                ),
                onBrand = OudsColorScheme.Modes.OnBrand(
                    primary = OudsColorMode.fromString(onBrandPrimaryLight),
                    secondary = OudsColorMode.fromString(onBrandSecondaryLight),
                    tertiary = OudsColorMode.fromString(onBrandTertiaryLight)
                ),
                onOverlay = OudsColorScheme.Modes.OnOverlay(
                    dropdown = OudsColorMode.fromString(onOverlayDropdownLight),
                    surface = OudsColorMode.fromString(onOverlaySurfaceLight),
                    tooltip = OudsColorMode.fromString(onOverlayTooltipLight)
                ),
                onStatus = OudsColorScheme.Modes.OnStatus(
                    accent = OudsColorScheme.Modes.OnStatus.Accent(
                        emphasized = OudsColorMode.fromString(onStatusAccentEmphasizedLight),
                        muted = OudsColorMode.fromString(onStatusAccentMutedLight)
                    ),
                    info = OudsColorScheme.Modes.OnStatus.Info(
                        emphasized = OudsColorMode.fromString(onStatusInfoEmphasizedLight),
                        muted = OudsColorMode.fromString(onStatusInfoMutedLight)
                    ),
                    negative = OudsColorScheme.Modes.OnStatus.Negative(
                        emphasized = OudsColorMode.fromString(onStatusNegativeEmphasizedLight),
                        muted = OudsColorMode.fromString(onStatusNegativeMutedLight)
                    ),
                    positive = OudsColorScheme.Modes.OnStatus.Positive(
                        emphasized = OudsColorMode.fromString(onStatusPositiveEmphasizedLight),
                        muted = OudsColorMode.fromString(onStatusPositiveMutedLight)
                    ),
                    warning = OudsColorScheme.Modes.OnStatus.Warning(
                        emphasized = OudsColorMode.fromString(onStatusWarningEmphasizedLight),
                        muted = OudsColorMode.fromString(onStatusWarningMutedLight)
                    )
                ),
                onSurface = OudsColorScheme.Modes.OnSurface(
                    inverseHigh = OudsColorMode.fromString(onSurfaceInverseHighLight),
                    inverseLow = OudsColorMode.fromString(onSurfaceInverseLowLight),
                    primary = OudsColorMode.fromString(onSurfacePrimaryLight),
                    secondary = OudsColorMode.fromString(onSurfaceSecondaryLight),
                    tertiary = OudsColorMode.fromString(onSurfaceTertiaryLight)
                )
            )
        }
    )
}

internal fun OudsColorSemanticTokens.getDarkColorScheme(deprecated: OudsDeprecatedColorSemanticTokens): OudsColorScheme {
    return OudsColorScheme(
        action = with(actionColorTokens) {
            OudsColorScheme.Action(
                disabled = actionDisabledDark,
                negative = OudsColorScheme.Action.Negative(
                    enabled = actionNegativeEnabledDark,
                    focus = actionNegativeFocusDark,
                    hover = actionNegativeHoverDark,
                    loading = actionNegativeLoadingDark,
                    pressed = actionNegativePressedDark,
                ),
                enabled = actionEnabledDark,
                focus = actionFocusDark,
                highlighted = actionHighlightedDark,
                hover = actionHoverDark,
                loading = actionLoadingDark,
                pressed = actionPressedDark,
                readOnly = OudsColorScheme.Action.ReadOnly(
                    primary = actionReadOnlyPrimaryDark,
                    secondary = actionReadOnlySecondaryDark
                ),
                support = OudsColorScheme.Action.Support(
                    disabled = actionSupportDisabledDark,
                    enabled = actionSupportEnabledDark,
                    focus = actionSupportFocusDark,
                    hover = actionSupportHoverDark,
                    loading = actionSupportLoadingDark,
                    pressed = actionSupportPressedDark,
                ),
                selected = actionSelectedDark,
                visited = actionVisitedDark,
            )
        },
        ai = with(aiColorTokens) {
            OudsColorScheme.Ai(
                primary = aiPrimaryDark,
                secondary = aiSecondaryDark,
                tertiary = aiTertiaryDark,
                quaternary = aiQuaternaryDark
            )
        },
        always = alwaysColorScheme,
        background = with(backgroundColorTokens) {
            OudsColorScheme.Background(
                inverseHigh = bgInverseHighDark,
                inverseLow = bgInverseLowDark,
                primary = bgPrimaryDark,
                secondary = bgSecondaryDark,
                tertiary = bgTertiaryDark,
            )
        },
        border = with(borderColorTokens) {
            OudsColorScheme.Border(
                brandPrimary = borderBrandPrimaryDark,
                brandSecondary = borderBrandSecondaryDark,
                brandTertiary = borderBrandTertiaryDark,
                default = borderDefaultDark,
                emphasized = borderEmphasizedDark,
                focus = borderFocusDark,
                focusInset = borderFocusInsetDark,
                minimal = borderMinimalDark,
                muted = borderMutedDark,
                onBrand = OudsColorScheme.Border.OnBrand(
                    primary = borderOnBrandPrimaryDark,
                    secondary = borderOnBrandSecondaryDark,
                    tertiary = borderOnBrandTertiaryDark,
                ),
                status = OudsColorScheme.Border.Status(
                    accent = borderStatusAccentDark,
                    info = borderStatusInfoDark,
                    negative = borderStatusNegativeDark,
                    positive = borderStatusPositiveDark,
                    warning = borderStatusWarningDark,
                ),
            )
        },
        content = with(contentColorTokens) {
            OudsColorScheme.Content(
                brandPrimary = contentBrandPrimaryDark,
                brandSecondary = contentBrandSecondaryDark,
                brandTertiary = contentBrandTertiaryDark,
                default = contentDefaultDark,
                disabled = contentDisabledDark,
                inverse = contentInverseDark,
                muted = contentMutedDark,
                onAction = OudsColorScheme.Content.OnAction(
                    disabled = contentOnActionDisabledDark,
                    enabled = contentOnActionEnabledDark,
                    focus = contentOnActionFocusDark,
                    highlighted = contentOnActionHighlightedDark,
                    hover = contentOnActionHoverDark,
                    loading = contentOnActionLoadingDark,
                    pressed = contentOnActionPressedDark,
                    selected = contentOnActionSelectedDark,
                ),
                onBrand = OudsColorScheme.Content.OnBrand(
                    primary = contentOnBrandPrimaryDark,
                    secondary = contentOnBrandSecondaryDark,
                    tertiary = contentOnBrandTertiaryDark,
                ),
                onStatus = OudsColorScheme.Content.OnStatus(
                    accent = OudsColorScheme.Content.OnStatus.Accent(
                        emphasized = contentOnStatusAccentEmphasizedDark,
                        muted = contentOnStatusAccentMutedDark
                    ),
                    info = OudsColorScheme.Content.OnStatus.Info(
                        emphasized = contentOnStatusInfoEmphasizedDark,
                        muted = contentOnStatusInfoMutedDark
                    ),
                    negative = OudsColorScheme.Content.OnStatus.Negative(
                        emphasized = contentOnStatusNegativeEmphasizedDark,
                        muted = contentOnStatusNegativeMutedDark
                    ),
                    positive = OudsColorScheme.Content.OnStatus.Positive(
                        emphasized = contentOnStatusPositiveEmphasizedDark,
                        muted = contentOnStatusPositiveMutedDark
                    ),
                    warning = OudsColorScheme.Content.OnStatus.Warning(
                        emphasized = contentOnStatusWarningEmphasizedDark,
                        muted = contentOnStatusWarningMutedDark
                    )
                ),
                status = OudsColorScheme.Content.Status(
                    accent = contentStatusAccentDark,
                    info = contentStatusInfoDark,
                    inverse = with(deprecated.content) {
                        @Suppress("DEPRECATION") OudsColorScheme.Content.Status.Inverse(
                            info = contentStatusInverseInfoDark,
                            negative = contentStatusInverseNegativeDark,
                            positive = contentStatusInversePositiveDark,
                            warning = contentStatusInverseWarningDark,
                        )
                    },
                    negative = contentStatusNegativeDark,
                    positive = contentStatusPositiveDark,
                    warning = contentStatusWarningDark,
                ),
            )
        },
        opacity = with(opacityColorTokens) {
            OudsColorScheme.Opacity(
                transparent = opacityTransparentDark,
                transparentInverse = @Suppress("DEPRECATION") deprecated.opacity.opacityTransparentInverseDark,
                lowest = opacityLowestDark,
                lower = opacityLowerDark,
            )
        },
        overlay = with(overlayColorTokens) {
            OudsColorScheme.Overlay(
                backdrop = overlayBackdropDark,
                dropdown = overlayDropdownDark,
                drag = overlayDragDark,
                floating = @Suppress("DEPRECATION") overlayStickyDark,
                modal = @Suppress("DEPRECATION") overlayModalSheetDark,
                modalSheet = @Suppress("DEPRECATION") overlayModalSheetDark,
                sticky = @Suppress("DEPRECATION") overlayStickyDark,
                surface = overlaySurfaceDark,
                tooltip = overlayTooltipDark,
            )
        },
        repository = repositoryColorScheme,
        surface = with(surfaceColorTokens) {
            OudsColorScheme.Surface(
                brand = OudsColorScheme.Surface.Brand(
                    primary = surfaceBrandPrimaryDark,
                    secondary = surfaceBrandSecondaryDark,
                    tertiary = surfaceBrandTertiaryDark,
                ),
                inverseHigh = surfaceInverseHighDark,
                inverseLow = surfaceInverseLowDark,
                primary = surfacePrimaryDark,
                secondary = surfaceSecondaryDark,
                tertiary = surfaceTertiaryDark,
                status = OudsColorScheme.Surface.Status(
                    accent = OudsColorScheme.Surface.Status.Accent(
                        emphasized = surfaceStatusAccentEmphasizedDark,
                        muted = surfaceStatusAccentMutedDark,
                    ),
                    info = OudsColorScheme.Surface.Status.Info(
                        emphasized = surfaceStatusInfoEmphasizedDark,
                        muted = surfaceStatusInfoMutedDark,
                    ),
                    negative = OudsColorScheme.Surface.Status.Negative(
                        emphasized = surfaceStatusNegativeEmphasizedDark,
                        muted = surfaceStatusNegativeMutedDark,
                    ),
                    positive = OudsColorScheme.Surface.Status.Positive(
                        emphasized = surfaceStatusPositiveEmphasizedDark,
                        muted = surfaceStatusPositiveMutedDark,
                    ),
                    warning = OudsColorScheme.Surface.Status.Warning(
                        emphasized = surfaceStatusWarningEmphasizedDark,
                        muted = surfaceStatusWarningMutedDark,
                    )
                ),
            )
        },
        modes = with(colorModeTokens) {
            OudsColorScheme.Modes(
                navigationBar = OudsColorMode.fromString(navigationBarDark),
                onBackground = OudsColorScheme.Modes.OnBackground(
                    inverseHigh = OudsColorMode.fromString(onBgInverseHighDark),
                    inverseLow = OudsColorMode.fromString(onBgInverseLowDark),
                    primary = OudsColorMode.fromString(onBgPrimaryDark),
                    secondary = OudsColorMode.fromString(onBgSecondaryDark),
                    tertiary = OudsColorMode.fromString(onBgTertiaryDark)
                ),
                onBrand = OudsColorScheme.Modes.OnBrand(
                    primary = OudsColorMode.fromString(onBrandPrimaryDark),
                    secondary = OudsColorMode.fromString(onBrandSecondaryDark),
                    tertiary = OudsColorMode.fromString(onBrandTertiaryDark)
                ),
                onOverlay = OudsColorScheme.Modes.OnOverlay(
                    dropdown = OudsColorMode.fromString(onOverlayDropdownDark),
                    surface = OudsColorMode.fromString(onOverlaySurfaceDark),
                    tooltip = OudsColorMode.fromString(onOverlayTooltipDark)

                ),
                onStatus = OudsColorScheme.Modes.OnStatus(
                    accent = OudsColorScheme.Modes.OnStatus.Accent(
                        emphasized = OudsColorMode.fromString(onStatusAccentEmphasizedDark),
                        muted = OudsColorMode.fromString(onStatusAccentMutedDark)
                    ),
                    info = OudsColorScheme.Modes.OnStatus.Info(
                        emphasized = OudsColorMode.fromString(onStatusInfoEmphasizedDark),
                        muted = OudsColorMode.fromString(onStatusInfoMutedDark)
                    ),
                    negative = OudsColorScheme.Modes.OnStatus.Negative(
                        emphasized = OudsColorMode.fromString(onStatusNegativeEmphasizedDark),
                        muted = OudsColorMode.fromString(onStatusNegativeMutedDark)
                    ),
                    positive = OudsColorScheme.Modes.OnStatus.Positive(
                        emphasized = OudsColorMode.fromString(onStatusPositiveEmphasizedDark),
                        muted = OudsColorMode.fromString(onStatusPositiveMutedDark)
                    ),
                    warning = OudsColorScheme.Modes.OnStatus.Warning(
                        emphasized = OudsColorMode.fromString(onStatusWarningEmphasizedDark),
                        muted = OudsColorMode.fromString(onStatusWarningMutedDark)
                    )
                ),
                onSurface = OudsColorScheme.Modes.OnSurface(
                    inverseHigh = OudsColorMode.fromString(onSurfaceInverseHighDark),
                    inverseLow = OudsColorMode.fromString(onSurfaceInverseLowDark),
                    primary = OudsColorMode.fromString(onSurfacePrimaryDark),
                    secondary = OudsColorMode.fromString(onSurfaceSecondaryDark),
                    tertiary = OudsColorMode.fromString(onSurfaceTertiaryDark)
                )
            )
        }
    )
}

// Always colors are the same in Light & Dark modes
private val OudsColorSemanticTokens.alwaysColorScheme: OudsColorScheme.Always
    get() = with(alwaysColorTokens) {
        OudsColorScheme.Always(
            black = alwaysBlack,
            onBlack = alwaysOnBlack,
            onWhite = alwaysOnWhite,
            white = alwaysWhite,
        )
    }

// Repository colors are the same in Light & Dark modes
private val OudsColorSemanticTokens.repositoryColorScheme: OudsColorScheme.Repository
    get() = with(repositoryColorTokens) {
        OudsColorScheme.Repository(
            accent = OudsColorScheme.Repository.Accent(
                high = repositoryAccentHigh,
                higher = repositoryAccentHigher,
                highest = repositoryAccentHighest,
                low = repositoryAccentLow,
                lower = repositoryAccentLower,
                lowest = repositoryAccentLowest,
                medium = repositoryAccentMedium,
            ),
            info = OudsColorScheme.Repository.Info(
                high = repositoryInfoHigh,
                higher = repositoryInfoHigher,
                highest = repositoryInfoHighest,
                low = repositoryInfoLow,
                lower = repositoryInfoLower,
                lowest = repositoryInfoLowest,
                medium = repositoryInfoMedium,
            ),
            negative = OudsColorScheme.Repository.Negative(
                high = repositoryNegativeHigh,
                higher = repositoryNegativeHigher,
                highest = repositoryNegativeHighest,
                low = repositoryNegativeLow,
                lower = repositoryNegativeLower,
                lowest = repositoryNegativeLowest,
                medium = repositoryNegativeMedium,
            ),
            neutral = OudsColorScheme.Repository.Neutral(
                emphasized = OudsColorScheme.Repository.Neutral.Emphasized(
                    black = repositoryNeutralEmphasizedBlack,
                    high = repositoryNeutralEmphasizedHigh,
                    higher = repositoryNeutralEmphasizedHigher,
                    highest = repositoryNeutralEmphasizedHighest,
                    low = repositoryNeutralEmphasizedLow,
                    lower = repositoryNeutralEmphasizedLower,
                    lowest = repositoryNeutralEmphasizedLowest,
                    medium = repositoryNeutralEmphasizedMedium
                ),
                muted = OudsColorScheme.Repository.Neutral.Muted(
                    high = repositoryNeutralMutedHigh,
                    higher = repositoryNeutralMutedHigher,
                    highest = repositoryNeutralMutedHighest,
                    low = repositoryNeutralMutedLow,
                    lower = repositoryNeutralMutedLower,
                    lowest = repositoryNeutralMutedLowest,
                    medium = repositoryNeutralMutedMedium,
                    white = repositoryNeutralMutedWhite,
                )
            ),
            opacity = OudsColorScheme.Repository.Opacity(
                accent = OudsColorScheme.Repository.Opacity.Accent(
                    low = repositoryOpacityAccentLow,
                    medium = repositoryOpacityAccentMedium,
                ),
                black = OudsColorScheme.Repository.Opacity.Black(
                    high = repositoryOpacityBlackHigh,
                    higher = repositoryOpacityBlackHigher,
                    highest = repositoryOpacityBlackHighest,
                    low = repositoryOpacityBlackLow,
                    lower = repositoryOpacityBlackLower,
                    lowest = repositoryOpacityBlackLowest,
                    medium = repositoryOpacityBlackMedium,
                    mediumHigh = repositoryOpacityBlackMediumHigh,
                    mediumLow = repositoryOpacityBlackMediumLow,
                    transparent = repositoryOpacityBlackTransparent,
                ),
                info = OudsColorScheme.Repository.Opacity.Info(
                    low = repositoryOpacityInfoLow,
                    medium = repositoryOpacityInfoMedium,
                ),
                negative = OudsColorScheme.Repository.Opacity.Negative(
                    low = repositoryOpacityNegativeLow,
                    medium = repositoryOpacityNegativeMedium,
                ),
                positive = OudsColorScheme.Repository.Opacity.Positive(
                    low = repositoryOpacityPositiveLow,
                    medium = repositoryOpacityPositiveMedium,
                ),
                primary = OudsColorScheme.Repository.Opacity.Primary(
                    high = repositoryOpacityPrimaryHigh,
                    higher = repositoryOpacityPrimaryHigher,
                    highest = repositoryOpacityPrimaryHighest,
                    low = repositoryOpacityPrimaryLow,
                    lower = repositoryOpacityPrimaryLower,
                    lowest = repositoryOpacityPrimaryLowest,
                    medium = repositoryOpacityPrimaryMedium,
                    transparent = repositoryOpacityPrimaryTransparent,
                ),
                warning = OudsColorScheme.Repository.Opacity.Warning(
                    low = repositoryOpacityWarningLow,
                    medium = repositoryOpacityWarningMedium,
                ),
                white = OudsColorScheme.Repository.Opacity.White(
                    high = repositoryOpacityWhiteHigh,
                    higher = repositoryOpacityWhiteHigher,
                    highest = repositoryOpacityWhiteHighest,
                    low = repositoryOpacityWhiteLow,
                    lower = repositoryOpacityWhiteLower,
                    lowest = repositoryOpacityWhiteLowest,
                    medium = repositoryOpacityWhiteMedium,
                    mediumLow = repositoryOpacityWhiteMediumLow,
                    transparent = repositoryOpacityWhiteTransparent,
                ),
            ),
            positive = OudsColorScheme.Repository.Positive(
                high = repositoryPositiveHigh,
                higher = repositoryPositiveHigher,
                highest = repositoryPositiveHighest,
                low = repositoryPositiveLow,
                lower = repositoryPositiveLower,
                lowest = repositoryPositiveLowest,
                medium = repositoryPositiveMedium,
            ),
            primary = OudsColorScheme.Repository.Primary(
                high = repositoryPrimaryHigh,
                higher = repositoryPrimaryHigher,
                highest = repositoryPrimaryHighest,
                low = repositoryPrimaryLow,
                lower = repositoryPrimaryLower,
                lowest = repositoryPrimaryLowest,
                medium = repositoryPrimaryMedium,
            ),
            secondary = OudsColorScheme.Repository.Secondary(
                high = repositorySecondaryHigh,
                higher = repositorySecondaryHigherHigh,
                higherHigh = repositorySecondaryHigherHigh,
                higherLow = repositorySecondaryHigherLow,
                highest = repositorySecondaryHighest,
                low = repositorySecondaryLow,
                lower = repositorySecondaryLower,
                lowest = repositorySecondaryLowest,
                medium = repositorySecondaryMedium,
            ),
            tertiary = OudsColorScheme.Repository.Tertiary(
                high = repositoryTertiaryHigh,
                higher = repositoryTertiaryHigher,
                highest = repositoryTertiaryHighest,
                low = repositoryTertiaryLow,
                lower = repositoryTertiaryLower,
                lowest = repositoryTertiaryLowest,
                medium = repositoryTertiaryMedium,
            ),
            warning = OudsColorScheme.Repository.Warning(
                high = repositoryWarningHigh,
                higher = repositoryWarningHigher,
                highest = repositoryWarningHighest,
                low = repositoryWarningLow,
                lower = repositoryWarningLower,
                lowest = repositoryWarningLowest,
                medium = repositoryWarningMedium,
            ),
        )
    }

@Stable
private fun OudsColorScheme.fromToken(token: OudsColorKeyToken.Action): Color {
    return with(action) {
        when (token) {
            OudsColorKeyToken.Action.Disabled -> disabled
            OudsColorKeyToken.Action.Enabled -> enabled
            OudsColorKeyToken.Action.Focus -> focus
            OudsColorKeyToken.Action.Highlighted -> highlighted
            OudsColorKeyToken.Action.Hover -> hover
            OudsColorKeyToken.Action.Loading -> loading
            OudsColorKeyToken.Action.Negative.Enabled -> negative.enabled
            OudsColorKeyToken.Action.Negative.Focus -> negative.focus
            OudsColorKeyToken.Action.Negative.Hover -> negative.hover
            OudsColorKeyToken.Action.Negative.Loading -> negative.loading
            OudsColorKeyToken.Action.Negative.Pressed -> negative.pressed
            OudsColorKeyToken.Action.Pressed -> pressed
            OudsColorKeyToken.Action.ReadOnlyPrimary -> readOnly.primary
            OudsColorKeyToken.Action.ReadOnlySecondary -> readOnly.secondary
            OudsColorKeyToken.Action.Selected -> selected
            OudsColorKeyToken.Action.Support.Disabled -> support.disabled
            OudsColorKeyToken.Action.Support.Enabled -> support.enabled
            OudsColorKeyToken.Action.Support.Focus -> support.focus
            OudsColorKeyToken.Action.Support.Hover -> support.hover
            OudsColorKeyToken.Action.Support.Loading -> support.loading
            OudsColorKeyToken.Action.Support.Pressed -> support.pressed
            OudsColorKeyToken.Action.Visited -> visited
        }
    }
}

@Stable
private fun OudsColorScheme.fromToken(token: OudsColorKeyToken.Ai): Color {
    return with(ai) {
        when (token) {
            OudsColorKeyToken.Ai.Primary -> primary
            OudsColorKeyToken.Ai.Quaternary -> quaternary
            OudsColorKeyToken.Ai.Secondary -> secondary
            OudsColorKeyToken.Ai.Tertiary -> tertiary
        }
    }
}

@Stable
private fun OudsColorScheme.fromToken(token: OudsColorKeyToken.Always): Color {
    return with(always) {
        when (token) {
            OudsColorKeyToken.Always.Black -> black
            OudsColorKeyToken.Always.OnBlack -> onBlack
            OudsColorKeyToken.Always.OnWhite -> onWhite
            OudsColorKeyToken.Always.White -> white
        }
    }
}

@Stable
private fun OudsColorScheme.fromToken(token: OudsColorKeyToken.Background): Color {
    return with(background) {
        when (token) {
            OudsColorKeyToken.Background.InverseLow -> inverseLow
            OudsColorKeyToken.Background.InverseHigh -> inverseHigh
            OudsColorKeyToken.Background.Primary -> primary
            OudsColorKeyToken.Background.Secondary -> secondary
            OudsColorKeyToken.Background.Tertiary -> tertiary
        }
    }
}

@Stable
private fun OudsColorScheme.fromToken(token: OudsColorKeyToken.Border): Color {
    return with(border) {
        when (token) {
            OudsColorKeyToken.Border.BrandPrimary -> brandPrimary
            OudsColorKeyToken.Border.BrandSecondary -> brandSecondary
            OudsColorKeyToken.Border.BrandTertiary -> brandTertiary
            OudsColorKeyToken.Border.Default -> default
            OudsColorKeyToken.Border.Emphasized -> emphasized
            OudsColorKeyToken.Border.Focus -> focus
            OudsColorKeyToken.Border.FocusInset -> focusInset
            OudsColorKeyToken.Border.Minimal -> minimal
            OudsColorKeyToken.Border.Muted -> muted
            OudsColorKeyToken.Border.OnBrand.Primary -> onBrand.primary
            OudsColorKeyToken.Border.OnBrand.Secondary -> onBrand.secondary
            OudsColorKeyToken.Border.OnBrand.Tertiary -> onBrand.tertiary
            OudsColorKeyToken.Border.Status.Accent -> status.accent
            OudsColorKeyToken.Border.Status.Info -> status.info
            OudsColorKeyToken.Border.Status.Negative -> status.negative
            OudsColorKeyToken.Border.Status.Positive -> status.positive
            OudsColorKeyToken.Border.Status.Warning -> status.warning
        }
    }
}

@Stable
private fun OudsColorScheme.fromToken(token: OudsColorKeyToken.Content): Color {
    return with(content) {
        when (token) {
            OudsColorKeyToken.Content.BrandPrimary -> brandPrimary
            OudsColorKeyToken.Content.BrandSecondary -> brandSecondary
            OudsColorKeyToken.Content.BrandTertiary -> brandTertiary
            OudsColorKeyToken.Content.Default -> default
            OudsColorKeyToken.Content.Disabled -> disabled
            OudsColorKeyToken.Content.Inverse -> inverse
            OudsColorKeyToken.Content.Muted -> muted
            OudsColorKeyToken.Content.OnAction.Disabled -> onAction.disabled
            OudsColorKeyToken.Content.OnAction.Enabled -> onAction.enabled
            OudsColorKeyToken.Content.OnAction.Focus -> onAction.focus
            OudsColorKeyToken.Content.OnAction.Highlighted -> onAction.highlighted
            OudsColorKeyToken.Content.OnAction.Hover -> onAction.hover
            OudsColorKeyToken.Content.OnAction.Loading -> onAction.loading
            OudsColorKeyToken.Content.OnAction.Pressed -> onAction.pressed
            OudsColorKeyToken.Content.OnAction.Selected -> onAction.selected
            OudsColorKeyToken.Content.OnBrand.Primary -> onBrand.primary
            OudsColorKeyToken.Content.OnBrand.Secondary -> onBrand.secondary
            OudsColorKeyToken.Content.OnBrand.Tertiary -> onBrand.tertiary
            OudsColorKeyToken.Content.OnStatus.Positive.Emphasized -> onStatus.positive.emphasized
            OudsColorKeyToken.Content.OnStatus.Positive.Muted -> onStatus.positive.muted
            OudsColorKeyToken.Content.OnStatus.Info.Emphasized -> onStatus.info.emphasized
            OudsColorKeyToken.Content.OnStatus.Info.Muted -> onStatus.info.muted
            OudsColorKeyToken.Content.OnStatus.Warning.Emphasized -> onStatus.warning.emphasized
            OudsColorKeyToken.Content.OnStatus.Warning.Muted -> onStatus.warning.muted
            OudsColorKeyToken.Content.OnStatus.Negative.Emphasized -> onStatus.negative.emphasized
            OudsColorKeyToken.Content.OnStatus.Negative.Muted -> onStatus.negative.muted
            OudsColorKeyToken.Content.OnStatus.Accent.Emphasized -> onStatus.accent.emphasized
            OudsColorKeyToken.Content.OnStatus.Accent.Muted -> onStatus.accent.muted
            OudsColorKeyToken.Content.Status.Accent -> status.accent
            OudsColorKeyToken.Content.Status.Info -> status.info
            OudsColorKeyToken.Content.Status.Negative -> status.negative
            OudsColorKeyToken.Content.Status.Positive -> status.positive
            OudsColorKeyToken.Content.Status.Warning -> status.warning
        }
    }
}

@Stable
private fun OudsColorScheme.fromToken(token: OudsColorKeyToken.Repository): Color {
    return with(repository) {
        when (token) {
            OudsColorKeyToken.Repository.Accent.High -> accent.high
            OudsColorKeyToken.Repository.Accent.Higher -> accent.higher
            OudsColorKeyToken.Repository.Accent.Highest -> accent.highest
            OudsColorKeyToken.Repository.Accent.Low -> accent.low
            OudsColorKeyToken.Repository.Accent.Lower -> accent.lower
            OudsColorKeyToken.Repository.Accent.Lowest -> accent.lowest
            OudsColorKeyToken.Repository.Accent.Medium -> accent.medium
            OudsColorKeyToken.Repository.Info.High -> info.high
            OudsColorKeyToken.Repository.Info.Higher -> info.higher
            OudsColorKeyToken.Repository.Info.Highest -> info.highest
            OudsColorKeyToken.Repository.Info.Low -> info.low
            OudsColorKeyToken.Repository.Info.Lower -> info.lower
            OudsColorKeyToken.Repository.Info.Lowest -> info.lowest
            OudsColorKeyToken.Repository.Info.Medium -> info.medium
            OudsColorKeyToken.Repository.Negative.High -> negative.high
            OudsColorKeyToken.Repository.Negative.Higher -> negative.higher
            OudsColorKeyToken.Repository.Negative.Highest -> negative.highest
            OudsColorKeyToken.Repository.Negative.Low -> negative.low
            OudsColorKeyToken.Repository.Negative.Lower -> negative.lower
            OudsColorKeyToken.Repository.Negative.Lowest -> negative.lowest
            OudsColorKeyToken.Repository.Negative.Medium -> negative.medium
            OudsColorKeyToken.Repository.Neutral.Emphasized.Black -> neutral.emphasized.black
            OudsColorKeyToken.Repository.Neutral.Emphasized.High -> neutral.emphasized.high
            OudsColorKeyToken.Repository.Neutral.Emphasized.Higher -> neutral.emphasized.higher
            OudsColorKeyToken.Repository.Neutral.Emphasized.Highest -> neutral.emphasized.highest
            OudsColorKeyToken.Repository.Neutral.Emphasized.Low -> neutral.emphasized.low
            OudsColorKeyToken.Repository.Neutral.Emphasized.Lower -> neutral.emphasized.lower
            OudsColorKeyToken.Repository.Neutral.Emphasized.Lowest -> neutral.emphasized.lowest
            OudsColorKeyToken.Repository.Neutral.Emphasized.Medium -> neutral.emphasized.medium
            OudsColorKeyToken.Repository.Neutral.Muted.High -> neutral.muted.high
            OudsColorKeyToken.Repository.Neutral.Muted.Higher -> neutral.muted.higher
            OudsColorKeyToken.Repository.Neutral.Muted.Highest -> neutral.muted.highest
            OudsColorKeyToken.Repository.Neutral.Muted.Low -> neutral.muted.low
            OudsColorKeyToken.Repository.Neutral.Muted.Lower -> neutral.muted.lower
            OudsColorKeyToken.Repository.Neutral.Muted.Lowest -> neutral.muted.lowest
            OudsColorKeyToken.Repository.Neutral.Muted.Medium -> neutral.muted.medium
            OudsColorKeyToken.Repository.Neutral.Muted.White -> neutral.muted.white
            OudsColorKeyToken.Repository.Opacity.Accent.Low -> opacity.accent.low
            OudsColorKeyToken.Repository.Opacity.Accent.Medium -> opacity.accent.medium
            OudsColorKeyToken.Repository.Opacity.Black.High -> opacity.black.high
            OudsColorKeyToken.Repository.Opacity.Black.Higher -> opacity.black.higher
            OudsColorKeyToken.Repository.Opacity.Black.Highest -> opacity.black.highest
            OudsColorKeyToken.Repository.Opacity.Black.Low -> opacity.black.low
            OudsColorKeyToken.Repository.Opacity.Black.Lower -> opacity.black.lower
            OudsColorKeyToken.Repository.Opacity.Black.Lowest -> opacity.black.lowest
            OudsColorKeyToken.Repository.Opacity.Black.Medium -> opacity.black.medium
            OudsColorKeyToken.Repository.Opacity.Black.MediumHigh -> opacity.black.mediumHigh
            OudsColorKeyToken.Repository.Opacity.Black.MediumLow -> opacity.black.mediumLow
            OudsColorKeyToken.Repository.Opacity.Black.Transparent -> opacity.black.transparent
            OudsColorKeyToken.Repository.Opacity.Info.Low -> opacity.info.low
            OudsColorKeyToken.Repository.Opacity.Info.Medium -> opacity.info.medium
            OudsColorKeyToken.Repository.Opacity.Negative.Low -> opacity.negative.low
            OudsColorKeyToken.Repository.Opacity.Negative.Medium -> opacity.negative.medium
            OudsColorKeyToken.Repository.Opacity.Positive.Low -> opacity.positive.low
            OudsColorKeyToken.Repository.Opacity.Positive.Medium -> opacity.positive.medium
            OudsColorKeyToken.Repository.Opacity.Primary.High -> opacity.primary.high
            OudsColorKeyToken.Repository.Opacity.Primary.Higher -> opacity.primary.higher
            OudsColorKeyToken.Repository.Opacity.Primary.Highest -> opacity.primary.highest
            OudsColorKeyToken.Repository.Opacity.Primary.Low -> opacity.primary.low
            OudsColorKeyToken.Repository.Opacity.Primary.Lower -> opacity.primary.lower
            OudsColorKeyToken.Repository.Opacity.Primary.Lowest -> opacity.primary.lowest
            OudsColorKeyToken.Repository.Opacity.Primary.Medium -> opacity.primary.medium
            OudsColorKeyToken.Repository.Opacity.Primary.Transparent -> opacity.primary.transparent
            OudsColorKeyToken.Repository.Opacity.Warning.Low -> opacity.warning.low
            OudsColorKeyToken.Repository.Opacity.Warning.Medium -> opacity.warning.medium
            OudsColorKeyToken.Repository.Opacity.White.High -> opacity.white.high
            OudsColorKeyToken.Repository.Opacity.White.Higher -> opacity.white.higher
            OudsColorKeyToken.Repository.Opacity.White.Highest -> opacity.white.highest
            OudsColorKeyToken.Repository.Opacity.White.Low -> opacity.white.low
            OudsColorKeyToken.Repository.Opacity.White.Lower -> opacity.white.lower
            OudsColorKeyToken.Repository.Opacity.White.Lowest -> opacity.white.lowest
            OudsColorKeyToken.Repository.Opacity.White.Medium -> opacity.white.medium
            OudsColorKeyToken.Repository.Opacity.White.MediumLow -> opacity.white.mediumLow
            OudsColorKeyToken.Repository.Opacity.White.Transparent -> opacity.white.transparent
            OudsColorKeyToken.Repository.Positive.High -> positive.high
            OudsColorKeyToken.Repository.Positive.Higher -> positive.higher
            OudsColorKeyToken.Repository.Positive.Highest -> positive.highest
            OudsColorKeyToken.Repository.Positive.Low -> positive.low
            OudsColorKeyToken.Repository.Positive.Lower -> positive.lower
            OudsColorKeyToken.Repository.Positive.Lowest -> positive.lowest
            OudsColorKeyToken.Repository.Positive.Medium -> positive.medium
            OudsColorKeyToken.Repository.Primary.High -> primary.high
            OudsColorKeyToken.Repository.Primary.Higher -> primary.higher
            OudsColorKeyToken.Repository.Primary.Highest -> primary.highest
            OudsColorKeyToken.Repository.Primary.Low -> primary.low
            OudsColorKeyToken.Repository.Primary.Lower -> primary.lower
            OudsColorKeyToken.Repository.Primary.Lowest -> primary.lowest
            OudsColorKeyToken.Repository.Primary.Medium -> primary.medium
            OudsColorKeyToken.Repository.Secondary.High -> secondary.high
            OudsColorKeyToken.Repository.Secondary.HigherHigh -> secondary.higherHigh
            OudsColorKeyToken.Repository.Secondary.HigherLow -> secondary.higherLow
            OudsColorKeyToken.Repository.Secondary.Highest -> secondary.highest
            OudsColorKeyToken.Repository.Secondary.Low -> secondary.low
            OudsColorKeyToken.Repository.Secondary.Lower -> secondary.lower
            OudsColorKeyToken.Repository.Secondary.Lowest -> secondary.lowest
            OudsColorKeyToken.Repository.Secondary.Medium -> secondary.medium
            OudsColorKeyToken.Repository.Tertiary.High -> tertiary.high
            OudsColorKeyToken.Repository.Tertiary.Higher -> tertiary.higher
            OudsColorKeyToken.Repository.Tertiary.Highest -> tertiary.highest
            OudsColorKeyToken.Repository.Tertiary.Low -> tertiary.low
            OudsColorKeyToken.Repository.Tertiary.Lower -> tertiary.lower
            OudsColorKeyToken.Repository.Tertiary.Lowest -> tertiary.lowest
            OudsColorKeyToken.Repository.Tertiary.Medium -> tertiary.medium
            OudsColorKeyToken.Repository.Warning.High -> warning.high
            OudsColorKeyToken.Repository.Warning.Higher -> warning.higher
            OudsColorKeyToken.Repository.Warning.Highest -> warning.highest
            OudsColorKeyToken.Repository.Warning.Low -> warning.low
            OudsColorKeyToken.Repository.Warning.Lower -> warning.lower
            OudsColorKeyToken.Repository.Warning.Lowest -> warning.lowest
            OudsColorKeyToken.Repository.Warning.Medium -> warning.medium
        }
    }
}

@Stable
private fun OudsColorScheme.fromToken(token: OudsColorKeyToken.Surface): Color {
    return with(this@fromToken.surface) {
        when (token) {
            OudsColorKeyToken.Surface.Brand.Primary -> brand.primary
            OudsColorKeyToken.Surface.Brand.Secondary -> brand.secondary
            OudsColorKeyToken.Surface.Brand.Tertiary -> brand.tertiary
            OudsColorKeyToken.Surface.InverseHigh -> inverseHigh
            OudsColorKeyToken.Surface.InverseLow -> inverseLow
            OudsColorKeyToken.Surface.Primary -> primary
            OudsColorKeyToken.Surface.Secondary -> secondary
            OudsColorKeyToken.Surface.Status.Accent.Emphasized -> status.accent.emphasized
            OudsColorKeyToken.Surface.Status.Accent.Muted -> status.accent.muted
            OudsColorKeyToken.Surface.Status.Info.Emphasized -> status.info.emphasized
            OudsColorKeyToken.Surface.Status.Info.Muted -> status.info.muted
            OudsColorKeyToken.Surface.Status.Negative.Emphasized -> status.negative.emphasized
            OudsColorKeyToken.Surface.Status.Negative.Muted -> status.negative.muted
            OudsColorKeyToken.Surface.Status.Positive.Emphasized -> status.positive.emphasized
            OudsColorKeyToken.Surface.Status.Positive.Muted -> status.positive.muted
            OudsColorKeyToken.Surface.Status.Warning.Emphasized -> status.warning.emphasized
            OudsColorKeyToken.Surface.Status.Warning.Muted -> status.warning.muted
            OudsColorKeyToken.Surface.Tertiary -> tertiary
        }
    }
}

@Stable
private fun OudsColorScheme.fromToken(token: OudsColorKeyToken.Opacity): Color {
    return with(opacity) {
        when (token) {
            OudsColorKeyToken.Opacity.Lower -> lower
            OudsColorKeyToken.Opacity.Lowest -> lowest
            OudsColorKeyToken.Opacity.Transparent -> transparent
        }
    }
}

@Stable
private fun OudsColorScheme.fromToken(token: OudsColorKeyToken.Overlay): Color {
    return with(overlay) {
        @Suppress("DEPRECATION")
        when (token) {
            OudsColorKeyToken.Overlay.Backdrop -> backdrop
            OudsColorKeyToken.Overlay.Drag -> drag
            OudsColorKeyToken.Overlay.Dropdown -> dropdown
            OudsColorKeyToken.Overlay.ModalSheet -> modalSheet
            OudsColorKeyToken.Overlay.Sticky -> sticky
            OudsColorKeyToken.Overlay.Surface -> surface
            OudsColorKeyToken.Overlay.Tooltip -> tooltip
        }
    }
}

internal val OudsMaterialColorTokens.materialLightColorScheme: ColorScheme
    get() = lightColorScheme(
        primary = primaryLight,
        onPrimary = onPrimaryLight,
        primaryContainer = primaryContainerLight,
        onPrimaryContainer = onPrimaryContainerLight,
        secondary = secondaryLight,
        onSecondary = onSecondaryLight,
        secondaryContainer = secondaryContainerLight,
        onSecondaryContainer = onSecondaryContainerLight,
        tertiary = tertiaryLight,
        onTertiary = onTertiaryLight,
        tertiaryContainer = tertiaryContainerLight,
        onTertiaryContainer = onTertiaryContainerLight,
        error = errorLight,
        onError = onErrorLight,
        errorContainer = errorContainerLight,
        onErrorContainer = onErrorContainerLight,
        surfaceDim = surfaceDimLight,
        surface = surfaceLight,
        surfaceBright = surfaceBrightLight,
        onSurface = onSurfaceLight,
        onSurfaceVariant = onSurfaceVariantLight,
        surfaceContainerLowest = surfContainerLowestLight,
        surfaceContainerLow = surfContainerLowLight,
        surfaceContainer = surfContainerLight,
        surfaceContainerHigh = surfContainerHighLight,
        surfaceContainerHighest = surfContainerHighestLight,
        inverseSurface = inverseSurfaceLight,
        inverseOnSurface = inverseOnSurfaceLight,
        inversePrimary = inversePrimaryLight,
        outline = outlineLight,
        outlineVariant = outlineVariantLight,
        scrim = scrimLight,
        background = backgroundLight,
        onBackground = onBackgroundLight,
        surfaceVariant = surfaceVariantLight,
        surfaceTint = surfaceTintLight,
    )

internal val OudsMaterialColorTokens.materialDarkColorScheme: ColorScheme
    get() = darkColorScheme(
        primary = primaryDark,
        onPrimary = onPrimaryDark,
        primaryContainer = primaryContainerDark,
        onPrimaryContainer = onPrimaryContainerDark,
        secondary = secondaryDark,
        onSecondary = onSecondaryDark,
        secondaryContainer = secondaryContainerDark,
        onSecondaryContainer = onSecondaryContainerDark,
        tertiary = tertiaryDark,
        onTertiary = onTertiaryDark,
        tertiaryContainer = tertiaryContainerDark,
        onTertiaryContainer = onTertiaryContainerDark,
        error = errorDark,
        onError = onErrorDark,
        errorContainer = errorContainerDark,
        onErrorContainer = onErrorContainerDark,
        surfaceDim = surfaceDimDark,
        surface = surfaceDark,
        surfaceBright = surfaceBrightDark,
        onSurface = onSurfaceDark,
        onSurfaceVariant = onSurfaceVariantDark,
        surfaceContainerLowest = surfContainerLowestDark,
        surfaceContainerLow = surfContainerLowDark,
        surfaceContainer = surfContainerDark,
        surfaceContainerHigh = surfContainerHighDark,
        surfaceContainerHighest = surfContainerHighestDark,
        inverseSurface = inverseSurfaceDark,
        inverseOnSurface = inverseOnSurfaceDark,
        inversePrimary = inversePrimaryDark,
        outline = outlineDark,
        outlineVariant = outlineVariantDark,
        scrim = scrimDark,
        background = backgroundDark,
        onBackground = onBackgroundDark,
        surfaceVariant = surfaceVariantDark,
        surfaceTint = surfaceTintDark,
    )

/**
 * Converts an OUDS color token to the local color value provided by the theme.
 *
 * @suppress
 */
@InternalOudsApi
val OudsColorKeyToken.value: Color
    @ReadOnlyComposable
    @Composable
    get() = when (this) {
        is OudsColorKeyToken.Action -> OudsTheme.colorScheme.fromToken(this)
        is OudsColorKeyToken.Ai -> OudsTheme.colorScheme.fromToken(this)
        is OudsColorKeyToken.Always -> OudsTheme.colorScheme.fromToken(this)
        is OudsColorKeyToken.Background -> OudsTheme.colorScheme.fromToken(this)
        is OudsColorKeyToken.Border -> OudsTheme.colorScheme.fromToken(this)
        is OudsColorKeyToken.Content -> OudsTheme.colorScheme.fromToken(this)
        is OudsColorKeyToken.Opacity -> OudsTheme.colorScheme.fromToken(this)
        is OudsColorKeyToken.Overlay -> OudsTheme.colorScheme.fromToken(this)
        is OudsColorKeyToken.Repository -> OudsTheme.colorScheme.fromToken(this)
        is OudsColorKeyToken.Surface -> OudsTheme.colorScheme.fromToken(this)
        is OudsLightDarkColorKeyToken -> if (isOudsInDarkTheme()) dark.value else light.value
        OudsColorKeyToken.Unspecified -> Color.Unspecified
    }
