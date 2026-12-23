/*
 * Copyright 2024 Marlonlom
 * SPDX-License-Identifier: Apache-2.0
 */
package dev.marlonlom.mocca.wearos.ui.util

import android.content.Intent
import dev.marlonlom.mocca.wearos.ui.util.WidgetLaunchGuard.lastConsumedToken

/**
 * Guards widget-triggered launches against stale or re-delivered [Intent]s in memory.
 *
 * Tracks the last consumed launch token and rejects intents launched from history so
 * returning from Recents does not re-apply an earlier widget action. Note that this guard
 * does not survive process death.
 *
 * @author marlonlom
 *
 */
object WidgetLaunchGuard {

  /** Token of the most recently consumed widget launch within the current process. */
  private var lastConsumedToken: String? = null

  /**
   * Determines whether the widget launch extras in [intent] should be consumed.
   *
   * Returns `false` if [intent] is `null`, was launched with [Intent.FLAG_ACTIVITY_LAUNCHED_FROM_HISTORY],
   * or carries a token matching [lastConsumedToken]. Otherwise, records any non-null token under
   * [tokenKey] and returns `true`.
   *
   * @param intent Incoming launch intent to evaluate.
   * @param tokenKey Extras key holding the unique launch token.
   * @return `true` if the intent represents a fresh widget launch; `false` otherwise.
   */
  fun shouldConsume(intent: Intent?, tokenKey: String = "EXTRA_WIDGET_TOKEN"): Boolean {
    if (intent == null) return false
    val launchedFromHistory = intent.flags and Intent.FLAG_ACTIVITY_LAUNCHED_FROM_HISTORY
    if (launchedFromHistory != 0) {
      return false
    }
    val token = intent.getStringExtra(tokenKey) ?: return true
    if (token == lastConsumedToken) return false
    lastConsumedToken = token
    return true
  }

  internal fun resetForTests() {
    lastConsumedToken = null
  }
}
