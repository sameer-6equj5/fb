package com.feedblock

import android.content.Context
import android.content.Intent
import android.provider.Telephony
import android.telecom.TelecomManager
import android.view.inputmethod.InputMethodManager

/**
 * Zen mode (premium): for a while, every app is closed except calls and messages.
 * Settings, the home screen, the keyboard and system screens always keep working, so
 * nobody is ever locked out of their phone, and emergency calls always go through.
 */
object Zen {

    fun isActive(until: Long, now: Long) = until > now

    /** Packages that are never closed, whatever the user chose. */
    private val SYSTEM = setOf(
        "android", "com.android.systemui", "com.feedblock",
        "com.android.settings", "com.android.emergency", "com.google.android.apps.safetyhub",
        "com.android.server.telecom", "com.android.incallui", "com.android.phone",
        "com.android.permissioncontroller", "com.google.android.permissioncontroller",
        "com.android.packageinstaller", "com.google.android.packageinstaller",
        "com.android.contacts", "com.google.android.contacts", "com.samsung.android.app.contacts",
        "com.google.android.dialer", "com.samsung.android.dialer", "com.android.dialer",
        "com.google.android.apps.messaging", "com.samsung.android.messaging", "com.android.mms",
        "com.android.deskclock", "com.google.android.deskclock", "com.sec.android.app.clockpackage",
    )

    /** Pure check: [allowed] holds the phone's essentials plus the user's extras. */
    fun isAllowed(pkg: String, allowed: Set<String>): Boolean =
        pkg in allowed || pkg in SYSTEM || pkg.contains("settings", ignoreCase = true) ||
            pkg.contains("launcher", ignoreCase = true) || pkg.contains("inputmethod", ignoreCase = true) ||
            pkg.contains("incallui", ignoreCase = true) || pkg.contains("telecom", ignoreCase = true)

    /** The phone's own dialer, SMS app, home screens and keyboards, plus the user's extras. */
    fun essentials(ctx: Context, extras: Set<String>): Set<String> {
        val out = HashSet<String>(extras)
        out += CustomApps.protectedPackages(ctx) // FeedBlock, Settings, home screens, dialers
        runCatching { Telephony.Sms.getDefaultSmsPackage(ctx) }.getOrNull()?.let { out += it }
        runCatching { ctx.getSystemService(TelecomManager::class.java)?.defaultDialerPackage }.getOrNull()?.let { out += it }
        runCatching {
            ctx.getSystemService(InputMethodManager::class.java)?.enabledInputMethodList?.forEach { out += it.packageName }
        }
        // Every app that draws the call screen (e.g. Samsung's is separate from its dialer).
        runCatching {
            ctx.packageManager.queryIntentServices(Intent("android.telecom.InCallService"), 0).forEach { out += it.serviceInfo.packageName }
        }
        // Not "every app that can send an SMS": WhatsApp, Telegram and Truecaller all say they can,
        // and they'd slip through. Only the phone's default SMS app (above) counts as texting.
        return out
    }

    /** Durations offered when starting Zen mode, in minutes; null = until turned off. */
    val DURATIONS: List<Int?> = listOf(30, 60, 120, 240, null)
}
