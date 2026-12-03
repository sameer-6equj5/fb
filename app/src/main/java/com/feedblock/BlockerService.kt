package com.feedblock

import android.accessibilityservice.AccessibilityService
import android.content.SharedPreferences
import android.os.Build
import android.os.Handler
import android.os.Looper
import android.os.SystemClock
import android.util.DisplayMetrics
import android.view.WindowManager
import android.view.accessibility.AccessibilityEvent
import android.view.accessibility.AccessibilityNodeInfo
import android.widget.Toast

/**
 * Watches only the target apps (see accessibility_config.xml):
 *  - full-screen video feeds (Shorts, Reels): presses Back, which also stops the audio;
 *  - suggestion screens (YouTube Home, Explore): covers them with a card offering Search;
 *  - whole-app blocks: goes to the launcher.
 */
class BlockerService : AccessibilityService(), SharedPreferences.OnSharedPreferenceChangeListener {

    private lateinit var prefs: Prefs
    private lateinit var cover: CoverOverlay
    /** The calm "X is blocked" page, the same one App blocking shows. */
    private lateinit var blockPage: BlockScreen
    /** An action (Home/Back) is waiting for the page's moment to pass; don't start another. */
    private var actionPending = false
    private lateinit var translator: LabelTranslator
    private val handler = Handler(Looper.getMainLooper())
    private var lastScan = 0L
    private var lastAction = 0L
    private var lastToast = 0L
    private var rescanPending = false
    private var targetPackages: Array<String>? = null
    private var filterLifted = false
    private var lastCapture = 0L
    private val recentCaptures = ArrayDeque<Int>()

    private val rescan = Runnable {
        rescanPending = false
        scan()
    }

    /**
     * While the cover is up, keep checking: after Home is pressed we get no more events.
     * Most ticks only ask which app is in front (cheap); a full screen read runs every third
     * tick, and right after the user taps something (see TYPE_VIEW_CLICKED below).
     */
    private var coveredPkg: String? = null
    private var watchdogTicks = 0
    private val watchdog = object : Runnable {
        override fun run() {
            if (!cover.isShowing) return
            val front = appRoot()?.packageName?.toString()
            if (front != coveredPkg || ++watchdogTicks % 3 == 0) scan()
            if (cover.isShowing) handler.postDelayed(this, WATCHDOG_MS)
        }
    }

    private val afterTap = Runnable { scan() }

    override fun onServiceConnected() {
        connected = true // the App blocking engine stands down while this one runs
        prefs = Prefs(this)
        translator = LabelTranslator(this)
        blockPage = BlockScreen(this, onHome = { finishBlock(GLOBAL_ACTION_HOME) },
            windowType = android.view.WindowManager.LayoutParams.TYPE_ACCESSIBILITY_OVERLAY)
        cover = CoverOverlay(this, onShortcut = ::runShortcut, onLeave = {
            cover.hide()
            performGlobalAction(GLOBAL_ACTION_HOME)
        })
        targetPackages = serviceInfo?.packageNames
        prefs.sp.registerOnSharedPreferenceChangeListener(this)
        refreshApps()
        // force: the XML filter lists only the built-in apps; the user's own apps must be added now.
        applyCaptureFilter(force = true)
        scheduleStudyBoundary()
        comeBackAfterSetup()
    }

    /**
     * The user just switched FeedBlock on in Settings: bring them back to FeedBlock, instead of
     * leaving them lost in Settings. Only right after "Turn on", never at boot or on reconnects.
     */
    private fun comeBackAfterSetup() {
        val started = prefs.setupStartedAt
        if (started <= 0L) return
        prefs.setupStartedAt = 0L
        if (System.currentTimeMillis() - started > SETUP_RETURN_MS) return
        val open = android.content.Intent(this, MainActivity::class.java).addFlags(
            android.content.Intent.FLAG_ACTIVITY_NEW_TASK or android.content.Intent.FLAG_ACTIVITY_CLEAR_TOP or android.content.Intent.FLAG_ACTIVITY_SINGLE_TOP,
        )
        handler.postDelayed({ runCatching { startActivity(open) } }, 400)
    }

    // Kept here rather than read on every event: with "Block all apps" there can be 150 of them.
    private var customSet: Set<String> = emptySet()
    private var allApps: List<TargetApp> = Rules.apps

