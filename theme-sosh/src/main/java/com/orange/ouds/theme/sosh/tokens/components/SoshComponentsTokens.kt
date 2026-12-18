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

package com.orange.ouds.theme.sosh.tokens.components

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

internal class SoshComponentsTokens(
    override val accordion: OudsAccordionTokens = SoshAccordionTokens(),
    override val alert: OudsAlertTokens = SoshAlertTokens(),
    override val alertMessage: OudsAlertMessageTokens = SoshAlertMessageTokens(),
    override val badge: OudsBadgeTokens = SoshBadgeTokens(),
    override val bar: OudsBarTokens = SoshBarTokens(),
    override val bulletList: OudsBulletListTokens = SoshBulletListTokens(),
    override val button: OudsButtonTokens = SoshButtonTokens(),
    override val buttonMonochrome: OudsButtonMonoTokens = SoshButtonMonoTokens(),
    override val card: OudsCardTokens = SoshCardTokens(),
    override val checkbox: OudsCheckboxTokens = SoshCheckboxTokens(),
    override val chip: OudsChipTokens = SoshChipTokens(),
    override val divider: OudsDividerTokens = SoshDividerTokens(),
    override val icon: OudsIconTokens = SoshIconTokens(),
    override val inputTag: OudsInputTagTokens = SoshInputTagTokens(),
    override val lineTabs: OudsLineTabsTokens = SoshLineTabsTokens(),
    override val link: OudsLinkTokens = SoshLinkTokens(),
    override val linkMonochrome: OudsLinkMonoTokens = SoshLinkMonoTokens(),
    override val listItem: OudsListItemTokens = SoshListItemTokens(),
    override val pinCodeInput: OudsPinCodeInputTokens = SoshPinCodeInputTokens(),
    override val progressIndicator: OudsProgressIndicatorTokens = SoshProgressIndicatorTokens(),
    override val progressIndicatorMonochrome: OudsProgressIndicatorMonoTokens = SoshProgressIndicatorMonoTokens(),
    override val radioButton: OudsRadioButtonTokens = SoshRadioButtonTokens(),
    override val skeleton: OudsSkeletonTokens = SoshSkeletonTokens(),
    override val switch: OudsSwitchTokens = SoshSwitchTokens(),
    override val tabs: OudsTabsTokens = SoshTabsTokens(),
    override val tag: OudsTagTokens = SoshTagTokens(),
    override val textArea: OudsTextAreaTokens = SoshTextAreaTokens(),
    override val textInput: OudsTextInputTokens = SoshTextInputTokens(),
    override val typography: OudsTypographyTokens = SoshTypographyTokens()
) : OudsComponentsTokens