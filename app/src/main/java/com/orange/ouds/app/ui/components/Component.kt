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

package com.orange.ouds.app.ui.components

import androidx.annotation.StringRes
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import com.orange.ouds.app.R
import com.orange.ouds.app.ui.components.alert.AlertMessageDemoScreen
import com.orange.ouds.app.ui.components.alert.InlineAlertDemoScreen
import com.orange.ouds.app.ui.components.badge.BadgeDemoScreen
import com.orange.ouds.app.ui.components.bottomsheet.ModalBottomSheetDemoScreen
import com.orange.ouds.app.ui.components.bottomsheet.StandardBottomSheetDemoScreen
import com.orange.ouds.app.ui.components.bulletlist.BulletListDemoScreen
import com.orange.ouds.app.ui.components.button.ButtonDemoScreen
import com.orange.ouds.app.ui.components.button.NavigationButtonDemoScreen
import com.orange.ouds.app.ui.components.card.ActionCardDemoScreen
import com.orange.ouds.app.ui.components.card.CardDemoScreen
import com.orange.ouds.app.ui.components.chatinput.AssistantChatInputDemoScreen
import com.orange.ouds.app.ui.components.chatinput.ChatInputDemoScreen
import com.orange.ouds.app.ui.components.checkbox.CheckboxDemoScreen
import com.orange.ouds.app.ui.components.checkbox.CheckboxItemDemoScreen
import com.orange.ouds.app.ui.components.chip.FilterChipDemoScreen
import com.orange.ouds.app.ui.components.chip.SuggestionChipDemoScreen
import com.orange.ouds.app.ui.components.coloredbackground.ColoredBackgroundDemoScreen
import com.orange.ouds.app.ui.components.divider.DividerDemoScreen
import com.orange.ouds.app.ui.components.floatingactionbutton.FloatingActionButtonDemoScreen
import com.orange.ouds.app.ui.components.link.LinkDemoScreen
import com.orange.ouds.app.ui.components.listitem.BaseListItemDemoState
import com.orange.ouds.app.ui.components.listitem.CardItemDemoScreen
import com.orange.ouds.app.ui.components.listitem.ListItemDemoScreen
import com.orange.ouds.app.ui.components.navigationbar.NavigationBarDemoScreen
import com.orange.ouds.app.ui.components.passwordinput.PasswordInputDemoScreen
import com.orange.ouds.app.ui.components.pincodeinput.PinCodeInputDemoScreen
import com.orange.ouds.app.ui.components.progressindicator.CircularProgressIndicatorDemoScreen
import com.orange.ouds.app.ui.components.progressindicator.LinearProgressIndicatorDemoScreen
import com.orange.ouds.app.ui.components.radiobutton.RadioButtonDemoScreen
import com.orange.ouds.app.ui.components.radiobutton.RadioButtonItemDemoScreen
import com.orange.ouds.app.ui.components.skeleton.SkeletonDemoScreen
import com.orange.ouds.app.ui.components.switch.SwitchDemoScreen
import com.orange.ouds.app.ui.components.switch.SwitchItemDemoScreen
import com.orange.ouds.app.ui.components.tabs.LineScrollableTabRowDemoScreen
import com.orange.ouds.app.ui.components.tabs.LineTabRowDemoScreen
import com.orange.ouds.app.ui.components.tag.InputTagDemoScreen
import com.orange.ouds.app.ui.components.tag.TagDemoScreen
import com.orange.ouds.app.ui.components.textarea.TextAreaDemoScreen
import com.orange.ouds.app.ui.components.textinput.TextInputDemoScreen
import com.orange.ouds.app.ui.components.topappbar.TopAppBarDemoScreen
import com.orange.ouds.app.ui.components.typography.BodyTextDemoScreen
import com.orange.ouds.app.ui.components.typography.CodeTextDemoScreen
import com.orange.ouds.app.ui.components.typography.DisplayTextDemoScreen
import com.orange.ouds.app.ui.components.typography.HeadingTextDemoScreen
import com.orange.ouds.app.ui.components.typography.LabelTextDemoScreen
import com.orange.ouds.app.ui.utilities.previewCompatibleClass

val components = Component::class.sealedSubclasses.mapNotNull { it.objectInstance }

