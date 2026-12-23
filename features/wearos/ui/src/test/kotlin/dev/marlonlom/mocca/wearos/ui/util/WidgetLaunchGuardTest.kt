/*
 * Copyright 2024 Marlonlom
 * SPDX-License-Identifier: Apache-2.0
 */
package dev.marlonlom.mocca.wearos.ui.util

import android.content.Intent
import io.mockk.every
import io.mockk.mockk
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.FixMethodOrder
import org.junit.Test
import org.junit.runners.MethodSorters

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
internal class WidgetLaunchGuardTest {

  @Before
  fun setUp() {
    WidgetLaunchGuard.resetForTests()
  }

  @Test
  fun `rejects history flag even with token`() {
    val intent = mockk<Intent> {
      every { flags } returns Intent.FLAG_ACTIVITY_LAUNCHED_FROM_HISTORY
      every { getStringExtra("EXTRA_WIDGET_TOKEN") } returns "token-1"
    }

    assertFalse(WidgetLaunchGuard.shouldConsume(intent))
  }

  @Test
  fun `consumes first token and rejects repeated token`() {
    val intent = mockk<Intent> {
      every { flags } returns 0
      every { getStringExtra("EXTRA_WIDGET_TOKEN") } returns "token-1"
    }

    assertTrue(WidgetLaunchGuard.shouldConsume(intent))
    assertFalse(WidgetLaunchGuard.shouldConsume(intent))
  }
}
