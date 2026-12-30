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
internal class OudsLineTabRowTest {

    @RunWith(Parameterized::class)
    class Default(parameter: Any) : OudsComponentSnapshotTest(
        OudsPreviewableComponent.LineTabRow.Default,
        parameter,
        OudsComponentTestSuite.theme,
        widthDp = OudsPreviewableComponent.LineTabRow.PreviewWidthDp
    ) {
        companion object {
            @JvmStatic
            @Parameterized.Parameters
            internal fun data() = OudsPreviewableComponent.LineTabRow.Default.parameters
        }
    }

    class EdgeToEdge : OudsComponentSnapshotTest(
        OudsPreviewableComponent.LineTabRow.EdgeToEdge,
        parameter = null,
        OudsComponentTestSuite.theme
    )

    @RunWith(Parameterized::class)
    class Scrollable(parameter: Any) : OudsComponentSnapshotTest(
        OudsPreviewableComponent.LineTabRow.Scrollable,
        parameter,
        OudsComponentTestSuite.theme
    ) {
        companion object {
            @JvmStatic
            @Parameterized.Parameters
            internal fun data() = OudsPreviewableComponent.LineTabRow.Scrollable.parameters
        }
    }

    class ScrollableEdgeToEdge : OudsComponentSnapshotTest(
        OudsPreviewableComponent.LineTabRow.ScrollableEdgeToEdge,
        parameter = null,
        OudsComponentTestSuite.theme
    )
}
