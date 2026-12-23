/*
 * Copyright 2024 Marlonlom
 * SPDX-License-Identifier: Apache-2.0
 */
package dev.marlonlom.mocca.wearos.ui.main

import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import dev.marlonlom.mocca.wearos.ui.theme.MoccaWearosTheme

/**
 * Smartwatch activity class.
 *
 * @author marlonlom
 */
class SmartwatchActivity : ComponentActivity() {

  /** Current intent holding state or action information. */
  private var wearAppState by mutableStateOf<WearAppState>(WearAppState.Unknown)

  override fun onCreate(savedInstanceState: Bundle?) {
    installSplashScreen()
    super.onCreate(savedInstanceState)
    if (savedInstanceState == null) {
      handleIntent(intent)
    }
    setupContent()
  }

  override fun onNewIntent(intent: Intent) {
    super.onNewIntent(intent)
    setIntent(intent)
    handleIntent(intent)
  }

  /**
   * Resolves [WearAppState] from [sourceIntent], logs the result, updates [wearAppState], and
   * replaces the activity's stored intent with a plain `ACTION_MAIN` intent.
   *
   * @param sourceIntent Incoming intent to evaluate, or `null` if unavailable.
   */
  private fun handleIntent(sourceIntent: Intent?) {
    val state = WearAppState.fromIntent(sourceIntent)
    Log.d("SmartwatchActivity", "[handleIntent] state=$state")
    wearAppState = state
    intent = Intent(Intent.ACTION_MAIN)
  }

  /** Sets up the Compose content and evaluates the application state from the current intent. */
  private fun setupContent() {
    setContent {
      MoccaWearosTheme {
        WearAppContent(wearAppState = { wearAppState })
      }
    }
  }
}
