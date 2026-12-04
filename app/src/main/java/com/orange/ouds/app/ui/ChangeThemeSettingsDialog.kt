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

package com.orange.ouds.app.ui

import androidx.annotation.StringRes
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.window.Dialog
import com.orange.ouds.app.R
import com.orange.ouds.core.component.OudsButton
import com.orange.ouds.core.component.OudsButtonAppearance
import com.orange.ouds.core.component.OudsSwitchItem
import com.orange.ouds.core.theme.OudsTheme
import com.orange.ouds.foundation.extensions.orElse
import com.orange.ouds.theme.OudsThemeContract
import com.orange.ouds.theme.OudsThemeSettings

@Composable
fun ChangeThemeSettingsDialog(themeState: ThemeState, onThemeSettingsChange: (OudsThemeSettings) -> Unit, onDismissRequest: () -> Unit) {
    //TODO Use OudsDialog when available
    Dialog(onDismissRequest = onDismissRequest) {
        ChangeThemeSettingsDialogContent(
            themeState = themeState,
            onThemeSettingsChange = { themeSettings ->
                onThemeSettingsChange(themeSettings)
                onDismissRequest()
            }
        )
    }
}

@Composable
private fun ChangeThemeSettingsDialogContent(themeState: ThemeState, onThemeSettingsChange: (OudsThemeSettings) -> Unit) {
    var themeSettings by rememberSaveable { mutableStateOf(themeState.settings) }
    DialogContent(
        title = stringResource(R.string.app_themeSettingsDialog_label),
        actions = {
            Column(
                modifier = Modifier
                    .padding(horizontal = OudsTheme.grids.margin, vertical = OudsTheme.spaces.fixed.large),
                verticalArrangement = Arrangement.spacedBy(OudsTheme.spaces.fixed.extraSmall)
            ) {
                OudsButton(
                    modifier = Modifier.fillMaxWidth(),
                    label = stringResource(R.string.app_themeSettingsDialog_apply_label),
                    onClick = { onThemeSettingsChange(themeSettings) }
                )
                OudsButton(
                    modifier = Modifier.fillMaxWidth(),
                    label = stringResource(R.string.app_themeSettingsDialog_cancel_label),
                    appearance = OudsButtonAppearance.Minimal,
                    onClick = { onThemeSettingsChange(themeState.currentTheme.settings) }
                )
            }
        }
    ) {
        getSupportedThemeSettings(themeState.currentTheme).forEach { themeSetting ->
            OudsSwitchItem(
                checked = when (themeSetting) {
                    ThemeSetting.RoundedCornerAlertMessages -> themeSettings.roundedCornerAlertMessages.orElse { false }
                    ThemeSetting.RoundedCornerButtons -> themeSettings.roundedCornerButtons.orElse { false }
                    ThemeSetting.RoundedCornerCards -> themeSettings.roundedCornerCards.orElse { false }
                    ThemeSetting.RoundedCornerCardItems -> themeSettings.roundedCornerCardItems.orElse { false }
                    ThemeSetting.RoundedCornerChatInputs -> themeSettings.roundedCornerChatInputs.orElse { true }
                    ThemeSetting.RoundedCornerProgressIndicators -> themeSettings.roundedCornerProgressIndicators.orElse { false }
                    ThemeSetting.RoundedCornerTextInputs -> themeSettings.roundedCornerTextInputs.orElse { false }
                },
                label = stringResource(themeSetting.titleResId),
                onCheckedChange = { checked ->
                    themeSettings = when (themeSetting) {
                        ThemeSetting.RoundedCornerAlertMessages -> themeSettings.copy(roundedCornerAlertMessages = checked)
                        ThemeSetting.RoundedCornerButtons -> themeSettings.copy(roundedCornerButtons = checked)
                        ThemeSetting.RoundedCornerCards -> themeSettings.copy(roundedCornerCards = checked)
                        ThemeSetting.RoundedCornerCardItems -> themeSettings.copy(roundedCornerCardItems = checked)
                        ThemeSetting.RoundedCornerChatInputs -> themeSettings.copy(roundedCornerChatInputs = checked)
                        ThemeSetting.RoundedCornerProgressIndicators -> themeSettings.copy(roundedCornerProgressIndicators = checked)
                        ThemeSetting.RoundedCornerTextInputs -> themeSettings.copy(roundedCornerTextInputs = checked)
                    }
                },
                divider = false
            )
        }
    }
}

private fun getSupportedThemeSettings(theme: OudsThemeContract): List<ThemeSetting> {
    return ThemeSetting.entries.filter { themeSetting ->
        with(theme.settings) {
            when (themeSetting) {
                ThemeSetting.RoundedCornerAlertMessages -> roundedCornerAlertMessages != null
                ThemeSetting.RoundedCornerButtons -> roundedCornerButtons != null
                ThemeSetting.RoundedCornerCards -> roundedCornerCards != null
                ThemeSetting.RoundedCornerCardItems -> roundedCornerCardItems != null
                ThemeSetting.RoundedCornerChatInputs -> roundedCornerChatInputs != null
                ThemeSetting.RoundedCornerProgressIndicators -> roundedCornerProgressIndicators != null
                ThemeSetting.RoundedCornerTextInputs -> roundedCornerTextInputs != null
            }
        }
    }
}

object ChangeThemeSettingsDialog {

    fun isAvailable(theme: OudsThemeContract): Boolean {
        return getSupportedThemeSettings(theme).isNotEmpty()
    }
}

private enum class ThemeSetting {

    RoundedCornerAlertMessages, RoundedCornerButtons, RoundedCornerCards, RoundedCornerCardItems, RoundedCornerChatInputs, RoundedCornerProgressIndicators, RoundedCornerTextInputs;

    val titleResId: Int
        @StringRes
        get() = when (this) {
            RoundedCornerAlertMessages -> R.string.app_themeSettingsDialog_roundedCornerAlertMessages_label
            RoundedCornerButtons -> R.string.app_themeSettingsDialog_roundedCornerButtons_label
            RoundedCornerCards -> R.string.app_themeSettingsDialog_roundedCornerCards_label
            RoundedCornerCardItems -> R.string.app_themeSettingsDialog_roundedCornerCardItems_label
            RoundedCornerChatInputs -> R.string.app_themeSettingsDialog_roundedCornerChatInputs_label
            RoundedCornerProgressIndicators -> R.string.app_themeSettingsDialog_roundedCornerProgressIndicators_label
            RoundedCornerTextInputs -> R.string.app_themeSettingsDialog_roundedCornerTextInputs_label
        }
}

@PreviewLightDark
@Composable
private fun PreviewChangeThemeSettingsDialogContent() = PreviewDialogContent {
    ChangeThemeSettingsDialogContent(
        themeState = rememberThemeState(),
        onThemeSettingsChange = {}
    )
}
