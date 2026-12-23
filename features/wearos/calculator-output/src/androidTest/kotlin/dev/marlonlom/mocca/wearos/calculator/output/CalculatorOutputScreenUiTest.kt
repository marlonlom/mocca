/*
 * Copyright 2024 Marlonlom
 * SPDX-License-Identifier: Apache-2.0
 */
package dev.marlonlom.mocca.wearos.calculator.output

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.wear.compose.foundation.lazy.rememberScalingLazyListState
import org.junit.Rule
import org.junit.Test

internal class CalculatorOutputScreenUiTest {

  @get:Rule
  var rule = createComposeRule()

  @Test
  fun shouldDisplayCalculatorOutputInternalError() {
    with(rule) {
      setContent {
        CalculatorOutputScreen(
          amountText = Double.NaN.toString(),
          onBackNavigationAction = {},
          listState = rememberScalingLazyListState(),
        )
      }

      onNodeWithText("Internal error").assertIsDisplayed()
    }
  }

  @Test
  fun shouldDisplayCalculatorOutputAboveRange() {
    with(rule) {
      setContent {
        CalculatorOutputScreen(
          amountText = "9999999",
          onBackNavigationAction = {},
          listState = rememberScalingLazyListState(),
        )
      }

      onNodeWithText("You cannot send more than COP $3,000,000.").assertIsDisplayed()
    }
  }

  @Test
  fun shouldDisplayCalculatorOutputBelowRange() {
    with(rule) {
      setContent {
        CalculatorOutputScreen(
          amountText = "1234",
          onBackNavigationAction = {},
          listState = rememberScalingLazyListState(),
        )
      }

      onNodeWithText("You cannot send less than COP $5,000.").assertIsDisplayed()
    }
  }

  @Test
  fun shouldDisplayCalculatorOutputNegativeAmounts() {
    with(rule) {
      setContent {
        CalculatorOutputScreen(
          amountText = "-22",
          onBackNavigationAction = {},
          listState = rememberScalingLazyListState(),
        )
      }

      onNodeWithText("You cannot send negative amounts.").assertIsDisplayed()
    }
  }

  @Test
  fun shouldDisplaySuccessCalculatorOutput() {
    with(rule) {
      setContent {
        CalculatorOutputScreen(
          amountText = 5000.0.toString(),
          onBackNavigationAction = {},
          listState = rememberScalingLazyListState(),
        )
      }

      onNodeWithText("Transferring fee").assertIsDisplayed()
      onNodeWithText("COP $ 4700").assertIsDisplayed()
      onNodeWithText("Total to pay").assertIsDisplayed()
      onNodeWithText("COP $ 9700").assertIsDisplayed()
    }
  }
}
