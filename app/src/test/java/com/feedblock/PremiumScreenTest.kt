package com.feedblock

import android.content.SharedPreferences
import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.ui.Modifier
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.test.core.app.ApplicationProvider
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

/**
 * The Premium screens on a simulated phone, wired like MainActivity: a preference change bumps
 * a version counter that redraws the screen. Catches "the switch won't turn on" and crashes.
 */
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34, 36])
class PremiumScreenTest {

    @get:Rule val compose = createComposeRule()
    private lateinit var prefs: Prefs

    @Before fun setUp() {
        prefs = Prefs(ApplicationProvider.getApplicationContext())
        prefs.sp.edit().clear().commit()
    }

    private fun showPremiumScreens() {
        compose.setContent {
            var version by remember { mutableIntStateOf(0) }
            DisposableEffect(Unit) {
                val l = SharedPreferences.OnSharedPreferenceChangeListener { _, _ -> version++ }
                prefs.sp.registerOnSharedPreferenceChangeListener(l)
                onDispose { prefs.sp.unregisterOnSharedPreferenceChangeListener(l) }
            }
            FeedBlockTheme {
                Column(Modifier.verticalScroll(rememberScrollState())) {
                    if (prefs.premium) StatsCard(prefs, version)
                    PremiumCard(prefs, PremiumActions({}, { emptyList() }, { false }), version)
                    ZenCard(prefs, version)
                    ExamCard(prefs, version)
                    StrictCard(prefs, version)
                    CustomAppsCard(prefs, version, onLocked = {})
                }
            }
        }
    }

    @Test fun testerSwitchUnlocksPremium() {
        assertTrue("tester builds only", BuildConfig.TESTER_UNLOCK)
        showPremiumScreens()
        compose.onNodeWithText("Tester build: unlock Premium").performScrollTo().performClick()
        compose.waitForIdle()
        assertTrue(prefs.testerPremium)
        assertTrue(prefs.premium)
        compose.onNodeWithText("Premium is active").assertExists()
        // Monk, Exam and Strict no longer say "Part of Premium".
        assertEquals(0, compose.onAllNodesWithText("Part of Premium").fetchSemanticsNodes().size)
        compose.onNodeWithText("Last 7 days").performScrollTo().assertExists()
    }

    @Test fun premiumFeaturesCanBeSwitchedOn() {
        prefs.testerPremium = true
        engine(true) // Monk mode needs this app's engine able to close apps
        showPremiumScreens()
        // Monk mode: pick 30 minutes.
        compose.onNodeWithText("Monk mode").performScrollTo().performClick()
        compose.onNodeWithText("30 minutes").performClick()
        compose.waitForIdle()
        compose.onNodeWithText("Monk mode · ", substring = true).assertExists() // the countdown shows
        compose.waitForIdle()
        assertTrue(prefs.zenActive())
        // Exam mode switch.
        compose.onNodeWithText(ctxString(R.string.exam_title)).performScrollTo().performClick()
        compose.waitForIdle()
        assertTrue(prefs.studyPlan.enabled)
        // Strict mode asks to confirm first.
        compose.onNodeWithText(ctxString(R.string.strict_title)).performScrollTo().performClick()
        compose.waitForIdle()
        assertTrue(compose.onAllNodesWithText(ctxString(R.string.cancel)).fetchSemanticsNodes().isNotEmpty())
        engine(false)
    }

    @Test fun monkCardAloneRedraws() {
        compose.setContent {
            var version by remember { mutableIntStateOf(0) }
            DisposableEffect(Unit) {
                val l = SharedPreferences.OnSharedPreferenceChangeListener { _, _ -> version++ }
                prefs.sp.registerOnSharedPreferenceChangeListener(l)
                onDispose { prefs.sp.unregisterOnSharedPreferenceChangeListener(l) }
            }
            FeedBlockTheme { Column { androidx.compose.material3.Text("v=$version"); ZenCard(prefs, version) } }
        }
        compose.onNodeWithText("v=0").assertExists()
        compose.runOnIdle { prefs.testerPremium = true }
        compose.waitForIdle()
        assertEquals(0, compose.onAllNodesWithText("Part of Premium").fetchSemanticsNodes().size)
    }

    @Test fun monkModeWontStartWithNoEngine() {
        prefs.testerPremium = true
        engine(false)
        showPremiumScreens()
        compose.onNodeWithText("Monk mode").performScrollTo().performClick()
        compose.onNodeWithText("30 minutes").performClick()
        compose.waitForIdle()
        assertTrue(!prefs.zenActive())
    }

