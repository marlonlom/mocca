/*
 * Copyright 2024 Marlonlom
 * SPDX-License-Identifier: Apache-2.0
 */
package dev.marlonlom.mocca.wearos.calculator.output

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.wear.compose.foundation.lazy.ScalingLazyColumn
import androidx.wear.compose.foundation.lazy.ScalingLazyListState
import androidx.wear.compose.material3.MaterialTheme
import androidx.wear.compose.material3.ScreenScaffold
import dev.marlonlom.mocca.calculator.Calculator
import dev.marlonlom.mocca.calculator.RequestedQuantity
import dev.marlonlom.mocca.calculator.model.CalculationException
import dev.marlonlom.mocca.calculator.model.OrderResponse
import dev.marlonlom.mocca.wearos.calculator.output.slot.FailureCalculatorOutput
import dev.marlonlom.mocca.wearos.calculator.output.slot.SuccessCalculatorOutput

/**
 * Calculator output view composable ui.
 *
 * @author marlonlom
 *
 * @param amountText Input amount text value.
 * @param onBackNavigationAction Action for back navigation.
 */
@Composable
fun CalculatorOutputScreen(amountText: String, onBackNavigationAction: () -> Unit, listState: ScalingLazyListState) {
  BackHandler {
    onBackNavigationAction()
  }
  val errorTextAboveRange = stringResource(R.string.text_result_error_above_range)
  val errorTextBelowRange = stringResource(R.string.text_result_error_below_range)
  val errorTextNegative = stringResource(R.string.text_result_error_negative_amounts)
  val errorTextInternal = stringResource(R.string.text_result_error_internal)

  val calculationResultState = remember {
    Calculator.calculate(RequestedQuantity(amountText.toDouble()))
  }

  LaunchedEffect(Unit) {
    listState.scrollToItem(0)
  }

  ScreenScaffold(scrollState = listState) {
    ScalingLazyColumn(
      modifier = Modifier
        .fillMaxSize()
        .background(MaterialTheme.colorScheme.background),
      state = listState,
      contentPadding = PaddingValues(horizontal = 10.dp, vertical = 20.dp),
      horizontalAlignment = Alignment.CenterHorizontally,
      verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
      when (calculationResultState) {
        is OrderResponse.Failure -> {
          val alertMessageText = when (calculationResultState.exception) {
            is CalculationException.AboveQuantityRange -> errorTextAboveRange
            is CalculationException.BelowQuantityRange -> errorTextBelowRange
            is CalculationException.NegativeQuantity -> errorTextNegative
          }

          item {
            FailureCalculatorOutput(
              alertMessageText = alertMessageText,
              onBackNavigationAction = onBackNavigationAction,
            )
          }
        }

        is OrderResponse.Success -> {
          item {
            SuccessCalculatorOutput(
              calculationResult = calculationResultState.item,
              onBackNavigationAction = onBackNavigationAction,
            )
          }
        }

        else -> {
          item {
            FailureCalculatorOutput(
              alertMessageText = errorTextInternal,
              onBackNavigationAction = onBackNavigationAction,
            )
          }
        }
      }
    }
  }
}
