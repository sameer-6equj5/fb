package com.feedblock

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.time.DayOfWeek
import java.time.LocalDate
import java.time.LocalDateTime

class PremiumTest {

    private val mon = LocalDate.of(2026, 11, 16) // a Monday
    private fun at(day: LocalDate, h: Int, m: Int = 0) = day.atTime(h, m)
    private val morning = StudyPlan(enabled = true, startMinute = 6 * 60, endMinute = 13 * 60)
    private val night = StudyPlan(enabled = true, startMinute = 22 * 60, endMinute = 6 * 60, days = setOf(DayOfWeek.MONDAY))

    // ---- study hours ----

    @Test fun daytimeHours() {
        assertTrue(Schedule.isStudyTime(morning, at(mon, 6)))
        assertTrue(Schedule.isStudyTime(morning, at(mon, 12, 59)))
        assertFalse(Schedule.isStudyTime(morning, at(mon, 13)))
        assertFalse(Schedule.isStudyTime(morning, at(mon, 5, 59)))
    }

    @Test fun hoursAcrossMidnightBelongToTheStartDay() {
        assertTrue(Schedule.isStudyTime(night, at(mon, 23)))
        assertTrue(Schedule.isStudyTime(night, at(mon.plusDays(1), 5, 30))) // Tuesday early morning, Monday's session
        assertFalse(Schedule.isStudyTime(night, at(mon.plusDays(1), 23))) // Tuesday isn't a study day
        assertFalse(Schedule.isStudyTime(night, at(mon, 5))) // Sunday wasn't a study day
    }

    @Test fun offOrEmptyPlansNeverStudy() {
        assertFalse(Schedule.isStudyTime(morning.copy(enabled = false), at(mon, 9)))
        assertFalse(Schedule.isStudyTime(morning.copy(days = emptySet()), at(mon, 9)))
        assertFalse(Schedule.isStudyTime(morning.copy(endMinute = 6 * 60), at(mon, 9)))
    }

    @Test fun nextBoundaryIsTheNextStartOrEnd() {
        assertEquals(at(mon, 6), Schedule.nextBoundary(morning, at(mon, 5, 10)))
        assertEquals(at(mon, 13), Schedule.nextBoundary(morning, at(mon, 9, 30)))
        assertEquals(at(mon.plusDays(1), 6), Schedule.nextBoundary(night, at(mon, 23)))
        assertNull(Schedule.nextBoundary(morning.copy(enabled = false), at(mon, 9)))
    }

    @Test fun examCountdown() {
        val p = morning.copy(examDate = mon.plusDays(42))
        assertEquals(42L, Schedule.daysToExam(p, mon))
        assertEquals(0L, Schedule.daysToExam(p, mon.plusDays(42)))
        assertNull(Schedule.daysToExam(morning, mon))
    }

    // ---- exam mode overrides ----

    private fun app(id: String) = Rules.apps.first { it.id == id }
    private fun feature(appId: String, f: String) = app(appId).features.first { it.id == f }
    private val nothingChosen: (TargetApp, Feature) -> Boolean = { _, _ -> false }
    private val study: LocalDateTime = at(mon, 9)
    private val evening: LocalDateTime = at(mon, 20)

    private fun on(appId: String, f: String, premium: Boolean = true, now: LocalDateTime = study, plan: StudyPlan = morning) =
        Policy.isOn(app(appId), feature(appId, f), nothingChosen, premium, plan, now)

    @Test fun studyTimeForcesFeedsAndChosenGroups() {
        assertTrue(on("instagram", "reels"))
        assertTrue(on("youtube", "shorts"))
        assertTrue(on("bgmi", "all")) // games are in the default groups
        assertTrue(on("hotstar", "all"))
        assertTrue(on("moj", "all"))
        assertFalse(on("instagram", "all")) // social apps aren't whole-blocked by default
        assertTrue(on("instagram", "all", plan = morning.copy(groups = morning.groups + ExamGroup.SOCIAL)))
    }

    @Test fun youtubeIsNeverShutWholeSoLecturesWork() {
        val everything = morning.copy(groups = ExamGroup.entries.toSet())
        assertFalse(on("youtube", "all", plan = everything))
        assertNull(app("youtube").examGroup)
        assertTrue(Rules.allPackages.none { it.startsWith("org.telegram") })
    }

    @Test fun noOverridesOutsideStudyTimeOrWithoutPremium() {
        assertFalse(on("bgmi", "all", now = evening))
        assertFalse(on("instagram", "reels", now = evening))
        assertFalse(on("bgmi", "all", premium = false))
    }

