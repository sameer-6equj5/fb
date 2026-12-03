package com.feedblock

import java.time.DayOfWeek
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.temporal.ChronoUnit

/** Which kinds of whole apps exam mode shuts during study hours. YouTube is never one of them. */
enum class ExamGroup { SOCIAL, SHORT_VIDEO, STREAMING, GAMES }

/**
 * Exam mode (premium): an exam date for the countdown, and study hours during which every feed
 * block is forced on and the chosen [groups] of apps can't be opened at all.
 * [startMinute]/[endMinute] are minutes after midnight; end < start means the hours cross midnight.
 */
data class StudyPlan(
    val enabled: Boolean = false,
    val examName: String = "",
    val examDate: LocalDate? = null,
    val startMinute: Int = 6 * 60,
    val endMinute: Int = 13 * 60,
    val days: Set<DayOfWeek> = DayOfWeek.entries.toSet(),
    val groups: Set<ExamGroup> = setOf(ExamGroup.GAMES, ExamGroup.SHORT_VIDEO, ExamGroup.STREAMING),
)

object Schedule {

    fun isStudyTime(plan: StudyPlan, now: LocalDateTime): Boolean {
        if (!plan.enabled || plan.days.isEmpty() || plan.startMinute == plan.endMinute) return false
        val minute = now.hour * 60 + now.minute
        val today = now.dayOfWeek
        return if (plan.startMinute < plan.endMinute) {
            today in plan.days && minute >= plan.startMinute && minute < plan.endMinute
        } else {
            // e.g. 22:00–06:00: the evening belongs to today, the early morning to yesterday's session.
            (today in plan.days && minute >= plan.startMinute) ||
                (today.minus(1) in plan.days && minute < plan.endMinute)
        }
    }

    /** The next moment study time starts or ends, so blocks can be applied even with no screen events. */
    fun nextBoundary(plan: StudyPlan, now: LocalDateTime): LocalDateTime? {
        if (!plan.enabled || plan.days.isEmpty() || plan.startMinute == plan.endMinute) return null
        val current = isStudyTime(plan, now)
        var t = now.truncatedTo(ChronoUnit.MINUTES).plusMinutes(1)
        val limit = now.plusDays(8)
        while (t.isBefore(limit)) {
            if (isStudyTime(plan, t) != current) return t
            t = t.plusMinutes(1)
        }
        return null
    }

    /** Whole days until the exam; null without a date, 0 on exam day, negative afterwards. */
    fun daysToExam(plan: StudyPlan, today: LocalDate): Long? =
        plan.examDate?.let { ChronoUnit.DAYS.between(today, it) }
}

/** The switch states FeedBlock actually enforces, after premium exam-mode overrides. */
object Policy {

    fun isOn(
        app: TargetApp,
        feature: Feature,
        chosen: (TargetApp, Feature) -> Boolean,
        premium: Boolean,
        plan: StudyPlan,
        now: LocalDateTime,
    ): Boolean {
        if (chosen(app, feature)) return true
        if (!premium || !Schedule.isStudyTime(plan, now)) return false
        // Study time: every feed inside social apps is blocked, and the chosen groups entirely.
        if (!feature.wholeApp) return app.section == Section.SOCIAL
        val group = app.examGroup ?: return false
        return group in plan.groups
    }
}

/**
 * Strict mode (premium): while on, blocks can be added but not removed, exam settings are
 * locked, and turning strict mode off takes a waiting period that survives app restarts.
 * It is friction inside FeedBlock only; Android's own settings stay in the user's control.
 */
object Strict {
    const val WAIT_MS = 2 * 60 * 1000L
    /** After the wait, the user has this long to confirm, or the request lapses. */
    const val CONFIRM_WINDOW_MS = 5 * 60 * 1000L

    sealed interface OffRequest {
        data object None : OffRequest
        data class Waiting(val remainingMs: Long) : OffRequest
        data object Ready : OffRequest
    }

    fun offRequest(requestedAt: Long, now: Long): OffRequest {
        if (requestedAt <= 0L) return OffRequest.None
        val elapsed = now - requestedAt
        return when {
            elapsed < 0 -> OffRequest.Waiting(WAIT_MS) // clock moved back: restart the wait
            elapsed < WAIT_MS -> OffRequest.Waiting(WAIT_MS - elapsed)
            elapsed < WAIT_MS + CONFIRM_WINDOW_MS -> OffRequest.Ready
            else -> OffRequest.None
        }
    }

    /**
     * The typed confirmation sentence matches if it's the same text after Unicode normalisation,
     * ignoring case, spacing and invisible joiners (keyboards in Indic, Thai or Arabic scripts may
     * produce different but equivalent character sequences).
     */
    fun phraseMatches(typed: String, phrase: String): Boolean = normalise(typed) == normalise(phrase)

    private fun normalise(s: String): String =
        java.text.Normalizer.normalize(s, java.text.Normalizer.Form.NFKC)
            .replace(Regex("[\\u200B-\\u200D\\u2060\\uFEFF\\s]+"), "")
            .lowercase()

    /** Under strict mode a switch may only go from off to on. */
    fun mayChange(strictActive: Boolean, turningOn: Boolean) = !strictActive || turningOn
}
