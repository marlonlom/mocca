/*
 * Copyright 2024 Marlonlom
 * SPDX-License-Identifier: Apache-2.0
 */
package dev.marlonlom.mocca.wearos.calculator.output.component

import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import androidx.wear.compose.material3.ButtonDefaults
import androidx.wear.compose.material3.CompactButton
import androidx.wear.compose.material3.Icon
import androidx.wear.compose.material3.MaterialTheme
import dev.marlonlom.mocca.wearos.calculator.output.R

/**
 * Shared Back navigation button composable ui for success and failure output.
 *
 * @author marlonlom
 *
 * @param isFailure True/False if the output result is failure.
 * @param onBackNavigationAction Action for back navigation.
 */
@Composable
internal fun BackNavigationButton(isFailure: Boolean, onBackNavigationAction: () -> Unit) {
  val buttonColors = ButtonDefaults.buttonColors(
    containerColor = if (isFailure) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.tertiary,
    contentColor = if (isFailure) MaterialTheme.colorScheme.onError else MaterialTheme.colorScheme.onTertiary,
  )
  val btnTestTag = stringResource(
    if (isFailure) R.string.text_back_button_failure else R.string.text_back_button_success,
  )
  CompactButton(
    modifier = Modifier.testTag(btnTestTag),
    colors = buttonColors,
    onClick = {
      onBackNavigationAction()
    },
  ) {
    Icon(
      modifier = Modifier.size(DpSize(width = 20.dp, height = 20.dp)),
      painter = painterResource(
        if (isFailure) R.drawable.ic_rounded_close else R.drawable.ic_rounded_refresh,
      ),
      contentDescription = null,
    )
  }
}
