/*
 * Copyright 2024 Marlonlom
 * SPDX-License-Identifier: Apache-2.0
 */
package dev.marlonlom.mocca.wearos.calculator.widget.component

import android.app.PendingIntent
import android.content.Context
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AttachMoney
import androidx.compose.remote.creation.compose.action.rememberPendingIntentAction
import androidx.compose.remote.creation.compose.capture.toRemoteImageVector
import androidx.compose.remote.creation.compose.layout.RemoteComposable
import androidx.compose.remote.creation.compose.modifier.RemoteModifier
import androidx.compose.remote.creation.compose.modifier.height
import androidx.compose.remote.creation.compose.modifier.size
import androidx.compose.remote.creation.compose.shapes.RemoteRoundedCornerShape
import androidx.compose.remote.creation.compose.state.rc
import androidx.compose.remote.creation.compose.state.rdp
import androidx.compose.remote.creation.compose.state.rs
import androidx.compose.remote.creation.compose.state.rsp
import androidx.compose.remote.creation.compose.text.RemoteTextOverflow
import androidx.compose.runtime.Composable
import androidx.wear.compose.remote.material3.RemoteButton
import androidx.wear.compose.remote.material3.RemoteButtonDefaults
import androidx.wear.compose.remote.material3.RemoteIcon
import androidx.wear.compose.remote.material3.RemoteIconButton
import androidx.wear.compose.remote.material3.RemoteIconButtonDefaults
import androidx.wear.compose.remote.material3.RemoteMaterialTheme
import androidx.wear.compose.remote.material3.RemoteText
import dev.marlonlom.mocca.wearos.calculator.widget.R
import dev.marlonlom.mocca.wearos.calculator.widget.util.WidgetActivityAction.INPUT_CALCULATION
import dev.marlonlom.mocca.wearos.calculator.widget.util.createActionWatchActivityPendingIntent

/**
 * An internal remote composable button that triggers calculation input action.
 *
 * @author marlonlom
 *
 * @param isSmallScreen Whether the button is displayed on a small screen.
 * @param modifier The [RemoteModifier] to be applied to the button.
 */
@RemoteComposable
@Composable
internal fun DoCalculationRemoteButton(
  context: Context,
  isSmallScreen: Boolean,
  modifier: RemoteModifier = RemoteModifier,
) {
  val startCalculationText = context.getString(R.string.text_start_calculation_widget)
  val remoteImage:
    @RemoteComposable @Composable
    () -> Unit = {
      RemoteIcon(
        imageVector = Icons.Rounded.AttachMoney.toRemoteImageVector(),
        contentDescription = startCalculationText.rs,
        tint = androidx.compose.ui.graphics.Color(0xFF3C2F00).rc,
        modifier = RemoteModifier.size(RemoteIconButtonDefaults.DefaultIconSize),
      )
    }
  val pendingIntent: (Context) -> PendingIntent = { ctx ->
    createActionWatchActivityPendingIntent(
      context = ctx,
      widgetAction = INPUT_CALCULATION,
    )
  }

  when {
    isSmallScreen -> RemoteIconButton(
      modifier = modifier,
      onClick = rememberPendingIntentAction { ctx -> pendingIntent(ctx) },
      colors = RemoteIconButtonDefaults.iconButtonColors(
        containerColor = RemoteMaterialTheme.colorScheme.primary,
        contentColor = RemoteMaterialTheme.colorScheme.onPrimary,
      ),
      content = {
        remoteImage()
      },
    )

    else -> RemoteButton(
      modifier = modifier.height(48.rdp),
      onClick = rememberPendingIntentAction { ctx -> pendingIntent(ctx) },
      shape = RemoteRoundedCornerShape(20.rdp),
      colors = RemoteButtonDefaults.buttonColors(
        containerColor = RemoteMaterialTheme.colorScheme.primary,
        contentColor = RemoteMaterialTheme.colorScheme.onPrimary,
      ),
      icon = {
        remoteImage()
      },
      label = {
        RemoteText(
          text = startCalculationText.rs,
          style = RemoteMaterialTheme.typography.labelSmall.copy(fontSize = 12.rsp),
          maxLines = 1,
          overflow = RemoteTextOverflow.Ellipsis,
        )
      },
    )
  }
}
