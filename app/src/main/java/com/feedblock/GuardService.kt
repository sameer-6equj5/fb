package com.feedblock

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.app.Service
import android.app.usage.UsageEvents
import android.app.usage.UsageStatsManager
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.content.SharedPreferences
import android.content.pm.ServiceInfo
import android.os.Build
import android.os.Handler
import android.os.IBinder
import android.os.Looper
import android.os.PowerManager
import androidx.core.app.NotificationCompat
import androidx.core.app.ServiceCompat
import java.time.LocalDateTime

/**
 * The App blocking engine (see [Guard]). Five times a second, while the screen is on, it asks which
 * app is in front; if that app is blocked, it covers it with [BlockScreen] and goes Home.
 *
 * It does nothing while the Accessibility service is connected (that engine already blocks
 * everything, and two engines would press Home twice), and it isn't running at all when
 * nothing whole-app is switched on. Nothing it sees is stored; only the block count is kept.
 */
class GuardService : Service(), SharedPreferences.OnSharedPreferenceChangeListener {

    private lateinit var prefs: Prefs
    private lateinit var screen: BlockScreen
    private val handler = Handler(Looper.getMainLooper())

    // What's in front, as last reported by Usage access.
    private var front: String? = null
    private var frontSince = 0L
    private var queriedUntil = 0L

    private var apps: List<TargetApp> = Rules.apps
    private var monkAllowed: Set<String>? = null
    private var blockedKey: String? = null
    private var lastHome = 0L
    private var ticks = 0
    /** Set once the engine decides to stop, so no late check can put the page back up. */
    private var stopping = false

    private val tick = Runnable { check() }
    private var homePending = false
    private val homeLater = Runnable {
        homePending = false
        lastHome = android.os.SystemClock.uptimeMillis()
        goHome()
    }
    private var appsDirty = false
    private val prefsChanged = Runnable {
        if (appsDirty) { apps = prefs.allApps(); appsDirty = false }
        if (!Guard.needed(prefs)) shutDown() else schedule(0)
    }
    private val timeout = Runnable { screen.hide(); blockedKey = null }

    private val screenReceiver = object : BroadcastReceiver() {
        override fun onReceive(c: Context, i: Intent) {
            when (i.action) {
                Intent.ACTION_SCREEN_OFF -> { handler.removeCallbacks(tick); screen.hide(); blockedKey = null }
                else -> schedule(0) // screen on, or unlocked: check at once
            }
        }
    }

    override fun onCreate() {
        super.onCreate()
        running = true
        prefs = Prefs(this)
        screen = BlockScreen(this, onHome = { handler.removeCallbacks(homeLater); homePending = false; goHome() })
        apps = prefs.allApps()
        prefs.sp.registerOnSharedPreferenceChangeListener(this)
        val f = IntentFilter().apply {
            addAction(Intent.ACTION_SCREEN_ON); addAction(Intent.ACTION_SCREEN_OFF); addAction(Intent.ACTION_USER_PRESENT)
        }
        if (Build.VERSION.SDK_INT >= 33) registerReceiver(screenReceiver, f, RECEIVER_NOT_EXPORTED) else registerReceiver(screenReceiver, f)
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        if (!startInForeground()) return START_NOT_STICKY
        if (!Guard.ready(this) || !Guard.needed(prefs)) {
            shutDown()
            return START_NOT_STICKY
        }
        stopping = false // asked to start again before an earlier stop finished
        schedule(0)
        return START_STICKY
    }

    override fun onDestroy() {
        running = false
        handler.removeCallbacksAndMessages(null)
        screen.hide()
        prefs.sp.unregisterOnSharedPreferenceChangeListener(this)
        runCatching { unregisterReceiver(screenReceiver) }
        super.onDestroy()
    }

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onSharedPreferenceChanged(sp: SharedPreferences?, key: String?) {
        if (key == null || key.startsWith("stats.") || key.startsWith("statsui.")) return
        if (key == Prefs.CUSTOM_PACKAGES || key.startsWith(Prefs.CUSTOM_LABEL)) appsDirty = true
        if (key == Prefs.ZEN_EXTRAS || key == Prefs.ZEN_UNTIL) monkAllowed = null
        // Many keys can change in one go ("Block all apps"): react once, after the burst.
        handler.removeCallbacks(prefsChanged)
        handler.post(prefsChanged)
    }

    private fun shutDown() {
        stopping = true
        handler.removeCallbacksAndMessages(null)
        screen.hide()
        stopSelf()
    }

    private fun schedule(delay: Long) {
        if (stopping) return
        handler.removeCallbacks(tick)
        handler.postDelayed(tick, delay)
    }

