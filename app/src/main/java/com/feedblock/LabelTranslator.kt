package com.feedblock

import android.content.Context
import android.content.res.Configuration
import android.content.res.Resources
import android.os.Build
import android.os.LocaleList
import java.util.Locale
import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.Executors

/**
 * Learns how a target app names its tabs and buttons in the phone's language, by reading the
 * app's own translations: every string whose English text is a label our rules use ("Home",
 * "Shorts", "Back") is looked up in the phone's languages. Works for any language the app
 * ships, and follows app updates, with no translation tables of our own.
 *
 * Runs once per app (and again after an app update or a language change) on a background
 * thread; until it's ready, matching falls back to English. Never blocks accessibility events.
 */
class LabelTranslator(private val context: Context) {

    private data class Entry(val version: Long, val locales: String, val labels: Labels)

    private val cache = ConcurrentHashMap<String, Entry>()
    private val pending = ConcurrentHashMap.newKeySet<String>()
    private val worker = Executors.newSingleThreadExecutor { r -> Thread(r, "feedblock-labels").apply { priority = Thread.MIN_PRIORITY } }
    private val lastVersionCheck = ConcurrentHashMap<String, Long>()

    /** Labels for [pkg] in the current languages, or English-only while they're being read. */
    fun labelsFor(pkg: String, app: TargetApp): Labels {
        val locales = localeKey()
        if (phoneIsEnglishOnly()) return Labels.ENGLISH
        val cached = cache[pkg]
        val now = System.currentTimeMillis()
        val recheck = now - (lastVersionCheck[pkg] ?: 0L) > VERSION_CHECK_MS
        if (cached != null && cached.locales == locales && !recheck) return cached.labels
        if (cached != null && cached.locales == locales) {
            lastVersionCheck[pkg] = now
            if (cached.version == versionOf(pkg)) return cached.labels
        }
        if (pending.add(pkg)) worker.execute {
            try {
                build(pkg, app, locales)?.let { cache[pkg] = it }
                lastVersionCheck[pkg] = System.currentTimeMillis()
            } finally {
                pending.remove(pkg)
            }
        }
        return cached?.labels ?: Labels(exemptionsReady = false)
    }

    /** Forget everything, e.g. after the phone's language changed. */
    fun clear() = cache.clear()

    private fun build(pkg: String, app: TargetApp, locales: String): Entry? = runCatching {
        val appCtx = context.createPackageContext(pkg, 0)
        val base = appCtx.resources
        val english = resourcesFor(appCtx, LocaleList(Locale.ENGLISH))
        val phone = phoneLocales().map { resourcesFor(appCtx, LocaleList(it)) }

        val wanted = FeedMatcher.labelsUsedBy(app)
        val pairs = sequence {
            for (id in stringIds(appCtx, base)) {
                val en = runCatching { english.getString(id) }.getOrNull() ?: continue
                if (wanted.none { it.equals(en.trim(), ignoreCase = true) }) continue
                for (res in phone) runCatching { res.getString(id) }.getOrNull()?.let { yield(en to it) }
            }
        }
        val aliases = FeedMatcher.aliasesFrom(pairs, wanted)
        val ready = FeedMatcher.exemptionLabels(app).all { !aliases[it].isNullOrEmpty() }
        Entry(versionOf(pkg), locales, Labels(aliases, exemptionsReady = ready))
    }.getOrNull()

    /**
     * Every string resource id of the app. Uses the app label's id to learn the package and
     * type ids (resource names are often obfuscated), then walks the entries until a long gap.
     */
    private fun stringIds(appCtx: Context, res: Resources): Sequence<Int> = sequence {
        val label = appCtx.applicationInfo.labelRes
        if (label == 0 || runCatching { res.getResourceTypeName(label) }.getOrNull() != "string") return@sequence
        val prefix = label and 0xFFFF0000.toInt()
        var misses = 0
        var entry = 0
        while (entry <= 0xFFFF && misses < MAX_GAP) {
            val id = prefix or entry
            if (runCatching { res.getResourceTypeName(id) }.isSuccess) {
                misses = 0
                yield(id)
            } else {
                misses++
            }
            entry++
        }
    }

    private fun resourcesFor(appCtx: Context, locales: LocaleList): Resources {
        val config = Configuration(appCtx.resources.configuration).apply { setLocales(locales) }
        return appCtx.createConfigurationContext(config).resources
    }

    private fun versionOf(pkg: String): Long = runCatching {
        val info = context.packageManager.getPackageInfo(pkg, 0)
        if (Build.VERSION.SDK_INT >= 28) info.longVersionCode else @Suppress("DEPRECATION") info.versionCode.toLong()
    }.getOrDefault(-1L)

    private fun phoneLocales(): List<Locale> {
        val list = LocaleList.getDefault()
        return (0 until list.size()).map { list[it] }.filter { it.language != "en" }
    }

    private fun phoneIsEnglishOnly() = phoneLocales().isEmpty()

    private fun localeKey() = LocaleList.getDefault().toLanguageTags()

    private companion object {
        const val MAX_GAP = 256
        const val VERSION_CHECK_MS = 5 * 60 * 1000L
    }
}
