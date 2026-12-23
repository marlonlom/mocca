/*
 * Copyright 2024 Marlonlom
 * SPDX-License-Identifier: Apache-2.0
 */
package dev.marlonlom.mocca.wearos.calculator.output.component

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import com.google.common.truth.Truth.assertThat
import org.junit.Rule
import org.junit.Test

internal class BackNavigationButtonUiTest {

  @get:Rule
  var rule = createComposeRule()

  @Test
  fun shouldDisplayFailureButton() {
    var clicked = false
    with(rule) {
      setContent {
        BackNavigationButton(
          isFailure = true,
          onBackNavigationAction = {
            clicked = true
          },
        )
      }

      onNodeWithTag("backButtonFromFailure").assertIsDisplayed().performClick()

      assertThat(clicked).isTrue()
    }
  }

  @Test
  fun shouldDisplaySuccessButton() {
    var clicked = false
    with(rule) {
      setContent {
        BackNavigationButton(
          isFailure = false,
          onBackNavigationAction = {
            clicked = true
          },
        )
      }

      onNodeWithTag("backButtonFromSuccess").assertIsDisplayed().performClick()

      assertThat(clicked).isTrue()
    }
  }
}