    /** One look at the phone. Internal so the tests can run it directly. */
    internal fun check() {
        if (stopping || !isInteractive()) return // the screen-on broadcast starts the checks again
        if (++ticks % RECHECK_EVERY == 0) {
            // Permissions can be taken away in Settings, and timed modes end on their own.
            if (!Guard.ready(this) || !Guard.needed(prefs)) { shutDown(); return }
        }
        val now = System.currentTimeMillis()
        readFront(now)

        val premium = prefs.premium
        val plan = prefs.studyPlan
        val clock = LocalDateTime.now()
        val verdict = Guard.decide(
            front, packageName, prefs.zenActive(now), monkAllowed(), apps,
        ) { a, f -> Policy.isOn(a, f, prefs::chosen, premium, plan, clock) }

        when (verdict) {
            is Guard.Verdict.Block -> {
                if (blockedKey != verdict.appId) {
                    blockedKey = verdict.appId
                    prefs.recordBlock(verdict.appId)
                }
                val title = verdict.name?.let { getString(R.string.guard_blocked_title, it) } ?: getString(R.string.zen_title)
                val body = if (verdict.appId == Stats.MONK) getString(R.string.zen_toast) else getString(R.string.guard_blocked_body)
                screen.show(verdict.appId, title, body, now)
                handler.removeCallbacks(timeout)
                handler.postDelayed(timeout, BlockScreen.MAX_SHOW_MS)
                // The page shows for a moment, then Home. A steady clock: the wall clock can jump.
                val up = android.os.SystemClock.uptimeMillis()
                if (!homePending && (lastHome == 0L || up - lastHome > HOME_COOLDOWN_MS)) {
                    homePending = true
                    handler.postDelayed(homeLater, BlockScreen.HOLD_MS)
                }
            }
            Guard.Verdict.Allow -> {
                if (screen.isShowing) screen.hide()
                blockedKey = null
                handler.removeCallbacks(homeLater); homePending = false
            }
        }
        schedule(TICK_MS)
    }

    private fun readFront(now: Long) {
        val usm = getSystemService(UsageStatsManager::class.java) ?: return
        // First look: the last 15 minutes, so the app already open is known. Then only what's new.
        val from = if (queriedUntil == 0L) now - 15 * 60_000L else queriedUntil - 2_000L
        // The end of the range is exclusive: + 1 so an app opened this very millisecond counts.
        val events = runCatching { usm.queryEvents(from, now + 1) }.getOrNull() ?: return
        val list = ArrayList<Guard.Event>()
        val e = UsageEvents.Event()
        while (events.hasNextEvent()) {
            events.getNextEvent(e)
            if (e.eventType == Guard.RESUMED) list += Guard.Event(e.packageName, e.timeStamp, e.eventType)
        }
        val (p, t) = Guard.latestForeground(list, front, frontSince)
        front = p; frontSince = t
        queriedUntil = now
    }

    private fun monkAllowed(): Set<String> = monkAllowed ?: Zen.essentials(this, prefs.zenExtras).also { monkAllowed = it }

    private fun goHome() {
        val home = Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_HOME).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        runCatching { startActivity(home) }
    }

    private fun isInteractive() = getSystemService(PowerManager::class.java)?.isInteractive ?: true

    private fun startInForeground(): Boolean {
        val nm = getSystemService(NotificationManager::class.java)
        if (Build.VERSION.SDK_INT >= 26 && nm?.getNotificationChannel(CHANNEL) == null) {
            nm?.createNotificationChannel(NotificationChannel(CHANNEL, getString(R.string.guard_channel), NotificationManager.IMPORTANCE_MIN))
        }
        val open = PendingIntent.getActivity(
            this, 0, Intent(this, MainActivity::class.java), PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT,
        )
        val n = NotificationCompat.Builder(this, CHANNEL)
            .setSmallIcon(R.drawable.ic_launcher_monochrome)
            .setContentTitle(getString(R.string.guard_notification))
            .setContentIntent(open)
            .setOngoing(true)
            .setSilent(true)
            .setPriority(NotificationCompat.PRIORITY_MIN)
            .build()
        val type = if (Build.VERSION.SDK_INT >= 34) ServiceInfo.FOREGROUND_SERVICE_TYPE_SPECIAL_USE else 0
        // If Android refuses (e.g. started from the background where that's not allowed), stop
        // cleanly rather than run as a plain service that Android would kill with an error.
        val ok = runCatching { ServiceCompat.startForeground(this, NOTIFICATION_ID, n, type) }.isSuccess
        if (!ok) shutDown()
        return ok
    }

    companion object {
        @Volatile var running = false
            internal set
        /** 5 checks a second while the screen is on: a blocked app shows for at most ~0.2 s. */
        const val TICK_MS = 200L
        const val HOME_COOLDOWN_MS = 1_000L
        /** Permissions and "anything to block?" are re-checked every 25 checks (~5 s). */
        const val RECHECK_EVERY = 25
        const val NOTIFICATION_ID = 7
        const val CHANNEL = "guard"
    }
}

/** Starts App blocking again after a restart or an update of FeedBlock. */
class GuardBootReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action == Intent.ACTION_BOOT_COMPLETED || intent.action == Intent.ACTION_MY_PACKAGE_REPLACED) Guard.sync(context)
    }
}
