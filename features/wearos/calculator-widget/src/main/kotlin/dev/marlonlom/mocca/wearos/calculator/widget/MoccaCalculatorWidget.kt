/*
 * Copyright 2024 Marlonlom
 * SPDX-License-Identifier: Apache-2.0
 */
package dev.marlonlom.mocca.wearos.calculator.widget

import android.content.Context
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.glance.wear.GlanceWearWidget
import androidx.glance.wear.WearWidgetData
import androidx.glance.wear.WearWidgetDocument
import androidx.glance.wear.core.WearWidgetParams
import androidx.glance.wear.tooling.preview.RectangularAllWidgetPreviewParams
import androidx.glance.wear.tooling.preview.RoundAllWidgetPreviewParams
import androidx.glance.wear.tooling.preview.SquircleAllWidgetPreviewParams
import androidx.glance.wear.tooling.preview.WearWidgetPreview
import androidx.wear.compose.remote.material3.RemoteMaterialTheme
import dev.marlonlom.mocca.wearos.calculator.widget.layout.MoccaCalculatorWidgetContent
import dev.marlonlom.mocca.wearos.calculator.widget.theme.MoccaCalculatorWidgetTheme
import dev.marlonlom.mocca.wearos.calculator.widget.util.WatchScreenHelper

/**
 * Glance wear widget implementation for Mocca calculator on Wear OS.
 *
 * @author marlonlom
 *
 * @see GlanceWearWidget
 *
 */
internal class MoccaCalculatorWidget : GlanceWearWidget() {

  /**
   * Provides widget data including background brush and layout content for the Wear OS widget.
   *
   * @param context Android context.
   * @param params Wear widget parameters (such as container type).
   * @return [WearWidgetData] containing document structure and background.
   */
  override suspend fun provideWidgetData(context: Context, params: WearWidgetParams): WearWidgetData {
    val isSmallScreen = WatchScreenHelper.isSmallScreen(params)
    return WearWidgetDocument(
      background = MoccaCalculatorWidgetTheme.brush,
      content = {
        RemoteMaterialTheme(
          colorScheme = MoccaCalculatorWidgetTheme.colorScheme,
          content = {
            MoccaCalculatorWidgetContent(context = context, isSmallScreen = isSmallScreen)
          },
        )
      },
    )
  }
}

/**
 * Previews the Mocca calculator widget with squircle screen configurations using [WearWidgetPreview].
 *
 * @param params The widget parameters used to configure the squircle preview.
 *
 * @author marlonlom
 *
 * @see WearWidgetPreview
 */
@Preview(
  name = "Squircle",
  device = "spec:width=1000dp,height=1000dp,dpi=320",
)
@Composable
internal fun MoccaCalculatorSquircleWidgetPreview(
  @PreviewParameter(SquircleAllWidgetPreviewParams::class) params: WearWidgetParams,
) = WearWidgetPreview(widget = MoccaCalculatorWidget(), params = params)

/**
 * Previews the Mocca calculator widget with rectangular screen configurations using [WearWidgetPreview].
 *
 * @param params The widget parameters used to configure the rectangular preview.
 *
 * @author marlonlom
 *
 * @see WearWidgetPreview
 */
@Preview(
  name = "Widget Preview Asset",
  device = "spec:width=1000dp,height=1000dp,dpi=320",
)
@Composable
internal fun MoccaCalculatorRectangularWidgetPreview(
  @PreviewParameter(RectangularAllWidgetPreviewParams::class) params: WearWidgetParams,
) = WearWidgetPreview(widget = MoccaCalculatorWidget(), params = params)

/**
 * Previews the Mocca calculator widget with round screen configurations using [WearWidgetPreview].
 *
 * @param params The widget parameters used to configure the round preview.
 *
 * @author marlonlom
 *
 * @see WearWidgetPreview
 */
@Preview(
  name = "Round",
  device = "spec:width=1000dp,height=1000dp,dpi=320",
)
@Composable
internal fun MoccaCalculatorRoundWidgetPreview(
  @PreviewParameter(RoundAllWidgetPreviewParams::class) params: WearWidgetParams,
) = WearWidgetPreview(widget = MoccaCalculatorWidget(), params = params)
