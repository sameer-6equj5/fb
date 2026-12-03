package com.feedblock

import android.content.Context
import android.content.SharedPreferences
import java.time.DayOfWeek
import java.time.LocalDate
import java.time.LocalDateTime

/**
 * Switch states, today's block count, premium state and plans. The service and the UI run in
 * the same process and share this SharedPreferences instance, so changes apply instantly.
 */
class Prefs(context: Context) {
    val sp: SharedPreferences =
        context.applicationContext.getSharedPreferences("feedblock", Context.MODE_PRIVATE)

    /** The user's own choice for a switch. */
    fun chosen(app: TargetApp, feature: Feature): Boolean =
        sp.getBoolean(key(app, feature), feature.defaultOn)

    /** What is enforced right now: the user's choice plus exam-mode overrides. */
    fun isOn(app: TargetApp, feature: Feature, now: LocalDateTime = LocalDateTime.now()): Boolean =
        Policy.isOn(app, feature, ::chosen, premium, studyPlan, now)

    fun set(app: TargetApp, feature: Feature, on: Boolean) {
        sp.edit().putBoolean(key(app, feature), on).apply()
    }

    // ---- stats (on this phone only; see Stats) ----

    fun blockedToday(): Int = blocksOn(LocalDate.now()).values.sum()

    fun blocksOn(day: LocalDate): Map<String, Int> = Stats.decodeDay(sp.getString("$DAY_PREFIX$day", null))

    /** One more time [appId] was stopped today. Days older than Stats.KEEP_DAYS are dropped. */
    fun recordBlock(appId: String) {
        val today = LocalDate.now()
        val key = "$DAY_PREFIX$today"
        val edit = sp.edit().putString(key, Stats.addBlock(sp.getString(key, null), appId))
        if (!triedBlock) edit.putBoolean(TRIED_BLOCK, true)
        if (sp.getString(LAST_DAY, null) != today.toString()) {
            val cutoff = today.minusDays(Stats.KEEP_DAYS).toString()
            sp.all.keys.filter { it.startsWith(DAY_PREFIX) && it.removePrefix(DAY_PREFIX) < cutoff }.forEach { edit.remove(it) }
            edit.putString(LAST_DAY, today.toString())
        }
        edit.apply()
    }

    val monkSessions: List<Stats.Session> get() = Stats.decodeSessions(sp.getString(MONK_SESSIONS, null))

    fun week(now: Long = System.currentTimeMillis()): Stats.Week =
        Stats.week(LocalDate.now(), ::blocksOn, monkSessions, now, java.time.ZoneId.systemDefault())

    /** "Hide stats" (premium): hides the numbers from anyone glancing at the screen. */
    var statsHidden: Boolean
        get() = premium && sp.getBoolean(STATS_HIDDEN, false)
        set(v) = sp.edit().putBoolean(STATS_HIDDEN, v).apply()

    /** Wipes every count and Monk mode session. Switches and plans are untouched. */
    fun resetStats() {
        val edit = sp.edit()
        sp.all.keys.filter { it.startsWith("stats.") }.forEach { edit.remove(it) }
        // A Monk mode session still running counts on from now.
        val now = System.currentTimeMillis()
        if (zenUntil > now) edit.putString(MONK_SESSIONS, Stats.encodeSessions(listOf(Stats.Session(now, zenUntil))))
        edit.putLong(STATS_RESET_AT, now) // lets the open screen redraw (it ignores "stats." keys)
        edit.apply()
    }

    /** The user saw and accepted the "what FeedBlock reads" disclosure. */
    var disclosureAccepted: Boolean
        get() = sp.getBoolean(DISCLOSURE, false)
        set(v) = sp.edit().putBoolean(DISCLOSURE, v).apply()

    /** Wall-clock millis until which screen captures are recorded; 0 when off. */
    var captureUntil: Long
        get() = sp.getLong(CAPTURE_UNTIL, 0L)
        set(v) = sp.edit().putLong(CAPTURE_UNTIL, v).apply()

    fun capturing(now: Long = System.currentTimeMillis()) = now < captureUntil

    // ---- premium ----

    /** Set from Google Play purchases each time the app starts (see Billing). */
    var purchased: Boolean
        get() = sp.getBoolean(PURCHASED, false)
        set(v) = sp.edit().putBoolean(PURCHASED, v).apply()

    /** Tester builds only (BuildConfig.TESTER_UNLOCK): premium without a purchase. */
    var testerPremium: Boolean
        get() = BuildConfig.TESTER_UNLOCK && sp.getBoolean(TESTER_PREMIUM, false)
        set(v) = sp.edit().putBoolean(TESTER_PREMIUM, v).apply()

    val premium: Boolean get() = purchased || testerPremium

    // ---- strict mode ----

