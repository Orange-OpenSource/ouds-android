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

package com.orange.ouds.core.component

import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsNotDisplayed
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.input.TextFieldValue
import com.orange.ouds.core.extension.setOudsContent
import org.junit.Assert
import org.junit.Rule
import org.junit.Test
import org.mockito.kotlin.mock
import org.mockito.kotlin.verify

internal class OudsAssistantChatInputTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun oudsAssistantChatInput_stringValueChange_succeeds() {
        with(composeTestRule) {
            val value = "Text"
            val onValueChange = mock<(String) -> Unit>()

            setOudsContent {
                OudsAssistantChatInput(
                    value = value,
                    onValueChange = onValueChange,
                    onSend = {}
                )
            }

            onNodeWithText(value).performClick()
            onNodeWithText(value).performTextInput(" changed")
            verify(onValueChange).invoke("Text changed")
        }
    }

    @Test
    fun oudsAssistantChatInput_textFieldStateChange_succeeds() {
        with(composeTestRule) {
            var textFieldState: TextFieldState? = null

            setOudsContent {
                textFieldState = rememberTextFieldState(initialText = "Text")
                OudsAssistantChatInput(
                    textFieldState = textFieldState,
                    onSend = {}
                )
            }

            onNodeWithText(textFieldState?.text.toString()).performClick()
            onNodeWithText(textFieldState?.text.toString()).performTextInput(" changed")
            Assert.assertEquals("Text changed", textFieldState?.text.toString())
        }
    }

    @Test
    fun oudsAssistantChatInput_textFieldValueChange_succeeds() {
        with(composeTestRule) {
            var textFieldValue by mutableStateOf(TextFieldValue("Text", TextRange(4)))

            setOudsContent {
                OudsAssistantChatInput(
                    value = textFieldValue,
                    onValueChange = { textFieldValue = it },
                    onSend = {}
                )
            }

            onNodeWithText(textFieldValue.text).performClick()
            onNodeWithText(textFieldValue.text).performTextInput(" changed")
            val expectedTextFieldValue = TextFieldValue("Text changed", TextRange(12))
            Assert.assertEquals(expectedTextFieldValue, textFieldValue)
        }
    }

    @Test
    fun oudsAssistantChatInput_withLabel_labelDisplayed() {
        with(composeTestRule) {
            val label = "Label"

            setOudsContent {
                OudsAssistantChatInput(
                    value = "",
                    onValueChange = {},
                    onSend = {},
                    label = label
                )
            }

            onNodeWithText(label).assertIsDisplayed()
        }
    }

    @Test
    fun oudsAssistantChatInput_withBlankLabel_labelNotDisplayed() {
        with(composeTestRule) {
            val label = "   "

            setOudsContent {
                OudsAssistantChatInput(
                    value = "",
                    onValueChange = {},
                    onSend = {},
                    label = label
                )
            }

            onNodeWithText(label).assertIsNotDisplayed()
        }
    }

    @Test
    fun oudsAssistantChatInput_withLabelAndPlaceholder_labelAndPlaceholderDisplayed() {
        with(composeTestRule) {
            val label = "Label"
            val placeholder = "Placeholder"

            setOudsContent {
                OudsAssistantChatInput(
                    value = "",
                    onValueChange = {},
                    onSend = {},
                    label = label,
                    placeholder = placeholder
                )
            }

            onNodeWithText(label).assertIsDisplayed()
            onNodeWithText(placeholder).assertIsDisplayed()
        }
    }

    @Test
    fun oudsAssistantChatInput_withPlaceholder_placeholderDisplayed() {
        with(composeTestRule) {
            val placeholder = "Placeholder"

            setOudsContent {
                OudsAssistantChatInput(
                    value = "",
                    onValueChange = {},
                    onSend = {},
                    placeholder = placeholder
                )
            }

            onNodeWithText(placeholder).assertIsDisplayed()
        }
    }

    @Test
    fun oudsAssistantChatInput_withBlankPlaceholder_placeholderNotDisplayed() {
        with(composeTestRule) {
            val placeholder = "   "

            setOudsContent {
                OudsAssistantChatInput(
                    value = "",
                    onValueChange = {},
                    onSend = {},
                    placeholder = placeholder
                )
            }

            onNodeWithText(placeholder).assertIsNotDisplayed()
        }
    }

    @Test
    fun oudsAssistantChatInput_withPlaceholderAndText_placeholderNotDisplayed() {
        with(composeTestRule) {
            val placeholder = "Placeholder"

            setOudsContent {
                OudsAssistantChatInput(
                    value = "Text",
                    onValueChange = {},
                    onSend = {},
                    placeholder = placeholder
                )
            }

            onNodeWithText(placeholder).assertIsNotDisplayed()
        }
    }

    @Test
    fun oudsAssistantChatInput_withAiLegalNotice_aiLegalNoticeDisplayed() {
        with(composeTestRule) {
            val aiLegalNotice = "AI Legal Notice"

            setOudsContent {
                OudsAssistantChatInput(
                    value = "",
                    onValueChange = {},
                    onSend = {},
                    aiLegalNotice = aiLegalNotice
                )
            }

            onNodeWithText(aiLegalNotice).assertIsDisplayed()
        }
    }

    @Test
    fun oudsAssistantChatInput_withBlankAiLegalNotice_aiLegalNoticeNotDisplayed() {
        with(composeTestRule) {
            val aiLegalNotice = "   "

            setOudsContent {
                OudsAssistantChatInput(
                    value = "",
                    onValueChange = {},
                    onSend = {},
                    aiLegalNotice = aiLegalNotice
                )
            }

            onNodeWithText(aiLegalNotice).assertIsNotDisplayed()
        }
    }

    @Test
    fun oudsAssistantChatInput_withHelperText_helperTextDisplayed() {
        with(composeTestRule) {
            val helperText = "Helper text"

            setOudsContent {
                OudsAssistantChatInput(
                    value = "",
                    onValueChange = {},
                    onSend = {},
                    helperText = helperText
                )
            }

            onNodeWithContentDescription(helperText).assertIsDisplayed()
        }
    }

    @Test
    fun oudsAssistantChatInput_withBlankHelperText_helperTextNotDisplayed() {
        with(composeTestRule) {
            val helperText = "   "

            setOudsContent {
                OudsAssistantChatInput(
                    value = "",
                    onValueChange = {},
                    onSend = {},
                    helperText = helperText
                )
            }

            onNodeWithText(helperText).assertIsNotDisplayed()
        }
    }

    @Test
    fun oudsAssistantChatInput_withHelperLink_helperLinkDisplayed() {
        with(composeTestRule) {
            val helperLink = "Helper link"

            setOudsContent {
                OudsAssistantChatInput(
                    value = "",
                    onValueChange = {},
                    onSend = {},
                    helperLink = OudsTextInputHelperLink(helperLink, {})
                )
            }

            onNodeWithText(helperLink).assertIsDisplayed()
        }
    }

    @Test
    fun oudsAssistantChatInput_withBlankHelperLink_helperLinkNotDisplayed() {
        with(composeTestRule) {
            val helperLink = "   "

            setOudsContent {
                OudsAssistantChatInput(
                    value = "",
                    onValueChange = {},
                    onSend = {},
                    helperLink = OudsTextInputHelperLink(helperLink, {})
                )
            }

            onNodeWithText(helperLink).assertIsNotDisplayed()
        }
    }

    @Test
    fun oudsAssistantChatInput_helperLinkClick_succeeds() {
        with(composeTestRule) {
            val helperLink = "Helper link"
            val onClick = mock<() -> Unit>()

            setOudsContent {
                OudsAssistantChatInput(
                    value = "",
                    onValueChange = {},
                    onSend = {},
                    helperLink = OudsTextInputHelperLink(helperLink, onClick)
                )
            }

            onNodeWithText(helperLink).performClick()
            verify(onClick).invoke()
        }
    }

    @Test
    fun oudsAssistantChatInput_sendClick_succeeds() {
        with(composeTestRule) {
            val sendContentDescription = "Send"
            val onSend = mock<() -> Unit>()

            setOudsContent {
                OudsAssistantChatInput(
                    value = "Text",
                    onValueChange = {},
                    onSend = onSend
                )
            }

            onNodeWithContentDescription(sendContentDescription).performClick()
            verify(onSend).invoke()
        }
    }

    @Test
    fun oudsAssistantChatInput_bottomIconButtonClick_succeeds() {
        with(composeTestRule) {
            val iconContentDescription = "Favorite"
            val onClick = mock<() -> Unit>()

            setOudsContent {
                OudsAssistantChatInput(
                    value = "",
                    onValueChange = {},
                    onSend = {},
                    bottomIconButtons = listOf(
                        OudsChatInputBottomIconButton(
                            imageVector = Icons.Filled.Favorite,
                            contentDescription = iconContentDescription,
                            onClick = onClick
                        )
                    )
                )
            }

            onNodeWithContentDescription(iconContentDescription).performClick()
            verify(onClick).invoke()
        }
    }
}
