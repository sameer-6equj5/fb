package com.feedblock

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class KeepAliveTest {

    private fun need(battery: Boolean = false, aggressive: Boolean = false, opened: Boolean = false, a11y: Boolean = true, guard: Boolean = false) =
        KeepAlive.cardNeeded(battery, aggressive, opened, a11y, guard)

    @Test fun hiddenWhenNothingIsOnToKeepAlive() {
        assertFalse(need(aggressive = true, a11y = false, guard = false))
    }

    @Test fun pixelOrSamsungWithAccessibilityOnlyIsLeftAlone() {
        assertFalse(need(battery = false, aggressive = false, a11y = true, guard = false))
    }

    @Test fun appBlockingAlwaysWantsBatteryFreedom() {
        assertTrue(need(battery = false, aggressive = false, a11y = false, guard = true))
        assertFalse(need(battery = true, aggressive = false, a11y = false, guard = true))
    }

    @Test fun xiaomiNeedsBothStepsThenTheCardGoes() {
        assertTrue(need(battery = false, aggressive = true, opened = false))
        assertTrue(need(battery = true, aggressive = true, opened = false))
        assertTrue(need(battery = false, aggressive = true, opened = true))
        assertFalse(need(battery = true, aggressive = true, opened = true))
    }

    @Test fun knowsTheBatteryKillers() {
        assertTrue(KeepAlive.aggressiveMaker("Xiaomi", "Redmi"))
        assertTrue(KeepAlive.aggressiveMaker("vivo", "vivo"))
        assertTrue(KeepAlive.aggressiveMaker("OPPO", "realme"))
        assertFalse(KeepAlive.aggressiveMaker("Google", "google"))
        assertFalse(KeepAlive.aggressiveMaker("samsung", "samsung"))
    }
}