    @Test fun usersOwnChoicesAlwaysApply() {
        val chosen: (TargetApp, Feature) -> Boolean = { a, f -> a.id == "ludo" && f.wholeApp }
        assertTrue(Policy.isOn(app("ludo"), feature("ludo", "all"), chosen, premium = false, plan = morning, now = evening))
    }

    @Test fun everyGameAndStreamingAppHasItsGroup() {
        Rules.apps.filter { it.section == Section.GAMES }.forEach { assertEquals(it.name, ExamGroup.GAMES, it.examGroup) }
        Rules.apps.filter { it.section == Section.STREAMING }.forEach { assertEquals(it.name, ExamGroup.STREAMING, it.examGroup) }
        Rules.apps.filter { it.section == Section.SHORT_VIDEO }.forEach { assertEquals(it.name, ExamGroup.SHORT_VIDEO, it.examGroup) }
    }

    // ---- strict mode ----

    @Test fun strictOnlyLetsSwitchesGoOn() {
        assertTrue(Strict.mayChange(strictActive = true, turningOn = true))
        assertFalse(Strict.mayChange(strictActive = true, turningOn = false))
        assertTrue(Strict.mayChange(strictActive = false, turningOn = false))
    }

    @Test fun turningStrictOffNeedsTheWaitThenExpires() {
        val t0 = 1_000_000L
        assertEquals(Strict.OffRequest.None, Strict.offRequest(0L, t0))
        assertTrue(Strict.offRequest(t0, t0 + 1_000) is Strict.OffRequest.Waiting)
        assertEquals(Strict.OffRequest.Ready, Strict.offRequest(t0, t0 + Strict.WAIT_MS))
        assertEquals(Strict.OffRequest.None, Strict.offRequest(t0, t0 + Strict.WAIT_MS + Strict.CONFIRM_WINDOW_MS))
        // Moving the clock back doesn't skip the wait.
        assertEquals(Strict.OffRequest.Waiting(Strict.WAIT_MS), Strict.offRequest(t0, t0 - 5_000))
    }

    @Test fun strictPhraseIgnoresInvisibleDifferences() {
        assertTrue(Strict.phraseMatches("  i will LOSE focus ", "I will lose focus"))
        assertTrue(Strict.phraseMatches("मेरा मन भटकेगा", "मेरा\u200D मन भटकेगा"))
        assertTrue(Strict.phraseMatches("e\u0301", "\u00E9")) // é typed as e + accent
        assertFalse(Strict.phraseMatches("I will focus", "I will lose focus"))
    }

    // ---- Zen mode ----

    @Test fun zenKeepsCallsMessagesAndSystemScreensOpen() {
        val essentials = setOf("com.truecaller", "com.whatsapp") // e.g. default dialer + a user extra
        assertTrue(Zen.isAllowed("com.google.android.dialer", emptySet()))
        assertTrue(Zen.isAllowed("com.google.android.apps.messaging", emptySet()))
        assertTrue(Zen.isAllowed("com.android.settings", emptySet()))
        assertTrue(Zen.isAllowed("com.sec.android.app.launcher", emptySet()))
        assertTrue(Zen.isAllowed("com.google.android.inputmethod.latin", emptySet()))
        assertTrue(Zen.isAllowed("com.feedblock", emptySet()))
        assertTrue(Zen.isAllowed("com.truecaller", essentials))
        assertTrue(Zen.isAllowed("com.whatsapp", essentials))
    }

    @Test fun zenClosesEverythingElse() {
        assertFalse(Zen.isAllowed("com.instagram.android", emptySet()))
        assertFalse(Zen.isAllowed("com.google.android.youtube", emptySet()))
        assertFalse(Zen.isAllowed("com.pubg.imobile", emptySet()))
        assertFalse(Zen.isAllowed("com.android.chrome", emptySet()))
        assertFalse(Zen.isAllowed("com.whatsapp", emptySet()))
        assertFalse(Zen.isAllowed("com.whatsapp.w4b", emptySet()))
    }

    @Test fun zenTiming() {
        assertTrue(Zen.isActive(2_000L, 1_000L))
        assertFalse(Zen.isActive(1_000L, 1_000L))
        assertFalse(Zen.isActive(0L, 1_000L))
        assertTrue(Zen.isActive(Long.MAX_VALUE, System.currentTimeMillis())) // "until I turn it off"
    }

    @Test fun monkNeverClosesTheCallScreen() {
        assertTrue(Zen.isAllowed("com.samsung.android.incallui", emptySet()))
        assertTrue(Zen.isAllowed("com.android.server.telecom", emptySet()))
    }
}
