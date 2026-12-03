package com.feedblock

import android.app.AppOpsManager
import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.Process
import android.provider.Settings

/**
 * FeedBlock Lite's engine ("App blocking"): keeps whole apps closed using Usage access (which
 * app is in front) and an overlay, instead of Accessibility. Bank and UPI apps that refuse to
 * open while an accessibility app is on keep working. It can't see inside apps, so feeds
 * (Reels, Shorts, Home) need FeedBlock's Accessibility engine.
 *
 * Each app has exactly one engine (see [accessibilityApp]); FeedBlock never starts this one.
 */
object Guard {

    /** True in FeedBlock (Accessibility engine), false in FeedBlock Lite (this engine). */
    val accessibilityApp: Boolean get() = BuildConfig.ACCESSIBILITY

    sealed interface Verdict {
        data object Allow : Verdict
        /** [appId] is a rule id (or Stats.MONK); [name] is shown on the blocked screen. */
        data class Block(val appId: String, val name: String?) : Verdict
    }

    /**
     * What to do about [pkg] being in front. Pure, so it's unit-tested.
     * The phone's essentials (Settings, home screen, dialer, keyboard, FeedBlock) are never blocked.
     */
    fun decide(
        pkg: String?,
        self: String,
        monkActive: Boolean,
        monkAllowed: Set<String>,
        apps: List<TargetApp>,
        isOn: (TargetApp, Feature) -> Boolean,
    ): Verdict {
        if (pkg == null || pkg == self || Zen.isAllowed(pkg, emptySet())) return Verdict.Allow
        if (monkActive && !Zen.isAllowed(pkg, monkAllowed)) return Verdict.Block(Stats.MONK, null)
        // Whole-app rules only: an empty screen makes the matcher answer from the switches alone.
        val m = FeedMatcher.match(pkg, { emptySequence() }, isOn, apps = apps) ?: return Verdict.Allow
        return if (m.feature.wholeApp) Verdict.Block(m.app.id, m.app.name) else Verdict.Allow
    }

    /** Is there anything this engine would ever block right now? If not, it doesn't run at all. */
    fun needed(monkActive: Boolean, examMayForce: Boolean, apps: List<TargetApp>, chosen: (TargetApp, Feature) -> Boolean): Boolean =
        monkActive || examMayForce || apps.any { a -> a.features.any { it.wholeApp && chosen(a, it) } }

    /** A usage event: [type] is UsageEvents.Event's type (1 = an activity came to the front). */
    data class Event(val pkg: String, val time: Long, val type: Int)

    const val RESUMED = 1 // UsageEvents.Event.ACTIVITY_RESUMED (MOVE_TO_FOREGROUND before Android 10)

    /** The app in front after [events], starting from what was known ([pkg] since [since]). */
    fun latestForeground(events: Iterable<Event>, pkg: String?, since: Long): Pair<String?, Long> {
        var p = pkg
        var t = since
        for (e in events) if (e.type == RESUMED && e.time >= t) { p = e.pkg; t = e.time }
        return p to t
    }

    // ---- permissions ----

    fun hasUsageAccess(ctx: Context): Boolean {
        val ops = ctx.getSystemService(AppOpsManager::class.java) ?: return false
        val mode = if (Build.VERSION.SDK_INT >= 29) {
            ops.unsafeCheckOpNoThrow(AppOpsManager.OPSTR_GET_USAGE_STATS, Process.myUid(), ctx.packageName)
        } else {
            @Suppress("DEPRECATION")
            ops.checkOpNoThrow(AppOpsManager.OPSTR_GET_USAGE_STATS, Process.myUid(), ctx.packageName)
        }
        return if (mode == AppOpsManager.MODE_DEFAULT) {
            ctx.checkCallingOrSelfPermission(android.Manifest.permission.PACKAGE_USAGE_STATS) == android.content.pm.PackageManager.PERMISSION_GRANTED
        } else {
            mode == AppOpsManager.MODE_ALLOWED
        }
    }

    fun hasOverlay(ctx: Context): Boolean = Settings.canDrawOverlays(ctx)

    fun ready(ctx: Context): Boolean = hasUsageAccess(ctx) && hasOverlay(ctx)

