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

import com.orange.ouds.core.utilities.OudsPreviewableComponent
import org.junit.experimental.runners.Enclosed
import org.junit.runner.RunWith
import org.junit.runners.Parameterized

@RunWith(Enclosed::class)
internal class OudsAssistantChatInputTest {

    @RunWith(Parameterized::class)
    class Default(parameter: Any) : OudsComponentSnapshotTest(
        OudsPreviewableComponent.AssistantChatInput.Default,
        parameter,
        OudsComponentTestSuite.theme,
        heightDp = OudsPreviewableComponent.AssistantChatInput.Default.PreviewHeightDp
    ) {

        companion object {
            @JvmStatic
            @Parameterized.Parameters
            internal fun data() = OudsPreviewableComponent.AssistantChatInput.Default.parameters
        }
    }

    class WithoutRoundedCorners : OudsComponentSnapshotTest(
        OudsPreviewableComponent.AssistantChatInput.WithoutRoundedCorners,
        parameter = null,
        OudsComponentTestSuite.theme,
        heightDp = OudsPreviewableComponent.AssistantChatInput.WithoutRoundedCorners.PreviewHeightDp
    )

    @RunWith(Parameterized::class)
    class ConstrainedMaxWidth(parameter: Any) : OudsComponentSnapshotTest(
        OudsPreviewableComponent.AssistantChatInput.ConstrainedMaxWidth,
        parameter,
        OudsComponentTestSuite.theme,
        OudsPreviewableComponent.AssistantChatInput.ConstrainedMaxWidth.PreviewWidthDp
    ) {
        companion object {
            @JvmStatic
            @Parameterized.Parameters
            internal fun data() = OudsPreviewableComponent.AssistantChatInput.ConstrainedMaxWidth.parameters
        }
    }

    @RunWith(Parameterized::class)
    class MaxLines(parameter: Any) : OudsComponentSnapshotTest(
        OudsPreviewableComponent.AssistantChatInput.MaxLines,
        parameter,
        OudsComponentTestSuite.theme
    ) {
        companion object {
            @JvmStatic
            @Parameterized.Parameters
            internal fun data() = OudsPreviewableComponent.AssistantChatInput.MaxLines.parameters
        }
    }

    @RunWith(Parameterized::class)
    class WithRichText(parameter: Any) : OudsComponentSnapshotTest(
        OudsPreviewableComponent.AssistantChatInput.WithRichText,
        parameter,
        OudsComponentTestSuite.theme
    ) {

        companion object {
            @JvmStatic
            @Parameterized.Parameters
            internal fun data() = OudsPreviewableComponent.AssistantChatInput.WithRichText.parameters
        }
    }

    class WithUntintedBottomIconButton : OudsComponentSnapshotTest(
        OudsPreviewableComponent.AssistantChatInput.WithUntintedBottomIconButton,
        parameter = null,
        OudsComponentTestSuite.theme,
        heightDp = OudsPreviewableComponent.AssistantChatInput.WithUntintedBottomIconButton.PreviewHeightDp
    )
}
