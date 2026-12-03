package com.feedblock

import android.app.AppOpsManager
import android.app.Application
import android.app.usage.UsageStatsManager
import android.content.Context
import android.content.Intent
import android.os.PowerManager
import android.os.Process
import android.view.WindowManager
import androidx.test.core.app.ApplicationProvider
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.Robolectric
import org.robolectric.RobolectricTestRunner
import org.robolectric.Shadows.shadowOf
import org.robolectric.annotation.Config
import org.robolectric.shadow.api.Shadow
import org.robolectric.shadows.ShadowSettings
import org.robolectric.shadows.ShadowWindowManagerImpl

/**
 * The App blocking engine on a simulated phone: real service, real overlay window, real
 * Usage access events (fed in by the test), real permission checks.
 */
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34, 36])
class GuardServiceTest {

    private val app: Application = ApplicationProvider.getApplicationContext()
    private lateinit var prefs: Prefs

    @Before fun setUp() {
        prefs = Prefs(app)
        prefs.sp.edit().clear().commit()
        GuardService.running = false // a service left over from another test
        Guard.stopReturning(app)
        grant(usage = true, overlay = true)
        shadowOf(app.getSystemService(PowerManager::class.java)).setIsInteractive(true)
    }

    private fun grant(usage: Boolean, overlay: Boolean) {
        ShadowSettings.setCanDrawOverlays(overlay)
        shadowOf(app.getSystemService(AppOpsManager::class.java)).setMode(
            AppOpsManager.OPSTR_SYSTEM_ALERT_WINDOW, Process.myUid(), app.packageName,
            if (overlay) AppOpsManager.MODE_ALLOWED else AppOpsManager.MODE_IGNORED,
        )
        shadowOf(app.getSystemService(AppOpsManager::class.java)).setMode(
            AppOpsManager.OPSTR_GET_USAGE_STATS, Process.myUid(), app.packageName,
            if (usage) AppOpsManager.MODE_ALLOWED else AppOpsManager.MODE_IGNORED,
        )
    }

    /** The user opens [pkg]. */
    private var last = 0L
    private fun open(pkg: String) {
        // Time moves on (the simulated clock is frozen otherwise), then Android logs the event.
        Thread.sleep(3) // usage events carry real wall-clock times; keep each one distinct
        last = System.currentTimeMillis()
        shadowOf(app.getSystemService(UsageStatsManager::class.java)).addEvent(pkg, last, Guard.RESUMED)
    }

    private fun idle(ms: Long) = shadowOf(android.os.Looper.getMainLooper()).idleFor(java.time.Duration.ofMillis(ms))

    private fun start(): GuardService = Robolectric.buildService(GuardService::class.java).create().startCommand(0, 1).get()

    private fun overlays(): Int =
        (Shadow.extract<Any>(app.getSystemService(Context.WINDOW_SERVICE) as WindowManager) as ShadowWindowManagerImpl).views.size

    private fun startedHome(): Boolean {
        var i: Intent? = shadowOf(app).nextStartedActivity
        while (i != null) {
            if (i.hasCategory(Intent.CATEGORY_HOME)) return true
            i = shadowOf(app).nextStartedActivity
        }
        return false
    }

    @Test fun closesABlockedAppAndCountsIt() {
        open("com.zhiliaoapp.musically") // TikTok: blocked by default
        val s = start()
        s.check()
        assertEquals(1, overlays())
        assertFalse(startedHome()) // the page shows for a moment first...
        idle(BlockScreen.HOLD_MS + 100)
        assertTrue(startedHome()) // ...then Home
        assertEquals(1, prefs.blockedToday())
        // Still in front on the next check: still covered, but counted once and Home not spammed.
        s.check()
        assertEquals(1, overlays())
        assertFalse(startedHome())
        assertEquals(1, prefs.blockedToday())
    }

    @Test fun theBlockedPageGoesAwayOnceTheAppIsLeft() {
        open("com.zhiliaoapp.musically")
        val s = start()
        s.check()
        assertEquals(1, overlays())
        open("com.sec.android.app.launcher") // the home screen came up
        s.check()
        assertEquals(0, overlays())
    }

    @Test fun otherAppsAreLeftAlone() {
        open("com.android.chrome")
        val s = start()
        s.check()
        assertEquals(0, overlays())
        assertFalse(startedHome())
        open("com.instagram.android") // feed rules need Accessibility; the app itself opens
        s.check()
        assertEquals(0, overlays())
    }

    @Test fun monkModeClosesEverythingButCallsAndTexts() {
        prefs.testerPremium = true
        prefs.zenUntil = System.currentTimeMillis() + 30 * 60_000L
        open("com.android.chrome")
        val s = start()
        s.check()
        assertEquals(1, overlays())
        idle(BlockScreen.HOLD_MS + 100)
        assertTrue(startedHome())
        open("com.google.android.dialer")
        s.check()
        assertEquals(0, overlays())
        open("com.android.settings")
        s.check()
        assertEquals(0, overlays())
    }

    @Test fun addedAppsAreClosedToo() {
        prefs.addCustom("com.reddit.frontpage", "Reddit")
        open("com.reddit.frontpage")
        val s = start()
        s.check()
        assertEquals(1, overlays())
    }

