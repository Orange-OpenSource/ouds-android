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

package com.orange.ouds.core.test

import com.orange.ouds.theme.OudsThemeContract
import org.junit.runner.RunWith
import org.junit.runners.Suite

@RunWith(Suite::class)
@Suite.SuiteClasses(
    OudsAlertMessageTest::class,
    OudsAssistantChatInputTest::class,
    OudsBadgeTest::class,
    OudsBodyTextTest::class,
    OudsBottomSheetScaffoldTest::class,
    OudsBulletListTest::class,
    OudsButtonTest::class,
    OudsCardTest::class,
    OudsCardItemTest::class,
    OudsChatInputTest::class,
    OudsCheckboxItemTest::class,
    OudsCheckboxTest::class,
    OudsCircularProgressIndicatorTest::class,
    OudsCodeTextTest::class,
    OudsColoredBoxTest::class,
    OudsDisplayTextTest::class,
    OudsDividerTest::class,
    OudsFloatingActionButtonTest::class,
    OudsFilterChipTest::class,
    OudsHeadingTextTest::class,
    OudsInlineAlertTest::class,
    OudsInputTagTest::class,
    OudsLabelTextTest::class,
    OudsLineTabTest::class,
    OudsLineTabRowTest::class,
    OudsLinearProgressIndicatorTest::class,
    OudsLinkTest::class,
    OudsListItemTest::class,
    OudsModalBottomSheetTest::class,
    OudsNavigationBarTest::class,
    OudsNavigationBarItemTest::class,
    OudsNavigationButtonTest::class,
    OudsPasswordInputTest::class,
    OudsPinCodeInputTest::class,
    OudsRadioButtonItemTest::class,
    OudsRadioButtonTest::class,
    OudsSmallButtonTest::class,
    OudsSmallCardItemTest::class,
    OudsSmallListItemTest::class,
    OudsSuggestionChipTest::class,
    OudsSkeletonTest::class,
    OudsSwitchItemTest::class,
    OudsSwitchTest::class,
    OudsTagTest::class,
    OudsTextAreaTest::class,
    OudsTextInputTest::class,
    OudsTopAppBarTest::class
)
abstract class OudsComponentTestSuite {

    companion object {
        lateinit var theme: OudsThemeContract
    }
}