    /** Is this app's engine able to close apps? Monk mode and Block all apps need it. */
    fun anyEngine(ctx: Context, accessibilityApp: Boolean = this.accessibilityApp): Boolean =
        // BuildConfig check: lets the build drop the Accessibility service from Lite entirely.
        if (accessibilityApp) BuildConfig.ACCESSIBILITY && BlockerService.connected else ready(ctx)

    fun usageAccessIntent(ctx: Context): Intent =
        Intent(Settings.ACTION_USAGE_ACCESS_SETTINGS).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)

    fun overlayIntent(ctx: Context): Intent =
        Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION, android.net.Uri.parse("package:${ctx.packageName}"))
            .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)

    // ---- coming back after Settings ----

    private var watcher: AppOpsManager.OnOpChangedListener? = null

    /**
     * Call just before opening the Usage access or overlay page: once the user allows it there,
     * FeedBlock Lite comes back to the front by itself (no hunting for the Back button). Android
     * may refuse to bring an app forward from the background; then the user returns as usual.
     */
    fun returnWhenGranted(ctx: Context) {
        val app = ctx.applicationContext
        val ops = app.getSystemService(AppOpsManager::class.java) ?: return
        stopReturning(app)
        val before = hasUsageAccess(app) to hasOverlay(app)
        val main = android.os.Handler(android.os.Looper.getMainLooper())
        val listener = AppOpsManager.OnOpChangedListener { _, pkg ->
            if (pkg != app.packageName) return@OnOpChangedListener
            // The new value can take a moment to show up.
            main.postDelayed({
                if (watcher == null) return@postDelayed
                val now = hasUsageAccess(app) to opAllowed(app, AppOpsManager.OPSTR_SYSTEM_ALERT_WINDOW)
                if ((now.first && !before.first) || (now.second && !before.second)) {
                    stopReturning(app)
                    runCatching {
                        app.startActivity(Intent(app, MainActivity::class.java).addFlags(
                            Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP))
                    }
                }
            }, 300)
        }
        runCatching {
            ops.startWatchingMode(AppOpsManager.OPSTR_GET_USAGE_STATS, app.packageName, listener)
            ops.startWatchingMode(AppOpsManager.OPSTR_SYSTEM_ALERT_WINDOW, app.packageName, listener)
            watcher = listener
        }
    }

    /** The user is back (or gave up): stop watching. */
    fun stopReturning(ctx: Context) {
        val w = watcher ?: return
        watcher = null
        runCatching { ctx.applicationContext.getSystemService(AppOpsManager::class.java)?.stopWatchingMode(w) }
    }

    private fun opAllowed(ctx: Context, op: String): Boolean {
        val ops = ctx.getSystemService(AppOpsManager::class.java) ?: return false
        val mode = if (Build.VERSION.SDK_INT >= 29) ops.unsafeCheckOpNoThrow(op, Process.myUid(), ctx.packageName)
            else @Suppress("DEPRECATION") ops.checkOpNoThrow(op, Process.myUid(), ctx.packageName)
        // Overlay: "default" means the permission decides (Settings.canDrawOverlays may lag behind).
        return mode == AppOpsManager.MODE_ALLOWED || (mode == AppOpsManager.MODE_DEFAULT && hasOverlay(ctx))
    }

    // ---- running it ----

    fun needed(prefs: Prefs): Boolean = needed(
        monkActive = prefs.zenActive(),
        examMayForce = prefs.premium && prefs.studyPlan.enabled,
        apps = prefs.allApps(),
        chosen = prefs::chosen,
    )

    /**
     * Starts or stops the engine to match the permissions and the switches. Safe to call often;
     * call it from the foreground (the app's screen) or from boot. Does nothing in FeedBlock.
     */
    fun sync(ctx: Context, prefs: Prefs = Prefs(ctx), accessibilityApp: Boolean = this.accessibilityApp) {
        if (accessibilityApp) return
        val app = ctx.applicationContext
        val want = ready(app) && needed(prefs)
        val intent = Intent(app, GuardService::class.java)
        if (want && !GuardService.running) {
            runCatching {
                if (Build.VERSION.SDK_INT >= 26) app.startForegroundService(intent) else app.startService(intent)
            }
        } else if (!want && GuardService.running) {
            app.stopService(intent)
        }
    }
}
