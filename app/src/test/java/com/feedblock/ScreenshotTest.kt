package com.feedblock

import android.content.pm.PackageInfo
import android.graphics.Bitmap
import android.graphics.Canvas
import android.view.View
import androidx.compose.ui.graphics.asAndroidBitmap
import androidx.compose.ui.test.captureToImage
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.activity.ComponentActivity
import androidx.compose.ui.test.onRoot
import androidx.test.core.app.ApplicationProvider
import org.junit.Assume.assumeTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.RuntimeEnvironment
import org.robolectric.Shadows.shadowOf
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode
import org.robolectric.shadows.ShadowSettings
import java.io.File

/**
 * Renders the real screens to PNG files for a design review (no phone or emulator needed).
 * Off by default; run with -Pshots=<folder>. Each app (FeedBlock / Lite) writes its own files.
 */
@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(sdk = [34], qualifiers = "w393dp-h2400dp-xxhdpi")
class ScreenshotTest {

    @get:Rule val compose = createAndroidComposeRule<ComponentActivity>()
    private val app = ApplicationProvider.getApplicationContext<android.app.Application>()
    private lateinit var prefs: Prefs
    private val out: File? = System.getProperty("shots")?.let { File(it) }
    private val flavor = if (BuildConfig.ACCESSIBILITY) "full" else "lite"

    @Before fun setUp() {
        assumeTrue("screenshots only with -Pshots", out != null)
        out!!.mkdirs()
        prefs = Prefs(app)
        prefs.sp.edit().clear().commit()
        // A typical Indian phone: YouTube, Instagram, WhatsApp, a game, a shopping app.
        listOf("com.google.android.youtube", "com.instagram.android", "com.whatsapp", "com.facebook.katana",
            "in.mohalla.video", "com.netflix.mediaclient", "com.dts.freefiremax", "com.flipkart.android", "in.swiggy.android",
        ).forEach { shadowOf(app.packageManager).installPackage(PackageInfo().apply { packageName = it }) }
    }

    private fun engine(on: Boolean) {
        BlockerService.connected = on
        ShadowSettings.setCanDrawOverlays(on)
        val ops = shadowOf(app.getSystemService(android.app.AppOpsManager::class.java))
        val mode = if (on) android.app.AppOpsManager.MODE_ALLOWED else android.app.AppOpsManager.MODE_IGNORED
        ops.setMode(android.app.AppOpsManager.OPSTR_GET_USAGE_STATS, android.os.Process.myUid(), app.packageName, mode)
        ops.setMode(android.app.AppOpsManager.OPSTR_SYSTEM_ALERT_WINDOW, android.os.Process.myUid(), app.packageName, mode)
    }

    private fun home(name: String, on: Boolean, premium: Boolean = false, qualifiers: String? = null, usageOnly: Boolean = false) {
        qualifiers?.let { RuntimeEnvironment.setQualifiers(it) }
        engine(on)
        if (usageOnly) shadowOf(app.getSystemService(android.app.AppOpsManager::class.java)).setMode(
            android.app.AppOpsManager.OPSTR_GET_USAGE_STATS, android.os.Process.myUid(), app.packageName, android.app.AppOpsManager.MODE_ALLOWED)
        prefs.testerPremium = premium
        compose.mainClock.autoAdvance = false
        compose.setContent {
            FeedBlockTheme {
                HomeScreen(
                    prefs = prefs, version = 0, resumes = 0,
                    serviceOn = on && BuildConfig.ACCESSIBILITY,
                    showAds = false,
                    premiumActions = PremiumActions({}, { emptyList() }, { false }),
                    actions = ScreenActions({}, {}, {}, {}, {}, {}, { 0 }, {}, { false }),
                )
            }
        }
        // Let the installed-apps check (background thread) and the entry animations finish.
        repeat(6) {
            Thread.sleep(150)
            shadowOf(android.os.Looper.getMainLooper()).idle()
            compose.mainClock.advanceTimeBy(500)
        }
        save(name, draw(compose.activity.window.decorView))
    }

    private fun save(name: String, bmp: Bitmap) {
        File(out, "${flavor}_$name.png").outputStream().use { bmp.compress(Bitmap.CompressFormat.PNG, 100, it) }
    }

    @Test fun setupLight() = home("1_setup", on = false)
    @Test fun activeFree() = home("2_active_free", on = true)
    @Test fun activePremiumDark() = home("3_active_premium_dark", on = true, premium = true, qualifiers = "+night")
    @Test fun setupHindi() = home("4_setup_hi", on = false, qualifiers = "+hi")
    @Test fun activeArabic() = home("5_active_ar", on = true, qualifiers = "+ar")
    @Test fun setupHalfDone() = home("8_setup_step2", on = false, usageOnly = true)
    @Test fun setupDark() = home("9_setup_dark", on = false, qualifiers = "+night")
    @Test fun setupSmallPhone() = home("6_setup_small", on = false, qualifiers = "w320dp-h1600dp-hdpi")

    /** Draws a view as it is now (the test framework's own capture waits for a frame that never comes here). */
    private fun draw(v: View): Bitmap {
        val bmp = Bitmap.createBitmap(v.width, v.height, Bitmap.Config.ARGB_8888)
        v.draw(Canvas(bmp))
        return bmp
    }

    @Test fun blockPage() {
        val v: View = BlockScreen(app, onHome = {}).build(app.getString(R.string.guard_blocked_title, "Instagram"), app.getString(R.string.guard_blocked_body))
        val w = 1080; val h = 2400
        v.measure(View.MeasureSpec.makeMeasureSpec(w, View.MeasureSpec.EXACTLY), View.MeasureSpec.makeMeasureSpec(h, View.MeasureSpec.EXACTLY))
        v.layout(0, 0, w, h)
        val bmp = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888)
        v.draw(Canvas(bmp))
        save("7_block_page", bmp)
    }
}