@Immutable
sealed class Component(
    @StringRes val nameRes: Int,
    @StringRes val descriptionRes: Int,
    val illustration: @Composable () -> Unit,
    val variants: List<Variant> = emptyList(),
    val demoScreen: (@Composable () -> Unit)? = null
) {

    companion object {
        fun fromId(componentId: Long) = components.firstOrNull { component -> component.id == componentId }
    }

    val id: Long = Component::class.previewCompatibleClass.sealedSubclasses.indexOf(this::class).toLong()

    data object Alert : Component(
        R.string.app_components_alert_tech,
        R.string.app_components_alert_description_text,
        { AlertIllustration() },
        listOf(Variant.AlertMessage, Variant.InlineAlert)
    )

    data object Badge : Component(
        R.string.app_components_badge_tech,
        R.string.app_components_badge_description_text,
        { BadgeIllustration() },
        demoScreen = { BadgeDemoScreen() }
    )

    data object BottomSheet : Component(
        R.string.app_components_bottomSheet_tech,
        R.string.app_components_bottomSheet_description_text,
        { BottomSheetIllustration() },
        listOf(Variant.StandardBottomSheet, Variant.ModalBottomSheet)
    )

    data object BulletList : Component(
        R.string.app_components_bulletList_tech,
        R.string.app_components_bulletList_description_text,
        { BulletListIllustration() },
        demoScreen = { BulletListDemoScreen() }
    )

    data object Button : Component(
        R.string.app_components_button_tech,
        R.string.app_components_button_description_text,
        { ButtonIllustration() },
        listOf(Variant.Button, Variant.NavigationButton)
    )

    data object Card : Component(
        R.string.app_components_card_tech,
        R.string.app_components_card_description_text,
        { CardIllustration() },
        listOf(Variant.Card, Variant.ActionCard)
    )

    data object ChatInput : Component(
        R.string.app_components_chatInput_tech,
        R.string.app_components_chatInput_description_text,
        { ChatInputIllustration() },
        listOf(Variant.ChatInput, Variant.AssistantChatInput)
    )

    data object Checkbox : Component(
        R.string.app_components_checkbox_tech,
        R.string.app_components_checkbox_description_text,
        { CheckboxIllustration() },
        listOf(Variant.Checkbox, Variant.CheckboxItem, Variant.IndeterminateCheckbox, Variant.IndeterminateCheckboxItem)
    )

    data object Chip : Component(
        R.string.app_components_chip_tech,
        R.string.app_components_chip_description_text,
        { ChipIllustration() },
        listOf(Variant.FilterChip, Variant.SuggestionChip)
    )

    data object ColoredBackground : Component(
        R.string.app_components_coloredBackground_tech,
        R.string.app_components_coloredBackground_description_text,
        { ColoredBackgroundIllustration() },
        demoScreen = { ColoredBackgroundDemoScreen() }
    )

    data object Divider : Component(
        R.string.app_components_divider_tech,
        R.string.app_components_divider_description_text,
        { DividerIllustration() },
        listOf(Variant.HorizontalDivider, Variant.VerticalDivider)
    )

    data object FloatingActionButton : Component(
        R.string.app_components_floatingActionButton_tech,
        R.string.app_components_floatingActionButton_description_text,
        { FloatingActionButtonIllustration() },
        demoScreen = { FloatingActionButtonDemoScreen() }
    )

    data object Link : Component(
        R.string.app_components_link_tech,
        R.string.app_components_link_description_text,
        { LinkIllustration() },
        demoScreen = { LinkDemoScreen() }
    )

    data object ListItem : Component(
        R.string.app_components_listItem_tech,
        R.string.app_components_listItem_description_text,
        { ListItemIllustration() },
        listOf(Variant.ListItem, Variant.SmallListItem, Variant.CardItem, Variant.SmallCardItem)
    )

    data object NavigationBar : Component(
        R.string.app_components_navigationBar_tech,
        R.string.app_components_navigationBar_description_text,
        { NavigationBarIllustration() },
        demoScreen = { NavigationBarDemoScreen() }
    )

    data object PasswordInput : Component(
        R.string.app_components_passwordInput_tech,
        R.string.app_components_passwordInput_description_text,
        { PasswordInputIllustration() },
        demoScreen = { PasswordInputDemoScreen() }
    )

    data object PinCodeInput : Component(
        R.string.app_components_pinCodeInput_tech,
        R.string.app_components_pinCodeInput_description_text,
        { PinCodeInputIllustration() },
        demoScreen = { PinCodeInputDemoScreen() }
    )

    data object ProgressIndicator : Component(
        R.string.app_components_progressIndicator_tech,
        R.string.app_components_progressIndicator_description_text,
        { ProgressIndicatorIllustration() },
        listOf(Variant.CircularProgressIndicator, Variant.LinearProgressIndicator)
    )

    data object RadioButton : Component(
        R.string.app_components_radioButton_tech,
        R.string.app_components_radioButton_description_text,
        { RadioButtonIllustration() },
        listOf(Variant.RadioButton, Variant.RadioButtonItem)
    )

    data object Skeleton : Component(
        R.string.app_components_skeleton_tech,
        R.string.app_components_skeleton_description_text,
        { SkeletonIllustration() },
        demoScreen = { SkeletonDemoScreen() }
    )
    
    data object Switch : Component(
        R.string.app_components_switch_tech,
        R.string.app_components_switch_description_text,
        { SwitchIllustration() },
        listOf(Variant.Switch, Variant.SwitchItem)
    )

    data object Tag : Component(
        R.string.app_components_tag_tech,
        R.string.app_components_tag_description_text,
        { TagIllustration() },
        listOf(Variant.Tag, Variant.InputTag)
    )

    data object Tabs : Component(
        R.string.app_components_tabs_tech,
        R.string.app_components_tabs_description_text,
        { TabsIllustration() },
        listOf(Variant.LineTabRow, Variant.LineScrollableTabRow)
    )

    data object TextArea : Component(
        R.string.app_components_textArea_tech,
        R.string.app_components_textArea_description_text,
        { TextAreaIllustration() },
        demoScreen = { TextAreaDemoScreen() }
    )

    data object TextInput : Component(
        R.string.app_components_textInput_tech,
        R.string.app_components_textInput_description_text,
        { TextInputIllustration() },
        demoScreen = { TextInputDemoScreen() }
    )

    data object TopAppBar : Component(
        R.string.app_components_topAppBar_tech,
        R.string.app_components_topAppBar_description_text,
        { TopAppBarIllustration() },
        demoScreen = { TopAppBarDemoScreen() }
    )

    data object Typography : Component(
        R.string.app_components_typography_tech,
        R.string.app_components_typography_description_text,
        { TypographyIllustration() },
        listOf(Variant.BodyText, Variant.CodeText, Variant.DisplayText, Variant.HeadingText, Variant.LabelText)
    )
}