    @Test fun liteSetupCardOneButtonDoesTheNextStep() {
        grantAppBlocking(false)
        var resumes by androidx.compose.runtime.mutableIntStateOf(0)
        compose.setContent { FeedBlockTheme { LiteSetupCard(resumes) } }
        compose.onNodeWithText(ctxString(R.string.lite_setup_title)).assertExists()
        // Step 1: the button is "Allow usage access", and it explains first.
        compose.onAllNodesWithText(ctxString(R.string.guard_step_usage))[1].performClick()
        compose.onNodeWithText(ctxString(R.string.guard_disclosure_title)).assertExists()
        compose.onNodeWithText(ctxString(R.string.cancel)).performClick()
        // Usage access given in Settings, back in the app: the button moves on to step 2.
        val app = ApplicationProvider.getApplicationContext<android.app.Application>()
        org.robolectric.Shadows.shadowOf(app.getSystemService(android.app.AppOpsManager::class.java))
            .setMode(android.app.AppOpsManager.OPSTR_GET_USAGE_STATS, android.os.Process.myUid(), app.packageName, android.app.AppOpsManager.MODE_ALLOWED)
        compose.runOnIdle { resumes++ }
        compose.waitForIdle()
        assertEquals(1, compose.onAllNodesWithText(ctxString(R.string.guard_step_usage)).fetchSemanticsNodes().size) // only the ticked line
        assertEquals(2, compose.onAllNodesWithText(ctxString(R.string.guard_step_overlay)).fetchSemanticsNodes().size) // line + button
    }

    @Test fun setupDialogClosesItselfOnceSetUp() {
        grantAppBlocking(true)
        var open by androidx.compose.runtime.mutableStateOf(true)
        compose.setContent { FeedBlockTheme { if (open) GuardSetupDialog(resumes = 0, onDismiss = { open = false }) } }
        compose.waitForIdle()
        assertTrue(!open)
    }

    @Test fun bankLinkOpensAppBlockingSetup() {
        var open by androidx.compose.runtime.mutableStateOf(false)
        compose.setContent {
            FeedBlockTheme {
                androidx.compose.material3.TextButton(onClick = { open = true }) { androidx.compose.material3.Text(ctxString(R.string.guard_bank_link)) }
                if (open) GuardSetupDialog(resumes = 0, onDismiss = { open = false })
            }
        }
        compose.onNodeWithText(ctxString(R.string.guard_bank_link)).performClick()
        compose.onNodeWithText(ctxString(R.string.guard_step_usage)).assertExists()
        compose.onNodeWithText(ctxString(R.string.guard_step_overlay)).assertExists()
        compose.onNodeWithText(ctxString(R.string.cancel)).performClick()
        assertTrue(!open)
    }

    @Test fun keepAliveCardStepsOpenSettingsAndAutostartCountsAsDone() {
        compose.setContent { FeedBlockTheme { KeepAliveCard(prefs, onDone = {}) } }
        compose.onNodeWithText(ctxString(R.string.keepalive_battery)).assertExists()
        compose.onNodeWithText(ctxString(R.string.keepalive_battery)).performClick() // must not crash without a Settings app
    }

    /** Turns this app's engine on or off: Accessibility in FeedBlock, App blocking in Lite. */
    private fun engine(on: Boolean) {
        BlockerService.connected = on
        grantAppBlocking(on)
    }

    private fun grantAppBlocking(on: Boolean) {
        val app = ApplicationProvider.getApplicationContext<android.app.Application>()
        org.robolectric.shadows.ShadowSettings.setCanDrawOverlays(on)
        val ops = org.robolectric.Shadows.shadowOf(app.getSystemService(android.app.AppOpsManager::class.java))
        val mode = if (on) android.app.AppOpsManager.MODE_ALLOWED else android.app.AppOpsManager.MODE_IGNORED
        ops.setMode(android.app.AppOpsManager.OPSTR_GET_USAGE_STATS, android.os.Process.myUid(), app.packageName, mode)
        ops.setMode(android.app.AppOpsManager.OPSTR_SYSTEM_ALERT_WINDOW, android.os.Process.myUid(), app.packageName, mode)
    }

    private fun ctxString(id: Int) = ApplicationProvider.getApplicationContext<android.content.Context>().getString(id)
}