    private val appsChanged = Runnable { refreshApps(); applyCaptureFilter(force = true) }

    private fun refreshApps() {
        customSet = prefs.customPackages
        allApps = prefs.allApps()
    }

    /**
     * Games draw straight to the screen and may send no events at all, so when study time
     * starts the open game would never be noticed. A timer re-checks at each boundary.
     */
    private val studyBoundary = Runnable {
        scan()
        scheduleStudyBoundary()
    }

    private fun scheduleStudyBoundary() {
        handler.removeCallbacks(studyBoundary)
        if (!prefs.premium) return
        val now = java.time.LocalDateTime.now()
        val next = Schedule.nextBoundary(prefs.studyPlan, now) ?: return
        val ms = java.time.Duration.between(now, next).toMillis().coerceIn(1_000L, 60 * 60 * 1000L)
        handler.postDelayed(studyBoundary, ms + 500)
    }

    override fun onSharedPreferenceChanged(sp: SharedPreferences?, key: String?) {
        if (key == Prefs.CUSTOM_PACKAGES || key?.startsWith(Prefs.CUSTOM_LABEL) == true) {
            // "Block all apps" writes 150+ keys at once: rebuild the list once, after the burst.
            handler.removeCallbacks(appsChanged)
            handler.post(appsChanged)
        }
        else if (key == Prefs.CAPTURE_UNTIL) applyCaptureFilter(force = true)
        else if (key == Prefs.ZEN_UNTIL || key == Prefs.ZEN_EXTRAS) {
            zenAllowed = null
            applyCaptureFilter(force = true)
            handler.post { zenCheck(null) }
        }
        else if (key in Prefs.POLICY_KEYS) handler.post { scheduleStudyBoundary(); scan() }
        // A switch changed: apply it to the current screen right away.
        else if (key != null && Rules.apps.any { key.startsWith("${it.id}.") }) handler.post { scan() }
    }

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        if (!::prefs.isInitialized) return
        val pkg = event?.packageName?.toString() ?: return
        if (filterLifted) maybeCapture()
        if (zenCheck(event)) return

        if (pkg !in Rules.allPackages && pkg !in customSet) {
            // Only reachable while capturing (the filter is lifted): another app came forward.
            if (cover.isShowing && pkg != packageName) scan()
            return
        }

        // A tap on the app's own toolbar or tabs (the only parts the cover leaves open): look
        // again once the app has reacted, instead of waiting for the watchdog.
        if (event.eventType == AccessibilityEvent.TYPE_VIEW_CLICKED) {
            if (cover.isShowing) {
                handler.removeCallbacks(afterTap)
                handler.postDelayed(afterTap, TAP_SETTLE_MS)
            }
            return
        }

        // While the cover is up, the watchdog re-checks; skipping event scans here avoids
        // full-screen walks on every autoplay frame underneath.
        if (cover.isShowing && event.eventType == AccessibilityEvent.TYPE_WINDOW_CONTENT_CHANGED) return

        // Only some text changed (a video's clock, a like counter): tabs and screens are the same.
        if (event.eventType == AccessibilityEvent.TYPE_WINDOW_CONTENT_CHANGED &&
            event.contentChangeTypes == AccessibilityEvent.CONTENT_CHANGE_TYPE_TEXT
        ) return

