package com.feedblock

import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.telecom.TelecomManager

/**
 * Apps the user added to block completely. They become ordinary whole-app rules, so the
 * matcher, exam mode and strict mode treat them like the built-in ones.
 */
object CustomApps {

    data class Installed(val pkg: String, val label: String)

    fun targetApp(pkg: String, label: String) = TargetApp(
        id = "custom:$pkg",
        name = label,
        packages = setOf(pkg),
        color = 0xFF6B6B7B,
        section = Section.CUSTOM,
        features = listOf(Feature("all", R.string.f_whole_app, R.string.custom_blocked_sub, defaultOn = true, action = Action.LEAVE_APP)),
    )

    fun blocked(prefs: Prefs): List<TargetApp> =
        prefs.customPackages.sorted().map { targetApp(it, prefs.customLabel(it)) }

    /**
     * Apps that must never be blocked, or someone could lock themselves out of their phone:
     * FeedBlock itself, Settings, the dialer (emergency calls) and the home screen.
     * Apps FeedBlock already has rules for are excluded too, since they have their own switches.
     */
    fun isAllowed(pkg: String, protected: Set<String>): Boolean =
        pkg !in protected && pkg !in Rules.allPackages && !pkg.contains("settings", ignoreCase = true)

    /** What "Block all apps" adds from [installed]: everything except calls, texts and keyboards. */
    fun blockAllCandidates(installed: List<Installed>, essentials: Set<String>): List<Installed> =
        installed.filter { !Zen.isAllowed(it.pkg, essentials) }

    fun protectedPackages(ctx: Context): Set<String> {
        val pm = ctx.packageManager
        val out = mutableSetOf(ctx.packageName, "com.android.settings", "com.android.systemui",
            // Google Play: Premium is bought there, and app updates come from it.
            "com.android.vending")
        val home = Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_HOME)
        pm.queryIntentActivities(home, 0).forEach { out += it.activityInfo.packageName }
        runCatching { ctx.getSystemService(TelecomManager::class.java)?.defaultDialerPackage }.getOrNull()?.let { out += it }
        val dial = Intent(Intent.ACTION_DIAL)
        pm.queryIntentActivities(dial, 0).forEach { out += it.activityInfo.packageName }
        return out
    }

    /** Every app with a launcher icon, sorted by name (for Zen mode's "also allow"). Call off the main thread. */
    fun installedAll(ctx: Context): List<Installed> {
        val pm = ctx.packageManager
        val launcher = Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_LAUNCHER)
        return pm.queryIntentActivities(launcher, PackageManager.MATCH_ALL)
            .map { Installed(it.activityInfo.packageName, it.loadLabel(pm).toString()) }
            .distinctBy { it.pkg }
            .filter { it.pkg != ctx.packageName }
            .sortedBy { it.label.lowercase() }
    }

    /** Apps with a launcher icon that may be added, sorted by name. Call off the main thread. */
    fun installed(ctx: Context): List<Installed> {
        val pm = ctx.packageManager
        val protected = protectedPackages(ctx)
        // Keyboards, SMS apps and call screens too: blocking them would break calls and texts.
        val essentials = Zen.essentials(ctx, emptySet())
        val launcher = Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_LAUNCHER)
        return pm.queryIntentActivities(launcher, PackageManager.MATCH_ALL)
            .map { it.activityInfo.packageName to it.loadLabel(pm).toString() }
            .distinctBy { it.first }
            .filter { (pkg, _) -> isAllowed(pkg, protected) && !Zen.isAllowed(pkg, essentials) }
            .map { (pkg, label) -> Installed(pkg, label) }
            .sortedBy { it.label.lowercase() }
    }
}
