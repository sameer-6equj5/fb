package com.feedblock

import android.annotation.SuppressLint
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.os.PowerManager
import android.provider.Settings

/**
 * Keeping FeedBlock alive on phones whose battery savers kill background apps (Xiaomi, Oppo,
 * Vivo, Realme, OnePlus, Huawei, Honor...). Two one-tap fixes: "no battery restrictions" and,
 * where the phone has one, the maker's "auto-start" switch. Each opens the right Settings page.
 */
object KeepAlive {

    private val AGGRESSIVE = setOf("xiaomi", "redmi", "poco", "oppo", "realme", "oneplus", "vivo", "iqoo", "huawei", "honor", "meizu", "asus", "tecno", "infinix", "itel")

    /** The maker's auto-start pages, newest first. Some aren't exported on some versions; we just try. */
    private val AUTOSTART = listOf(
        ComponentName("com.miui.securitycenter", "com.miui.permcenter.autostart.AutoStartManagementActivity"),
        ComponentName("com.coloros.safecenter", "com.coloros.safecenter.permission.startup.StartupAppListActivity"),
        ComponentName("com.coloros.safecenter", "com.coloros.safecenter.startupapp.StartupAppListActivity"),
        ComponentName("com.oplus.safecenter", "com.oplus.safecenter.permission.startup.StartupAppListActivity"),
        ComponentName("com.oppo.safe", "com.oppo.safe.permission.startup.StartupAppListActivity"),
        ComponentName("com.vivo.permissionmanager", "com.vivo.permissionmanager.activity.BgStartUpManagerActivity"),
        ComponentName("com.iqoo.secure", "com.iqoo.secure.ui.phoneoptimize.AddWhiteListActivity"),
        ComponentName("com.huawei.systemmanager", "com.huawei.systemmanager.startupmgr.ui.StartupNormalAppListActivity"),
        ComponentName("com.hihonor.systemmanager", "com.hihonor.systemmanager.startupmgr.ui.StartupNormalAppListActivity"),
        ComponentName("com.asus.mobilemanager", "com.asus.mobilemanager.autostart.AutoStartActivity"),
        ComponentName("com.transsion.phonemaster", "com.cyin.himgr.autostart.AutoStartActivity"),
    )

    fun aggressiveMaker(manufacturer: String = Build.MANUFACTURER, brand: String = Build.BRAND): Boolean =
        manufacturer.lowercase() in AGGRESSIVE || brand.lowercase() in AGGRESSIVE

    fun batteryFree(ctx: Context): Boolean =
        ctx.getSystemService(PowerManager::class.java)?.isIgnoringBatteryOptimizations(ctx.packageName) ?: true

    /**
     * Should the "Keep FeedBlock running" card show? Only when something is on that a battery saver
     * could stop, and only until both steps are done (auto-start can't be read back, so "opened" counts).
     */
    fun cardNeeded(batteryFree: Boolean, aggressive: Boolean, autostartOpened: Boolean, accessibilityOn: Boolean, appBlockingOn: Boolean): Boolean {
        if (!accessibilityOn && !appBlockingOn) return false
        val batteryStep = !batteryFree && (appBlockingOn || aggressive)
        val autostartStep = aggressive && !autostartOpened
        return batteryStep || autostartStep
    }

    /** Android's own one-tap "Allow FeedBlock to run in the background?" dialog. */
    @SuppressLint("BatteryLife") // An app blocker that's killed stops blocking: this is its core function.
    fun openBattery(ctx: Context) {
        val direct = Intent(Settings.ACTION_REQUEST_IGNORE_BATTERY_OPTIMIZATIONS, Uri.parse("package:${ctx.packageName}"))
        val list = Intent(Settings.ACTION_IGNORE_BATTERY_OPTIMIZATION_SETTINGS)
        if (!tryStart(ctx, direct)) tryStart(ctx, list)
    }

    /** The maker's auto-start page, or FeedBlock's App info page if the phone has none we know. */
    fun openAutostart(ctx: Context) {
        for (c in AUTOSTART) if (tryStart(ctx, Intent().setComponent(c))) return
        tryStart(ctx, Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS, Uri.parse("package:${ctx.packageName}")))
    }

    private fun tryStart(ctx: Context, i: Intent): Boolean =
        runCatching { ctx.startActivity(i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)) }.isSuccess
}
