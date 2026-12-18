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

package com.orange.ouds.theme.orange.tokens.components

import com.orange.ouds.theme.tokens.components.OudsAccordionTokens
import com.orange.ouds.theme.tokens.components.OudsAlertMessageTokens
import com.orange.ouds.theme.tokens.components.OudsAlertTokens
import com.orange.ouds.theme.tokens.components.OudsBadgeTokens
import com.orange.ouds.theme.tokens.components.OudsBarTokens
import com.orange.ouds.theme.tokens.components.OudsBulletListTokens
import com.orange.ouds.theme.tokens.components.OudsButtonMonoTokens
import com.orange.ouds.theme.tokens.components.OudsButtonTokens
import com.orange.ouds.theme.tokens.components.OudsCardTokens
import com.orange.ouds.theme.tokens.components.OudsCheckboxTokens
import com.orange.ouds.theme.tokens.components.OudsChipTokens
import com.orange.ouds.theme.tokens.components.OudsComponentsTokens
import com.orange.ouds.theme.tokens.components.OudsDividerTokens
import com.orange.ouds.theme.tokens.components.OudsIconTokens
import com.orange.ouds.theme.tokens.components.OudsInputTagTokens
import com.orange.ouds.theme.tokens.components.OudsLineTabsTokens
import com.orange.ouds.theme.tokens.components.OudsLinkMonoTokens
import com.orange.ouds.theme.tokens.components.OudsLinkTokens
import com.orange.ouds.theme.tokens.components.OudsListItemTokens
import com.orange.ouds.theme.tokens.components.OudsPinCodeInputTokens
import com.orange.ouds.theme.tokens.components.OudsProgressIndicatorMonoTokens
import com.orange.ouds.theme.tokens.components.OudsProgressIndicatorTokens
import com.orange.ouds.theme.tokens.components.OudsRadioButtonTokens
import com.orange.ouds.theme.tokens.components.OudsSkeletonTokens
import com.orange.ouds.theme.tokens.components.OudsSwitchTokens
import com.orange.ouds.theme.tokens.components.OudsTabsTokens
import com.orange.ouds.theme.tokens.components.OudsTagTokens
import com.orange.ouds.theme.tokens.components.OudsTextAreaTokens
import com.orange.ouds.theme.tokens.components.OudsTextInputTokens
import com.orange.ouds.theme.tokens.components.OudsTypographyTokens

internal class OrangeComponentsTokens(
    override val accordion: OudsAccordionTokens = OrangeAccordionTokens(),
    override val alert: OudsAlertTokens = OrangeAlertTokens(),
    override val alertMessage: OudsAlertMessageTokens = OrangeAlertMessageTokens(),
    override val badge: OudsBadgeTokens = OrangeBadgeTokens(),
    override val bar: OudsBarTokens = OrangeBarTokens(),
    override val bulletList: OudsBulletListTokens = OrangeBulletListTokens(),
    override val button: OudsButtonTokens = OrangeButtonTokens(),
    override val buttonMonochrome: OudsButtonMonoTokens = OrangeButtonMonoTokens(),
    override val card: OudsCardTokens = OrangeCardTokens(),
    override val checkbox: OudsCheckboxTokens = OrangeCheckboxTokens(),
    override val chip: OudsChipTokens = OrangeChipTokens(),
    override val divider: OudsDividerTokens = OrangeDividerTokens(),
    override val icon: OudsIconTokens = OrangeIconTokens(),
    override val inputTag: OudsInputTagTokens = OrangeInputTagTokens(),
    override val lineTabs: OudsLineTabsTokens = OrangeLineTabsTokens(),
    override val link: OudsLinkTokens = OrangeLinkTokens(),
    override val linkMonochrome: OudsLinkMonoTokens = OrangeLinkMonoTokens(),
    override val listItem: OudsListItemTokens = OrangeListItemTokens(),
    override val pinCodeInput: OudsPinCodeInputTokens = OrangePinCodeInputTokens(),
    override val progressIndicator: OudsProgressIndicatorTokens = OrangeProgressIndicatorTokens(),
    override val progressIndicatorMonochrome: OudsProgressIndicatorMonoTokens = OrangeProgressIndicatorMonoTokens(),
    override val radioButton: OudsRadioButtonTokens = OrangeRadioButtonTokens(),
    override val skeleton: OudsSkeletonTokens = OrangeSkeletonTokens(),
    override val switch: OudsSwitchTokens = OrangeSwitchTokens(),
    override val tabs: OudsTabsTokens = OrangeTabsTokens(),
    override val tag: OudsTagTokens = OrangeTagTokens(),
    override val textArea: OudsTextAreaTokens = OrangeTextAreaTokens(),
    override val textInput: OudsTextInputTokens = OrangeTextInputTokens(),
    override val typography: OudsTypographyTokens = OrangeTypographyTokens()
) : OudsComponentsTokens
