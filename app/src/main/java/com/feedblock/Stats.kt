package com.feedblock

import java.time.LocalDate
import java.time.ZoneId

/**
 * Local-only stats: how many times each app was stopped per day, and Monk mode sessions.
 * Everything lives in FeedBlock's private storage on the phone and is never sent anywhere.
 * Kept for [KEEP_DAYS] days, then dropped. Pure functions, so they're unit-tested.
 *
 * A day is stored as "appId=count,appId=count"; sessions as "start-end;start-end" (epoch millis).
 */
object Stats {
    const val KEEP_DAYS = 35L
    /** Blocks made by Monk mode, whatever app it closed (we don't keep which). */
    const val MONK = "monk"

    fun decodeDay(s: String?): Map<String, Int> =
        s.orEmpty().split(',').mapNotNull { part ->
            val i = part.lastIndexOf('=')
            if (i <= 0) null else part.substring(i + 1).toIntOrNull()?.let { part.substring(0, i) to it }
        }.toMap()

    fun encodeDay(m: Map<String, Int>): String = m.entries.joinToString(",") { "${it.key}=${it.value}" }

    fun addBlock(day: String?, appId: String): String {
        val m = decodeDay(day).toMutableMap()
        m[appId] = (m[appId] ?: 0) + 1
        return encodeDay(m)
    }

    data class Session(val start: Long, val end: Long)

    fun decodeSessions(s: String?): List<Session> =
        s.orEmpty().split(';').mapNotNull { part ->
            val (a, b) = part.split('-').takeIf { it.size == 2 } ?: return@mapNotNull null
            val start = a.toLongOrNull() ?: return@mapNotNull null
            val end = b.toLongOrNull() ?: return@mapNotNull null
            Session(start, end)
        }

    fun encodeSessions(list: List<Session>): String = list.joinToString(";") { "${it.start}-${it.end}" }

    /** Monk mode started at [now] and runs until [until] (Long.MAX_VALUE = until turned off). */
    fun start(list: List<Session>, now: Long, until: Long): List<Session> = end(list, now) + Session(now, until)

    /** Monk mode turned off at [now]: any session still running ends here. */
    fun end(list: List<Session>, now: Long): List<Session> = list.map { if (it.end > now) it.copy(end = maxOf(it.start, now)) else it }

    fun prune(list: List<Session>, cutoff: Long): List<Session> = list.filter { it.end > cutoff }

    /** Time spent in Monk mode between [from] and [to]. */
    fun monkMs(list: List<Session>, from: Long, to: Long): Long =
        list.sumOf { (minOf(it.end, to) - maxOf(it.start, from)).coerceAtLeast(0L) }

    data class Week(
        /** Oldest first; the last one is today. */
        val days: List<LocalDate>,
        val perDay: List<Int>,
        val total: Int,
        /** Up to three app ids with their counts, most first. */
        val top: List<Pair<String, Int>>,
        val monkMs: Long,
    )

    fun week(today: LocalDate, day: (LocalDate) -> Map<String, Int>, sessions: List<Session>, now: Long, zone: ZoneId): Week {
        val days = (6L downTo 0L).map { today.minusDays(it) }
        val maps = days.map(day)
        val byApp = HashMap<String, Int>()
        maps.forEach { m -> m.forEach { (k, v) -> byApp[k] = (byApp[k] ?: 0) + v } }
        val top = byApp.entries.sortedWith(compareByDescending<Map.Entry<String, Int>> { it.value }.thenBy { it.key })
            .take(3).map { it.key to it.value }
        val from = days.first().atStartOfDay(zone).toInstant().toEpochMilli()
        return Week(days, maps.map { it.values.sum() }, byApp.values.sum(), top, monkMs(sessions, from, now))
    }
}
