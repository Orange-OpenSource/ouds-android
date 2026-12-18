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

package com.orange.ouds.theme.wireframe.tokens.components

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

internal class WireframeComponentsTokens(
    override val accordion: OudsAccordionTokens = WireframeAccordionTokens(),
    override val alert: OudsAlertTokens = WireframeAlertTokens(),
    override val alertMessage: OudsAlertMessageTokens = WireframeAlertMessageTokens(),
    override val badge: OudsBadgeTokens = WireframeBadgeTokens(),
    override val bar: OudsBarTokens = WireframeBarTokens(),
    override val bulletList: OudsBulletListTokens = WireframeBulletListTokens(),
    override val button: OudsButtonTokens = WireframeButtonTokens(),
    override val buttonMonochrome: OudsButtonMonoTokens = WireframeButtonMonoTokens(),
    override val card: OudsCardTokens = WireframeCardTokens(),
    override val checkbox: OudsCheckboxTokens = WireframeCheckboxTokens(),
    override val chip: OudsChipTokens = WireframeChipTokens(),
    override val divider: OudsDividerTokens = WireframeDividerTokens(),
    override val icon: OudsIconTokens = WireframeIconTokens(),
    override val inputTag: OudsInputTagTokens = WireframeInputTagTokens(),
    override val lineTabs: OudsLineTabsTokens = WireframeLineTabsTokens(),
    override val link: OudsLinkTokens = WireframeLinkTokens(),
    override val linkMonochrome: OudsLinkMonoTokens = WireframeLinkMonoTokens(),
    override val listItem: OudsListItemTokens = WireframeListItemTokens(),
    override val pinCodeInput: OudsPinCodeInputTokens = WireframePinCodeInputTokens(),
    override val progressIndicator: OudsProgressIndicatorTokens = WireframeProgressIndicatorTokens(),
    override val progressIndicatorMonochrome: OudsProgressIndicatorMonoTokens = WireframeProgressIndicatorMonoTokens(),
    override val radioButton: OudsRadioButtonTokens = WireframeRadioButtonTokens(),
    override val skeleton: OudsSkeletonTokens = WireframeSkeletonTokens(),
    override val switch: OudsSwitchTokens = WireframeSwitchTokens(),
    override val tabs: OudsTabsTokens = WireframeTabsTokens(),
    override val tag: OudsTagTokens = WireframeTagTokens(),
    override val textArea: OudsTextAreaTokens = WireframeTextAreaTokens(),
    override val textInput: OudsTextInputTokens = WireframeTextInputTokens(),
    override val typography: OudsTypographyTokens = WireframeTypographyTokens()
) : OudsComponentsTokens