        // Content changes arrive in bursts while scrolling; scan at most once per window,
        // plus one trailing scan so the final state of a burst is never missed.
        val wait = lastScan + SCAN_THROTTLE_MS - SystemClock.uptimeMillis()
        if (event.eventType == AccessibilityEvent.TYPE_WINDOW_CONTENT_CHANGED && wait > 0) {
            if (!rescanPending) {
                rescanPending = true
                handler.postDelayed(rescan, wait)
            }
            return
        }
        scan()
    }

    /**
     * The app the user is looking at. Touching our cover makes the cover the "active window",
     * so look behind it for the topmost app window; otherwise a tap on "Subscriptions" would
     * switch YouTube's tab underneath while we kept looking at our own cover.
     */
    private fun appRoot(): AccessibilityNodeInfo? {
        val active = rootInActiveWindow
        if (active != null && active.packageName?.toString() != packageName) return active
        return windows
            .filter { it.type == android.view.accessibility.AccessibilityWindowInfo.TYPE_APPLICATION }
            .firstNotNullOfOrNull { w -> w.root?.takeIf { it.packageName?.toString() != packageName } }
    }

    private fun scan() {
        val root = appRoot() ?: return
        val pkg = root.packageName?.toString() ?: return
        if (pkg == packageName) return
        val now = SystemClock.uptimeMillis()
        lastScan = now

        val screenH = screenHeight()
        val labels = Rules.appFor(pkg)?.let { translator.labelsFor(pkg, it) } ?: Labels.ENGLISH
        val clock = java.time.LocalDateTime.now()
        val premium = prefs.premium
        val plan = prefs.studyPlan // read once per scan, not once per switch
        val match = FeedMatcher.match(pkg, { root.visibleNodes() }, { a, f -> Policy.isOn(a, f, prefs::chosen, premium, plan, clock) }, screenH, labels, allApps)
        if (match?.action != Action.COVER) cover.hide()
        if (match == null) return

        when (match.action) {
            Action.COVER -> {
                val wasShowing = cover.isShowing
                val (top, bottom) = coverRegion(match, screenH)
                cover.show(pkg, match.app, match.feature, top, bottom)
                coveredPkg = pkg
                if (!wasShowing && cover.isShowing) {
                    watchdogTicks = 0
                    prefs.recordBlock(match.app.id)
                    handler.removeCallbacks(watchdog)
                    handler.postDelayed(watchdog, WATCHDOG_MS)
                }
            }
            Action.BACK, Action.LEAVE_APP -> {
                // Give the previous Back/Home time to land, so we never fire twice in a row.
                if (actionPending || now - lastAction < ACTION_COOLDOWN_MS) return
                lastAction = now
                prefs.recordBlock(match.app.id)
                val title = if (match.feature.wholeApp) getString(R.string.guard_blocked_title, match.app.name)
                    else getString(R.string.cover_title, getString(match.feature.title))
                val body = if (match.feature.wholeApp) getString(R.string.guard_blocked_body) else getString(R.string.cover_body)
                showThen(match.app.id, title, body, if (match.action == Action.LEAVE_APP) GLOBAL_ACTION_HOME else GLOBAL_ACTION_BACK)
            }
        }
    }

    /**
     * The feed area only: below the app's toolbar (search, DMs) and above a bottom tab bar,
     * or below a tab row at the top (Facebook). Both bars stay visible and tappable.
     */
    private fun coverRegion(match: Match, screenH: Int): Pair<Int, Int> {
        val belowToolbar = statusBar + (TOOLBAR_DP * resources.displayMetrics.density).toInt()
        val tabTop = match.tabTop
        val tabBottom = match.tabBottom
        return when {
            tabTop == null || tabBottom == null -> belowToolbar to screenH
            tabTop >= screenH / 2 -> belowToolbar to tabTop
            else -> tabBottom to screenH
        }
    }

    /** Taps the app's own button for a cover shortcut, e.g. YouTube's Search icon. */
    private fun runShortcut(pkg: String, app: TargetApp, shortcut: Shortcut) {
        val roots = buildList {
            windows.forEach { w -> w.root?.takeIf { it.packageName?.toString() == pkg }?.let(::add) }
            rootInActiveWindow?.takeIf { it.packageName?.toString() == pkg }?.let(::add)
        }
        val labels = translator.labelsFor(pkg, app)
        val clicked = shortcut.targets.flatMap { labels.of(it) }.any { target ->
            roots.any { root -> root.findByLabel(target)?.clickableSelfOrAncestor()?.performAction(AccessibilityNodeInfo.ACTION_CLICK) == true }
        }
        if (clicked) {
            // Get out of the way at once; the next screen is checked a moment later.
            cover.hide()
            handler.postDelayed({ scan() }, 150)
        }
        else Toast.makeText(this, getString(R.string.toast_shortcut_missing, getString(shortcut.title, app.name)), Toast.LENGTH_SHORT).show()
    }

    override fun onConfigurationChanged(newConfig: android.content.res.Configuration) {
        super.onConfigurationChanged(newConfig)
        // The language may have changed: re-learn the apps' labels and redraw the cover.
        if (::translator.isInitialized) translator.clear()
        if (::cover.isInitialized) cover.hide()
        cachedHeight = 0 // rotated, folded or resized
    }

    // ---- screen capture (for writing new rules) ----

    /** While capturing, listen to every app, not just the targets, so new apps can be inspected. */
    private fun applyCaptureFilter(force: Boolean = false) {
        val info = serviceInfo ?: return
        val zen = prefs.zenActive()
        val lift = prefs.capturing() || zen
        if (lift == filterLifted && !force) return
        // The built-in targets plus the apps the user added; every app while capturing or in Zen mode.
        info.packageNames = if (lift) null else (targetPackages.orEmpty().toSet() + customSet).toTypedArray()
        serviceInfo = info
        filterLifted = lift
        handler.removeCallbacks(filterTimer)
        val ends = listOf(prefs.captureUntil, prefs.zenUntil).filter { it > System.currentTimeMillis() && it != Long.MAX_VALUE }
        ends.minOrNull()?.let { handler.postDelayed(filterTimer, it - System.currentTimeMillis() + 500) }
    }

    private val filterTimer = Runnable { applyCaptureFilter(force = true) }

    // ---- Zen mode: only calls and messages ----

    private var zenAllowed: Set<String>? = null
    private var lastZenAction = 0L
    private var lastZenCheck = 0L
    private var zenBlocking = false

    /** Closes any app Zen mode doesn't allow. Returns true if the event was handled here. */
    private fun zenCheck(event: AccessibilityEvent?): Boolean {
        if (!prefs.zenActive()) return false
        // Window changes are checked at once; the stream of content changes at most twice a second.
        val now0 = SystemClock.uptimeMillis()
        if (event != null && event.eventType != AccessibilityEvent.TYPE_WINDOW_STATE_CHANGED) {
            if (now0 - lastZenCheck < ZEN_CHECK_MS) return zenBlocking
        }
        lastZenCheck = now0
        val pkg = appRoot()?.packageName?.toString() ?: return false
        zenBlocking = !Zen.isAllowed(pkg, zenAllowedApps())
        if (!zenBlocking) return false
        val now = SystemClock.uptimeMillis()
        if (now - lastZenAction < ACTION_COOLDOWN_MS) return true
        lastZenAction = now
        cover.hide()
        if (!actionPending) {
            prefs.recordBlock(Stats.MONK)
            showThen(Stats.MONK, getString(R.string.zen_title), getString(R.string.zen_toast), GLOBAL_ACTION_HOME)
        }
        return true
    }

    /**
     * Every block looks the same: the calm page for a moment, then Home (or Back out of a viewer).
     * No toasts; a repeat attempt shows the page again rather than looking like a crash.
     */
    private fun showThen(key: String, title: String, body: String, action: Int) {
        cover.hide()
        actionPending = true
        blockPage.show(key, title, body, System.currentTimeMillis())
        handler.removeCallbacks(pendingFinish)
        pendingAction = action
        handler.postDelayed(pendingFinish, BlockScreen.HOLD_MS)
    }

    private var pendingAction = GLOBAL_ACTION_HOME
    private val pendingFinish = Runnable { finishBlock(pendingAction) }
    private val hidePage = Runnable { blockPage.hide() }

    private fun finishBlock(action: Int) {
        handler.removeCallbacks(pendingFinish)
        if (!actionPending) return
        actionPending = false
        lastAction = SystemClock.uptimeMillis()
        performGlobalAction(action)
        // Let Home/Back land under the page, then take it away.
        handler.removeCallbacks(hidePage)
        handler.postDelayed(hidePage, 350)
    }

    private fun zenAllowedApps(): Set<String> =
        zenAllowed ?: Zen.essentials(this, prefs.zenExtras).also { zenAllowed = it }

    private fun maybeCapture() {
        if (!prefs.capturing()) {
            applyCaptureFilter()
            return
        }
        val now = SystemClock.uptimeMillis()
        if (now - lastCapture < CAPTURE_GAP_MS) return
        val root = rootInActiveWindow ?: return
        val pkg = root.packageName?.toString() ?: return
        if (pkg == packageName || pkg == "com.android.systemui") return
        lastCapture = now
        val sig = ScreenCapture.signature(root)
        if (sig in recentCaptures) return
        recentCaptures.addLast(sig)
        if (recentCaptures.size > 60) recentCaptures.removeFirst()
        val (w, h) = screenSize()
        runCatching { ScreenCapture.save(this, root, w, h) }
    }

    // ---- helpers ----

    override fun onInterrupt() = Unit

    override fun onUnbind(intent: android.content.Intent?): Boolean {
        connected = false
        return super.onUnbind(intent)
    }

    override fun onDestroy() {
        connected = false
        handler.removeCallbacksAndMessages(null)
        if (::cover.isInitialized) cover.hide()
        if (::blockPage.isInitialized) blockPage.hide()
        if (::prefs.isInitialized) prefs.sp.unregisterOnSharedPreferenceChangeListener(this)
        super.onDestroy()
    }

    private fun screenSize(): Pair<Int, Int> {
        val wm = getSystemService(WindowManager::class.java)
        return if (Build.VERSION.SDK_INT >= 30) {
            wm.currentWindowMetrics.bounds.let { it.width() to it.height() }
        } else {
            val m = DisplayMetrics()
            @Suppress("DEPRECATION") wm.defaultDisplay.getRealMetrics(m)
            m.widthPixels to m.heightPixels
        }
    }

    /** Asked of the system once, and again only when the screen turns or the size changes. */
    private var cachedHeight = 0
    private fun screenHeight(): Int {
        if (cachedHeight <= 0) cachedHeight = screenSize().second
        return cachedHeight
    }

    private val statusBar by lazy { statusBarHeight() }

    private fun statusBarHeight(): Int {
        val id = resources.getIdentifier("status_bar_height", "dimen", "android")
        return if (id > 0) resources.getDimensionPixelSize(id) else 0
    }

    /** Depth-first walk over visible views, capped so a huge screen can never stall the phone. */
    private fun AccessibilityNodeInfo.visibleNodes(): Sequence<UiNode> = sequence {
        val stack = ArrayDeque<AccessibilityNodeInfo>()
        stack.addLast(this@visibleNodes)
        val r = android.graphics.Rect()
        var seen = 0
        while (stack.isNotEmpty() && seen++ < MAX_NODES) {
            val node = stack.removeLast()
            if (!node.isVisibleToUser) continue
            val selected = node.isSelected
            if (selected) node.getBoundsInScreen(r) else r.setEmpty() // only tabs need a position
            yield(UiNode(node.viewIdResourceName, node.text, node.contentDescription, selected, true, r.top, r.bottom))
            for (i in node.childCount - 1 downTo 0) node.getChild(i)?.let(stack::addLast)
        }
    }

    private fun AccessibilityNodeInfo.findByLabel(label: String): AccessibilityNodeInfo? {
        val stack = ArrayDeque<AccessibilityNodeInfo>()
        stack.addLast(this)
        var seen = 0
        while (stack.isNotEmpty() && seen++ < MAX_NODES) {
            val node = stack.removeLast()
            if (!node.isVisibleToUser) continue
            val labels = listOfNotNull(node.contentDescription?.toString(), node.text?.toString())
            if (labels.any { FeedMatcher.isTabLabel(it, label) || it.startsWith(label, ignoreCase = true) }) return node
            for (i in node.childCount - 1 downTo 0) node.getChild(i)?.let(stack::addLast)
        }
        return null
    }

    private fun AccessibilityNodeInfo.clickableSelfOrAncestor(): AccessibilityNodeInfo? {
        var n: AccessibilityNodeInfo? = this
        repeat(6) {
            if (n == null || n!!.isClickable) return n
            n = n!!.parent
        }
        return null
    }

    companion object {
        /** True while Android has this service switched on and running. */
        @Volatile var connected = false
            internal set

        private const val ACTION_COOLDOWN_MS = 800L
        private const val SCAN_THROTTLE_MS = 300L
        private const val TOAST_GAP_MS = 4000L
        private const val WATCHDOG_MS = 500L
        private const val CAPTURE_GAP_MS = 1200L
        private const val MAX_NODES = 1500
        private const val TOOLBAR_DP = 56
        private const val ZEN_CHECK_MS = 500L
        private const val TAP_SETTLE_MS = 200L
        private const val SETUP_RETURN_MS = 5 * 60_000L
    }
}