    var strictOn: Boolean
        get() = sp.getBoolean(STRICT_ON, false)
        set(v) = sp.edit().putBoolean(STRICT_ON, v).putLong(STRICT_OFF_AT, 0L).apply()

    /** Strict mode only applies while premium is active; a lapsed subscription releases it. */
    val strictActive: Boolean get() = premium && strictOn

    /** When the user asked to turn strict mode off (0 = no request). Survives app restarts. */
    var strictOffRequestedAt: Long
        get() = sp.getLong(STRICT_OFF_AT, 0L)
        set(v) = sp.edit().putLong(STRICT_OFF_AT, v).apply()

    // ---- exam mode ----

    var studyPlan: StudyPlan
        get() = StudyPlan(
            enabled = sp.getBoolean(EXAM_ON, false),
            examName = sp.getString(EXAM_NAME, "") ?: "",
            examDate = sp.getString(EXAM_DATE, null)?.let { runCatching { LocalDate.parse(it) }.getOrNull() },
            startMinute = sp.getInt(EXAM_START, 6 * 60),
            endMinute = sp.getInt(EXAM_END, 13 * 60),
            days = sp.getString(EXAM_DAYS, null)?.split(',')?.mapNotNull { it.toIntOrNull()?.let(DayOfWeek::of) }?.toSet()
                ?: DayOfWeek.entries.toSet(),
            groups = sp.getString(EXAM_GROUPS, null)?.split(',')?.mapNotNull { n -> ExamGroup.entries.firstOrNull { it.name == n } }?.toSet()
                ?: StudyPlan().groups,
        )
        set(p) = sp.edit()
            .putBoolean(EXAM_ON, p.enabled)
            .putString(EXAM_NAME, p.examName)
            .putString(EXAM_DATE, p.examDate?.toString())
            .putInt(EXAM_START, p.startMinute)
            .putInt(EXAM_END, p.endMinute)
            .putString(EXAM_DAYS, p.days.joinToString(",") { it.value.toString() })
            .putString(EXAM_GROUPS, p.groups.joinToString(",") { it.name })
            .apply()

    // ---- apps the user added to block fully ----

    var customPackages: Set<String>
        get() = sp.getStringSet(CUSTOM_PACKAGES, emptySet())!!.toSet()
        set(v) = sp.edit().putStringSet(CUSTOM_PACKAGES, v).apply()

    fun customLabel(pkg: String): String = sp.getString("$CUSTOM_LABEL$pkg", null) ?: pkg

    fun addCustom(pkg: String, label: String) {
        sp.edit().putString("$CUSTOM_LABEL$pkg", label).putStringSet(CUSTOM_PACKAGES, customPackages + pkg).apply()
    }

    /** Adds several apps in one write (the picker's multi-select and "Block all apps"). */
    fun addCustomAll(apps: List<CustomApps.Installed>) {
        if (apps.isEmpty()) return
        val edit = sp.edit()
        apps.forEach { edit.putString("$CUSTOM_LABEL${it.pkg}", it.label) }
        edit.putStringSet(CUSTOM_PACKAGES, customPackages + apps.map { it.pkg }).apply()
    }

    /**
     * "Block all apps": every app with an icon except calls, texts and the system essentials,
     * plus the "whole app" switch of each installed built-in app. The built-in switches it turned
     * on are remembered, so "Unblock all" turns back off only those, not ones the user chose.
     */
    fun blockAll(apps: List<CustomApps.Installed>, installedRuleIds: Set<String>) {
        val turnedOn = Rules.apps.filter { it.id in installedRuleIds }.flatMap { app ->
            app.features.filter { it.wholeApp && !chosen(app, it) }.map { key(app, it) }
        }
        val edit = sp.edit()
        turnedOn.forEach { edit.putBoolean(it, true) }
        edit.putStringSet(BLOCK_ALL_KEYS, sp.getStringSet(BLOCK_ALL_KEYS, emptySet())!! + turnedOn).apply()
        addCustomAll(apps)
    }

    /** Something "Block all apps" switched on is still on (so "Unblock all" has work to do). */
    val blockAllUsed: Boolean get() = sp.getStringSet(BLOCK_ALL_KEYS, emptySet())!!.isNotEmpty()

    fun unblockAll() {
        val edit = sp.edit()
        customPackages.forEach { edit.remove("$CUSTOM_LABEL$it").remove("custom:$it.all") }
        // Back off, not back to the default: TikTok's whole-app block is on by default, and the
        // user may have turned it off before tapping Block all.
        sp.getStringSet(BLOCK_ALL_KEYS, emptySet())!!.forEach { edit.putBoolean(it, false) }
        edit.remove(BLOCK_ALL_KEYS).putStringSet(CUSTOM_PACKAGES, emptySet()).apply()
    }

