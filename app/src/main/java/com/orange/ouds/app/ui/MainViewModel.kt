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

import androidx.lifecycle.ViewModel
import com.orange.ouds.app.domain.datastore.DataStoreService
import com.orange.ouds.theme.OudsThemeSettings
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.runBlocking
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(private val dataStoreService: DataStoreService) : ViewModel() {

    companion object {
        private const val USER_THEME_NAME_KEY = "userThemeName"
        private const val USER_THEME_SETTINGS_ROUNDED_CORNER_ALERT_MESSAGES_KEY = "userThemeSettingsRoundedCornerAlertMessages"
        private const val USER_THEME_SETTINGS_ROUNDED_CORNER_BUTTONS_KEY = "userThemeSettingsRoundedCornerButtons"
        private const val USER_THEME_SETTINGS_ROUNDED_CORNER_CARDS_KEY = "userThemeSettingsRoundedCornerCards"
        private const val USER_THEME_SETTINGS_ROUNDED_CORNER_CARD_ITEMS_KEY = "userThemeSettingsRoundedCornerCardItems"
        private const val USER_THEME_SETTINGS_ROUNDED_CORNER_CHAT_INPUTS_KEY = "userThemeSettingsRoundedCornerChatInputs"
        private const val USER_THEME_SETTINGS_ROUNDED_CORNER_PROGRESS_INDICATORS_KEY = "userThemeSettingsRoundedCornerProgressIndicators"
        private const val USER_THEME_SETTINGS_ROUNDED_CORNER_TEXT_INPUTS_KEY = "userThemeSettingsRoundedCornerTextInputs"
    }

    fun storeUserThemeName(themeName: String) = runBlocking {
        dataStoreService.putString(USER_THEME_NAME_KEY, themeName)
    }

    fun getUserThemeName(): String? = runBlocking {
        dataStoreService.getString(USER_THEME_NAME_KEY)
    }

    fun storeUserThemeSettings(themeSettings: OudsThemeSettings) = runBlocking {
        dataStoreService.putBoolean(USER_THEME_SETTINGS_ROUNDED_CORNER_ALERT_MESSAGES_KEY, themeSettings.roundedCornerAlertMessages)
        dataStoreService.putBoolean(USER_THEME_SETTINGS_ROUNDED_CORNER_BUTTONS_KEY, themeSettings.roundedCornerButtons)
        dataStoreService.putBoolean(USER_THEME_SETTINGS_ROUNDED_CORNER_CARDS_KEY, themeSettings.roundedCornerCards)
        dataStoreService.putBoolean(USER_THEME_SETTINGS_ROUNDED_CORNER_CARD_ITEMS_KEY, themeSettings.roundedCornerCardItems)
        dataStoreService.putBoolean(USER_THEME_SETTINGS_ROUNDED_CORNER_CHAT_INPUTS_KEY, themeSettings.roundedCornerChatInputs)
        dataStoreService.putBoolean(USER_THEME_SETTINGS_ROUNDED_CORNER_PROGRESS_INDICATORS_KEY, themeSettings.roundedCornerProgressIndicators)
        dataStoreService.putBoolean(USER_THEME_SETTINGS_ROUNDED_CORNER_TEXT_INPUTS_KEY, themeSettings.roundedCornerTextInputs)
    }

    fun getUserThemeSettings(): OudsThemeSettings? = runBlocking {
        OudsThemeSettings(
            roundedCornerAlertMessages = dataStoreService.getBoolean(USER_THEME_SETTINGS_ROUNDED_CORNER_ALERT_MESSAGES_KEY),
            roundedCornerButtons = dataStoreService.getBoolean(USER_THEME_SETTINGS_ROUNDED_CORNER_BUTTONS_KEY),
            roundedCornerCards = dataStoreService.getBoolean(USER_THEME_SETTINGS_ROUNDED_CORNER_CARDS_KEY),
            roundedCornerCardItems = dataStoreService.getBoolean(USER_THEME_SETTINGS_ROUNDED_CORNER_CARD_ITEMS_KEY),
            roundedCornerChatInputs = dataStoreService.getBoolean(USER_THEME_SETTINGS_ROUNDED_CORNER_CHAT_INPUTS_KEY),
            roundedCornerProgressIndicators = dataStoreService.getBoolean(USER_THEME_SETTINGS_ROUNDED_CORNER_PROGRESS_INDICATORS_KEY),
            roundedCornerTextInputs = dataStoreService.getBoolean(USER_THEME_SETTINGS_ROUNDED_CORNER_TEXT_INPUTS_KEY)
        )
    }
}