sealed class Variant(
    @StringRes val nameRes: Int,
    val demoScreen: @Composable () -> Unit
) {

    companion object {
        fun fromId(variantId: Long?) = components.flatMap { it.variants }.firstOrNull { it.id == variantId }
    }

    val id: Long = Variant::class.previewCompatibleClass.sealedSubclasses.indexOf(this::class).toLong()

    // Alert
    data object AlertMessage : Variant(R.string.app_components_alert_alertMessage_tech, { AlertMessageDemoScreen() })
    data object InlineAlert : Variant(R.string.app_components_alert_inlineAlert_tech, { InlineAlertDemoScreen() })

    // Bottom sheet
    data object StandardBottomSheet : Variant(R.string.app_components_bottomSheet_standardBottomSheet_tech, { StandardBottomSheetDemoScreen() })
    data object ModalBottomSheet : Variant(R.string.app_components_bottomSheet_modalBottomSheet_tech, { ModalBottomSheetDemoScreen() })

    // Button
    data object Button : Variant(R.string.app_components_button_button_tech, { ButtonDemoScreen() })
    data object NavigationButton : Variant(R.string.app_components_button_navigationButton_tech, { NavigationButtonDemoScreen() })

    // Card
    data object Card : Variant(R.string.app_components_card_card_tech, { CardDemoScreen() })
    data object ActionCard : Variant(R.string.app_components_card_actionCard_tech, { ActionCardDemoScreen() })

    // Chat input
    data object ChatInput : Variant(R.string.app_components_chatInput_chatInput_tech, { ChatInputDemoScreen() }) {
        val descriptionRes = R.string.app_components_chatInput_description_text
    }

    data object AssistantChatInput : Variant(R.string.app_components_chatInput_assistantChatInput_tech, { AssistantChatInputDemoScreen() }) {
        val descriptionRes = R.string.app_components_chatInput_assistantChatInput_description_text
    }

    // Checkbox
    data object Checkbox : Variant(R.string.app_components_checkbox_checkbox_tech, { CheckboxDemoScreen() })
    data object CheckboxItem : Variant(R.string.app_components_checkbox_checkboxItem_tech, { CheckboxItemDemoScreen() })
    data object IndeterminateCheckbox : Variant(R.string.app_components_checkbox_indeterminateCheckbox_tech, { CheckboxDemoScreen(indeterminate = true) })
    data object IndeterminateCheckboxItem :
        Variant(R.string.app_components_checkbox_indeterminateCheckboxItem_tech, { CheckboxItemDemoScreen(indeterminate = true) })

    // Chip
    data object FilterChip : Variant(R.string.app_components_chip_filterChip_tech, { FilterChipDemoScreen() })
    data object SuggestionChip : Variant(R.string.app_components_chip_suggestionChip_tech, { SuggestionChipDemoScreen() })

    // Divider
    data object HorizontalDivider : Variant(R.string.app_components_divider_horizontalDivider_tech, { DividerDemoScreen() })
    data object VerticalDivider : Variant(R.string.app_components_divider_verticalDivider_tech, { DividerDemoScreen(vertical = true) })

    // List item
    data object ListItem : Variant(R.string.app_components_listItem_listItem_tech, { ListItemDemoScreen(size = BaseListItemDemoState.Size.Default) })
    data object SmallListItem : Variant(R.string.app_components_listItem_smallListItem_tech, { ListItemDemoScreen(size = BaseListItemDemoState.Size.Small) })
    data object CardItem : Variant(R.string.app_components_listItem_cardItem_tech, { CardItemDemoScreen(size = BaseListItemDemoState.Size.Default) })
    data object SmallCardItem : Variant(R.string.app_components_listItem_smallCardItem_tech, { CardItemDemoScreen(size = BaseListItemDemoState.Size.Small) })

    // Progress indicator
    data object CircularProgressIndicator :
        Variant(R.string.app_components_progressIndicator_circularProgressIndicator_tech, { CircularProgressIndicatorDemoScreen() }) {
        val descriptionRes = R.string.app_components_progressIndicator_circularProgressIndicator_description_text
    }

    data object LinearProgressIndicator :
        Variant(R.string.app_components_progressIndicator_linearProgressIndicator_tech, { LinearProgressIndicatorDemoScreen() }) {
        val descriptionRes = R.string.app_components_progressIndicator_linearProgressIndicator_description_text
    }

    // Radio button
    data object RadioButton : Variant(R.string.app_components_radioButton_radioButton_tech, { RadioButtonDemoScreen() })
    data object RadioButtonItem : Variant(R.string.app_components_radioButton_radioButtonItem_tech, { RadioButtonItemDemoScreen() })

    // Switch
    data object Switch : Variant(R.string.app_components_switch_switch_tech, { SwitchDemoScreen() })
    data object SwitchItem : Variant(R.string.app_components_switch_switchItem_tech, { SwitchItemDemoScreen() })

    // Tag
    data object Tag : Variant(R.string.app_components_tag_tag_tech, { TagDemoScreen() })
    data object InputTag : Variant(R.string.app_components_tag_inputTag_tech, { InputTagDemoScreen() })

    // Tabs
    data object LineTabRow : Variant(R.string.app_components_tabs_lineTabRow_tech, { LineTabRowDemoScreen() }) {
        val descriptionRes = R.string.app_components_tabs_lineTabRow_description_text
    }

    data object LineScrollableTabRow : Variant(R.string.app_components_tabs_lineScrollableTabRow_tech, { LineScrollableTabRowDemoScreen() }) {
        val descriptionRes = R.string.app_components_tabs_lineScrollableTabRow_description_text
    }

    // Typography
    data object BodyText : Variant(R.string.app_components_typography_bodyText_tech, { BodyTextDemoScreen() })
    data object CodeText : Variant(R.string.app_components_typography_codeText_tech, { CodeTextDemoScreen() })
    data object DisplayText : Variant(R.string.app_components_typography_displayText_tech, { DisplayTextDemoScreen() })
    data object HeadingText : Variant(R.string.app_components_typography_headingText_tech, { HeadingTextDemoScreen() })
    data object LabelText : Variant(R.string.app_components_typography_labelText_tech, { LabelTextDemoScreen() })

}