    fun removeCustom(pkg: String) {
        sp.edit().remove("$CUSTOM_LABEL$pkg").remove("custom:$pkg.all").putStringSet(CUSTOM_PACKAGES, customPackages - pkg).apply()
    }

    // ---- Zen mode ----

    /** Wall-clock millis until which Zen mode runs; Long.MAX_VALUE = until turned off; 0 = off. */
    var zenUntil: Long
        get() = sp.getLong(ZEN_UNTIL, 0L)
        set(v) {
            // Every start and stop is also logged as a session, for the Monk mode time in stats.
            val now = System.currentTimeMillis()
            val cutoff = now - Stats.KEEP_DAYS * 24 * 3600_000L
            val sessions = Stats.prune(monkSessions, cutoff).let { if (v > now) Stats.start(it, now, v) else Stats.end(it, now) }
            sp.edit().putLong(ZEN_UNTIL, v).putString(MONK_SESSIONS, Stats.encodeSessions(sessions)).apply()
        }

    fun zenActive(now: Long = System.currentTimeMillis()) = premium && Zen.isActive(zenUntil, now)

    /** Extra apps the user allows during Zen mode (e.g. Maps, a payment app). */
    var zenExtras: Set<String>
        get() = sp.getStringSet(ZEN_EXTRAS, emptySet())!!.toSet()
        set(v) = sp.edit().putStringSet(ZEN_EXTRAS, v).apply()

    /** When "Turn on" sent the user to Accessibility settings (0 = not in setup). */
    var setupStartedAt: Long
        get() = sp.getLong(SETUP_STARTED, 0L)
        set(v) = sp.edit().putLong(SETUP_STARTED, v).apply()

    /** Something was blocked at least once (the "Try it" button then goes away for good). */
    val triedBlock: Boolean get() = sp.getBoolean(TRIED_BLOCK, false)

    /** Built-in apps found on the phone last time, so the list shows at once on the next launch. */
    var savedInstalled: Set<String>?
        get() = sp.getStringSet(SAVED_INSTALLED, null)?.toSet()
        set(v) = sp.edit().putStringSet(SAVED_INSTALLED, v).apply()

    /** The phone maker's auto-start page was opened (it can't be read back, so this counts as done). */
    var autostartOpened: Boolean
        get() = sp.getBoolean(AUTOSTART_OPENED, false)
        set(v) = sp.edit().putBoolean(AUTOSTART_OPENED, v).apply()

    /** Every rule set: the built-in apps plus the ones the user added. */
    fun allApps(): List<TargetApp> = Rules.apps + CustomApps.blocked(this)

    fun studyTimeNow(now: LocalDateTime = LocalDateTime.now()) = premium && Schedule.isStudyTime(studyPlan, now)

    private fun key(app: TargetApp, feature: Feature) = "${app.id}.${feature.id}"
    private fun today() = LocalDate.now().toString()

    companion object {
        /** Everything under "stats." is cleared by Reset stats. */
        const val DAY_PREFIX = "stats.d."
        const val LAST_DAY = "stats.lastDay"
        const val MONK_SESSIONS = "stats.monk"
        const val STATS_HIDDEN = "statsui.hidden"
        const val STATS_RESET_AT = "statsui.resetAt"
        const val AUTOSTART_OPENED = "keepalive.autostartOpened"
        const val SETUP_STARTED = "setup.startedAt"
        /** Under "stats." so it doesn't redraw the screen when saved (it's only a cache). */
        const val SAVED_INSTALLED = "stats.cache.installed"
        const val TRIED_BLOCK = "setup.triedBlock"
        const val DISCLOSURE = "disclosure.accepted"
        const val CAPTURE_UNTIL = "capture.until"
        const val PURCHASED = "premium.purchased"
        const val TESTER_PREMIUM = "premium.tester"
        const val STRICT_ON = "strict.on"
        const val STRICT_OFF_AT = "strict.offRequestedAt"
        const val EXAM_ON = "exam.on"
        const val EXAM_NAME = "exam.name"
        const val EXAM_DATE = "exam.date"
        const val EXAM_START = "exam.start"
        const val EXAM_END = "exam.end"
        const val EXAM_DAYS = "exam.days"
        const val EXAM_GROUPS = "exam.groups"
        const val CUSTOM_PACKAGES = "custom.packages"
        const val ZEN_UNTIL = "zen.until"
        const val ZEN_EXTRAS = "zen.extras"
        const val CUSTOM_LABEL = "custom.label."
        const val BLOCK_ALL_KEYS = "custom.blockAllKeys"

        /** Keys whose change can alter what's blocked right now. */
        val POLICY_KEYS = setOf(PURCHASED, TESTER_PREMIUM, EXAM_ON, EXAM_START, EXAM_END, EXAM_DAYS, EXAM_GROUPS)
    }
}
