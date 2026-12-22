/*
 * Copyright 2024 Marlonlom
 * SPDX-License-Identifier: Apache-2.0
 */
package dev.marlonlom.mocca.wearos.calculator.widget.component

import android.content.Context
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.TableChart
import androidx.compose.remote.creation.compose.action.rememberPendingIntentAction
import androidx.compose.remote.creation.compose.capture.toRemoteImageVector
import androidx.compose.remote.creation.compose.layout.RemoteComposable
import androidx.compose.remote.creation.compose.modifier.RemoteModifier
import androidx.compose.remote.creation.compose.modifier.size
import androidx.compose.remote.creation.compose.state.rc
import androidx.compose.remote.creation.compose.state.rs
import androidx.compose.runtime.Composable
import androidx.wear.compose.remote.material3.RemoteIcon
import androidx.wear.compose.remote.material3.RemoteIconButton
import androidx.wear.compose.remote.material3.RemoteIconButtonDefaults
import androidx.wear.compose.remote.material3.RemoteMaterialTheme
import dev.marlonlom.mocca.wearos.calculator.widget.R
import dev.marlonlom.mocca.wearos.calculator.widget.util.WidgetActivityAction.SHOW_FEES
import dev.marlonlom.mocca.wearos.calculator.widget.util.createActionWatchActivityPendingIntent

/**
 * A remote composable button that triggers the action to show the fees table
 * on the watch activity.
 *
 * @author marlonlom
 *
 * @param modifier The [RemoteModifier] to be applied to the layout.
 */
@RemoteComposable
@Composable
internal fun ShowFeesRemoteButton(context: Context, modifier: RemoteModifier = RemoteModifier) = RemoteIconButton(
  modifier = modifier,
  onClick = rememberPendingIntentAction { ctx ->
    createActionWatchActivityPendingIntent(
      context = ctx,
      widgetAction = SHOW_FEES,
    )
  },
  colors = RemoteIconButtonDefaults.iconButtonColors(
    containerColor = RemoteMaterialTheme.colorScheme.surfaceContainerHigh,
    contentColor = RemoteMaterialTheme.colorScheme.onSurface,
  ),
  content = {
    RemoteIcon(
      imageVector = Icons.Rounded.TableChart.toRemoteImageVector(),
      contentDescription = context.getString(R.string.text_show_fees_table_widget).rs,
      tint = androidx.compose.ui.graphics.Color(0xFFDADCE0).rc,
      modifier = RemoteModifier.size(RemoteIconButtonDefaults.DefaultIconSize),
    )
  },
)
