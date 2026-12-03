package com.feedblock

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import java.time.LocalDate
import java.time.LocalDateTime

/** The App blocking engine's decisions (pure parts). */
class GuardTest {

    private val self = "com.feedblock"
    private val reddit = CustomApps.targetApp("com.reddit.frontpage", "Reddit")
    private val apps = Rules.apps + reddit
    private val defaults: (TargetApp, Feature) -> Boolean = { _, f -> f.defaultOn }

    private fun decide(pkg: String?, monk: Boolean = false, allowed: Set<String> = emptySet(), isOn: (TargetApp, Feature) -> Boolean = defaults) =
        Guard.decide(pkg, self, monk, allowed, apps, isOn)

    @Test fun blocksWholeAppRules() {
        assertEquals(Guard.Verdict.Block("tiktok", "TikTok"), decide("com.zhiliaoapp.musically")) // on by default
        assertEquals(Guard.Verdict.Block("custom:com.reddit.frontpage", "Reddit"), decide("com.reddit.frontpage"))
    }

    @Test fun feedOnlyRulesNeedAccessibilitySoAreLeftAlone() {
        // Instagram Reels is on by default, but it's a feed inside the app, not the whole app.
        assertEquals(Guard.Verdict.Allow, decide("com.instagram.android"))
        assertEquals(Guard.Verdict.Allow, decide("com.google.android.youtube"))
    }

    @Test fun switchedOffAppsOpen() {
        assertEquals(Guard.Verdict.Allow, decide("com.zhiliaoapp.musically", isOn = { _, _ -> false }))
        assertEquals(Guard.Verdict.Allow, decide("com.android.chrome"))
        assertEquals(Guard.Verdict.Allow, decide(null)) // nothing known yet: do nothing
    }

    @Test fun phoneEssentialsAreNeverBlocked() {
        val everything: (TargetApp, Feature) -> Boolean = { _, _ -> true }
        for (pkg in listOf(self, "com.android.settings", "com.sec.android.app.launcher", "com.google.android.dialer",
            "com.google.android.inputmethod.latin", "com.samsung.android.incallui", "com.android.systemui")) {
            assertEquals(pkg, Guard.Verdict.Allow, decide(pkg, monk = true, isOn = everything))
        }
    }

    @Test fun monkModeClosesEverythingElse() {
        val allowed = setOf("com.truecaller", "com.google.android.apps.maps") // dialer + a user extra
        assertEquals(Guard.Verdict.Block(Stats.MONK, null), decide("com.android.chrome", monk = true, allowed = allowed))
        assertEquals(Guard.Verdict.Block(Stats.MONK, null), decide("com.whatsapp", monk = true, allowed = allowed))
        assertEquals(Guard.Verdict.Allow, decide("com.google.android.apps.maps", monk = true, allowed = allowed))
        assertEquals(Guard.Verdict.Allow, decide("com.truecaller", monk = true, allowed = allowed))
    }

    @Test fun examHoursCloseTheChosenGroups() {
        val plan = StudyPlan(enabled = true, startMinute = 6 * 60, endMinute = 13 * 60)
        val study = LocalDate.of(2026, 11, 16).atTime(9, 0)
        val evening = LocalDate.of(2026, 11, 16).atTime(20, 0)
        fun at(t: LocalDateTime): (TargetApp, Feature) -> Boolean = { a, f -> Policy.isOn(a, f, { _, _ -> false }, true, plan, t) }
        assertEquals(Guard.Verdict.Block("bgmi", "BGMI"), decide("com.pubg.imobile", isOn = at(study)))
        assertEquals(Guard.Verdict.Allow, decide("com.pubg.imobile", isOn = at(evening)))
        assertEquals(Guard.Verdict.Allow, decide("com.google.android.youtube", isOn = at(study))) // lectures
    }

    @Test fun foregroundIsTheLatestResumedApp() {
        val ev = listOf(
            Guard.Event("com.android.chrome", 100, Guard.RESUMED),
            Guard.Event("com.zhiliaoapp.musically", 300, Guard.RESUMED),
            Guard.Event("com.android.chrome", 400, 2), // paused: not a new front app
        )
        assertEquals("com.zhiliaoapp.musically" to 300L, Guard.latestForeground(ev, null, 0))
        assertEquals("com.x" to 500L, Guard.latestForeground(ev, "com.x", 500)) // older events don't override
        assertEquals("com.x" to 500L, Guard.latestForeground(emptyList(), "com.x", 500))
    }

    @Test fun runsOnlyWhenSomethingWholeAppIsOn() {
        val nothing: (TargetApp, Feature) -> Boolean = { _, _ -> false }
        assertFalse(Guard.needed(false, false, Rules.apps, nothing))
        assertTrue(Guard.needed(true, false, Rules.apps, nothing))   // Monk mode
        assertTrue(Guard.needed(false, true, Rules.apps, nothing))   // exam plan may force groups
        assertTrue(Guard.needed(false, false, Rules.apps, defaults)) // TikTok is on by default
        val onlyReels: (TargetApp, Feature) -> Boolean = { a, f -> a.id == "instagram" && f.id == "reels" }
        assertFalse(Guard.needed(false, false, Rules.apps, onlyReels)) // feeds need Accessibility, not this
    }
}