    @Test fun screenOffClearsThePage() {
        open("com.zhiliaoapp.musically")
        val s = start()
        s.check()
        assertEquals(1, overlays())
        app.sendBroadcast(Intent(Intent.ACTION_SCREEN_OFF))
        shadowOf(android.os.Looper.getMainLooper()).idle()
        assertEquals(0, overlays())
    }

    @Test fun withoutPermissionsItDoesNotRun() {
        grant(usage = false, overlay = true)
        val s = Robolectric.buildService(GuardService::class.java).create()
        s.startCommand(0, 1)
        assertTrue(shadowOf(s.get()).isStoppedBySelf)
        s.destroy()
        assertFalse(GuardService.running)
    }

    @Test fun permissionTakenAwayStopsItAndClearsThePage() {
        open("com.zhiliaoapp.musically")
        val s = start()
        s.check()
        assertEquals(1, overlays())
        grant(usage = true, overlay = false)
        assertFalse(Guard.hasOverlay(app))
        repeat(GuardService.RECHECK_EVERY) { s.check() }
        assertEquals(0, overlays())
        assertTrue(shadowOf(s).isStoppedBySelf)
    }

    @Test fun nothingToBlockMeansNotRunning() {
        val tiktok = Rules.apps.first { it.id == "tiktok" }
        prefs.set(tiktok, tiktok.features.single { it.wholeApp }, false)
        // Other default-on whole-app rules (e.g. short-video apps) off too:
        Rules.apps.forEach { a -> a.features.filter { it.wholeApp && it.defaultOn }.forEach { prefs.set(a, it, false) } }
        assertFalse(Guard.needed(prefs))
        Guard.sync(app, prefs, accessibilityApp = false)
        assertNull(shadowOf(app).nextStartedService)
        // Switching one on starts it.
        prefs.set(tiktok, tiktok.features.single { it.wholeApp }, true)
        Guard.sync(app, prefs, accessibilityApp = false)
        assertEquals(GuardService::class.java.name, shadowOf(app).nextStartedService?.component?.className)
    }

    @Test fun comesBackAfterAPermissionIsGiven() {
        grant(usage = false, overlay = false)
        Guard.returnWhenGranted(app)
        grant(usage = true, overlay = false) // the user flips the switch in Settings
        shadowOf(android.os.Looper.getMainLooper()).idleFor(java.time.Duration.ofMillis(400))
        assertEquals(MainActivity::class.java.name, shadowOf(app).nextStartedActivity?.component?.className)
        // Only once: a second change doesn't open it again.
        grant(usage = true, overlay = true)
        shadowOf(android.os.Looper.getMainLooper()).idleFor(java.time.Duration.ofMillis(400))
        assertNull(shadowOf(app).nextStartedActivity)
    }

    @Test fun neverStartsInFeedBlock() {
        // FeedBlock (Accessibility) has no App blocking engine, even with both permissions given.
        assertTrue(Guard.needed(prefs)) // TikTok is blocked by default
        Guard.sync(app, prefs, accessibilityApp = true)
        assertNull(shadowOf(app).nextStartedService)
        assertFalse(Guard.anyEngine(app, accessibilityApp = true)) // its Accessibility service isn't on
        assertTrue(Guard.anyEngine(app, accessibilityApp = false))
    }

    // ---- the engine's own loop, with simulated time running (no manual check() calls) ----


    @Test fun loopCoversAndUncoversByItself() {
        start()
        idle(600)
        assertEquals(0, overlays())
        open("com.zhiliaoapp.musically")
        idle(600)
        assertEquals(1, overlays())
        idle(BlockScreen.HOLD_MS)
        assertTrue(startedHome())
        open("com.sec.android.app.launcher")
        idle(600)
        assertEquals(0, overlays())
    }

    @Test fun loopPausesWithTheScreenOffAndResumesWhenOn() {
        start()
        idle(600)
        val pm = shadowOf(app.getSystemService(PowerManager::class.java))
        pm.setIsInteractive(false)
        app.sendBroadcast(Intent(Intent.ACTION_SCREEN_OFF))
        idle(600)
        open("com.zhiliaoapp.musically") // e.g. a notification opened it on the lock screen
        idle(2_000)
        assertEquals(0, overlays()) // no checks while the screen is off
        pm.setIsInteractive(true)
        app.sendBroadcast(Intent(Intent.ACTION_SCREEN_ON))
        idle(600)
        assertEquals(1, overlays())
    }

    @Test fun manySwitchesAtOnceAreHandledOnce() {
        val s = start()
        idle(600)
        val apps = (1..150).map { CustomApps.Installed("com.example.app$it", "App $it") }
        prefs.blockAll(apps, emptySet())
        idle(600)
        open("com.example.app77")
        idle(600)
        assertEquals(1, overlays())
        assertFalse(shadowOf(s).isStoppedBySelf)
    }

    @Test fun startsAfterARestart() {
        org.junit.Assume.assumeFalse("FeedBlock Lite only", BuildConfig.ACCESSIBILITY)
        GuardBootReceiver().onReceive(app, Intent(Intent.ACTION_BOOT_COMPLETED))
        assertEquals(GuardService::class.java.name, shadowOf(app).nextStartedService?.component?.className)
    }
}
