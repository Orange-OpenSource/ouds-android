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

@file:OptIn(InternalOudsApi::class)

package com.orange.ouds.gradle

import com.orange.ouds.foundation.InternalOudsApi
import com.orange.ouds.theme.OudsVersion
import org.gradle.api.Project

enum class Component {
    ActionCard,
    AlertMessage,
    AppBar,
    AssistantChatInput,
    Badge,
    BadgeCount,
    BadgeIcon,
    Body,
    BottomSheet,
    BulletList,
    Button,
    Card,
    Checkbox,
    ChatInput,
    CircularProgressIndicator,
    Code,
    Display,
    Divider,
    Fab,
    FilterChip,
    Heading,
    InlineAlert,
    InputTag,
    LinearProgressIndicator,
    LineTabs,
    Label,
    Link,
    NavigationBar,
    NavigationButton,
    NavigationCardItem,
    NavigationListItem,
    PasswordInput,
    PinCodeInput,
    RadioButton,
    Skeleton,
    SuggestionChip,
    StaticCardItem,
    StaticListItem,
    Switch,
    Tag,
    TextArea,
    TextInput;

    val version: String
        get() = with(OudsVersion.Component) {
            when (this@Component) {
                Component.ActionCard -> ActionCard
                Component.AlertMessage -> AlertMessage
                Component.AppBar -> AppBar
                Component.AssistantChatInput -> AssistantChatInput
                Component.Badge -> Badge
                Component.BadgeCount -> BadgeCount
                Component.BadgeIcon -> BadgeIcon
                Component.Body -> TypographyBody
                Component.BottomSheet -> BottomSheet
                Component.BulletList -> BulletList
                Component.Button -> Button
                Component.Card -> Card
                Component.ChatInput -> ChatInput
                Component.Checkbox -> Checkbox
                Component.CircularProgressIndicator -> CircularProgressIndicator
                Component.Code -> TypographyCode
                Component.Display -> TypographyDisplay
                Component.Divider -> Divider
                Component.Fab -> Fab
                Component.FilterChip -> FilterChip
                Component.Heading -> TypographyHeading
                Component.InlineAlert -> InlineAlert
                Component.InputTag -> InputTag
                Component.Label -> TypographyLabel
                Component.LinearProgressIndicator -> LinearProgressIndicator
                Component.LineTabs -> LineTabs
                Component.Link -> Link
                Component.NavigationBar -> NavigationBar
                Component.NavigationButton -> NavigationButton
                Component.NavigationCardItem -> NavigationCardItem
                Component.NavigationListItem -> NavigationListItem
                Component.PasswordInput -> PasswordInput
                Component.PinCodeInput -> PinCodeInput
                Component.RadioButton -> RadioButton
                Component.Skeleton -> Skeleton
                Component.StaticCardItem -> StaticCardItem
                Component.StaticListItem -> StaticListItem
                Component.SuggestionChip -> SuggestionChip
                Component.Switch -> Switch
                Component.Tag -> Tag
                Component.TextArea -> TextArea
                Component.TextInput -> TextInput
            }
        }

    val designName: String
        get() {
            // Convert enum name to design name (e.g., "BadgeIcon" -> "Badge Icon")
            return name
                .replace(Regex("([a-z])([A-Z])"), "$1 $2")
                .replace("Pin", "PIN")
                .replace("Fab", "FAB")
        }

    fun getSourceFilePaths(project: Project): List<String> {
        val filenames = when (this) {
            ActionCard, Card -> listOf("OudsCard")
            AlertMessage -> listOf("OudsAlertMessage")
            AppBar -> listOf("OudsTopAppBar")
            Badge, BadgeCount, BadgeIcon -> listOf("OudsBadge")
            Body -> listOf("OudsBodyText")
            BottomSheet -> listOf("OudsBottomSheetScaffold", "OudsModalBottomSheet")
            BulletList -> listOf("OudsBulletList")
            Button -> listOf("OudsButton")
            AssistantChatInput -> listOf("OudsAssistantChatInput")
            ChatInput -> listOf("OudsChatInput")
            Checkbox -> listOf("OudsCheckbox", "OudsCheckboxItem")
            CircularProgressIndicator -> listOf("OudsCircularProgressIndicator")
            Code -> listOf("OudsCodeText")
            Display -> listOf("OudsDisplayText")
            Divider -> listOf("OudsDivider")
            Fab -> listOf("OudsFloatingActionButton")
            FilterChip -> listOf("OudsFilterChip")
            Heading -> listOf("OudsHeadingText")
            InlineAlert -> listOf("OudsInlineAlert")
            InputTag -> listOf("OudsInputTag")
            LinearProgressIndicator -> listOf("OudsLinearProgressIndicator")
            LineTabs -> listOf("OudsLineTabRow")
            Label -> listOf("OudsLabelText")
            Link -> listOf("OudsLink")
            NavigationBar -> listOf("OudsNavigationBar")
            NavigationButton -> listOf("OudsNavigationButton")
            NavigationCardItem -> listOf("OudsCardItem", "OudsSmallCardItem")
            NavigationListItem -> listOf("OudsListItem", "OudsSmallListItem")
            PasswordInput -> listOf("OudsPasswordInput")
            PinCodeInput -> listOf("OudsPinCodeInput")
            RadioButton -> listOf("OudsRadioButton", "OudsRadioButtonItem")
            Skeleton -> listOf("OudsSkeleton")
            StaticCardItem -> listOf("OudsCardItem", "OudsSmallCardItem")
            StaticListItem -> listOf("OudsListItem", "OudsSmallListItem")
            SuggestionChip -> listOf("OudsSuggestionChip")
            Switch -> listOf("OudsSwitch", "OudsSwitchItem")
            Tag -> listOf("OudsTag")
            TextArea -> listOf("OudsTextArea")
            TextInput -> listOf("OudsTextInput")
        }

        return filenames.map { "${project.rootProject.projectDir}/core/src/main/java/com/orange/ouds/core/component/$it.kt" }
    }
}