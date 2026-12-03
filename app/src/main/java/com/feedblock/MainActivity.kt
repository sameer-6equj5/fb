package com.feedblock

import android.content.ComponentName
import android.content.Intent
import android.content.SharedPreferences
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.KeyboardArrowDown
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.FileProvider
import kotlinx.coroutines.delay

class MainActivity : ComponentActivity() {

    private lateinit var prefs: Prefs
    private lateinit var billing: Billing
    private var serviceOn by mutableStateOf(false)
    private var adsReady by mutableStateOf(false)
    /** Bumped whenever a preference changes, so the UI re-reads switches and the counter. */
    private var version by mutableIntStateOf(0)
    /** Bumped only when the screen comes back, for the slower checks (installed apps, captures). */
    private var resumes by mutableIntStateOf(0)
    private val listener = SharedPreferences.OnSharedPreferenceChangeListener { _, key ->
        // Block counts are written by the service while another app is open; onResume refreshes them.
        if (key?.startsWith("stats.") != true || key == Prefs.MONK_SESSIONS) {
            version++
            // A switch, Monk mode or an added app may need the App blocking engine started (or stopped).
            if (key?.startsWith("statsui.") != true) {
                // Once per burst of changes ("Block all apps" writes 150+ keys at once).
                window.decorView.removeCallbacks(syncGuard)
                window.decorView.post(syncGuard)
            }
        }
    }

    private val syncGuard = Runnable { Guard.sync(this, prefs) }

    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        prefs = Prefs(this)
        prefs.sp.registerOnSharedPreferenceChangeListener(listener)
        billing = Billing(this, prefs) { runOnUiThread { version++ } }
        billing.start()
        if (!prefs.premium) Ads.init(this) { adsReady = true }

        setContent {
            FeedBlockTheme {
                HomeScreen(
                    prefs = prefs,
                    version = version,
                    resumes = resumes,
                    serviceOn = serviceOn,
                    showAds = adsReady && !prefs.premium,
                    premiumActions = PremiumActions(
                        buy = { billing.buy(this, it) },
                        offers = { billing.offers },
                        billingAvailable = { billing.available },
                    ),
                    actions = ScreenActions(
                        openAccessibility = openAccessibility@{
                            if (!BuildConfig.ACCESSIBILITY) return@openAccessibility // FeedBlock Lite has no Accessibility service
                            // FeedBlock comes back on its own once it's switched on (see BlockerService).
                            prefs.setupStartedAt = System.currentTimeMillis()
                            val me = ComponentName(this, BlockerService::class.java).flattenToString()
                            // Try FeedBlock's own page first (Android 13+), with a highlight hint; else the list.
                            val details = Intent("android.settings.ACCESSIBILITY_DETAILS_SETTINGS")
                                .putExtra(Intent.EXTRA_COMPONENT_NAME, ComponentName(this, BlockerService::class.java))
                            val list = Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)
                                .putExtra(":settings:fragment_args_key", me)
                                .putExtra(":settings:show_fragment_args", android.os.Bundle().apply { putString(":settings:fragment_args_key", me) })
                            val ok = android.os.Build.VERSION.SDK_INT >= 33 && runCatching { startActivity(details) }.isSuccess
                            if (!ok) startActivity(list)
                        },
                        openAppInfo = {
                            startActivity(Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS, Uri.fromParts("package", packageName, null)))
                        },
                        startCapture = { prefs.captureUntil = System.currentTimeMillis() + CAPTURE_WINDOW_MS },
                        stopCapture = { prefs.captureUntil = 0L },
                        shareCaptures = ::shareCaptures,
                        clearCaptures = { ScreenCapture.clear(this); version++; resumes++ },
                        captureCount = { ScreenCapture.count(this) },
                        adPrivacy = { Ads.showPrivacyOptions(this) },
                        adPrivacyRequired = { Ads.privacyOptionsRequired() },
                    ),
                )
            }
        }
    }

    override fun onResume() {
        super.onResume()
        serviceOn = Guard.accessibilityApp && isServiceEnabled()
        version++ // the day may have rolled over
        resumes++ // apps may have been installed or removed, captures added; permissions may have changed
        Guard.stopReturning(this) // back from Settings, however it happened
        Guard.sync(this, prefs)
    }

    override fun onDestroy() {
        prefs.sp.unregisterOnSharedPreferenceChangeListener(listener)
        billing.end()
        super.onDestroy()
    }

    private fun shareCaptures() {
        val file = ScreenCapture.bundle(this) ?: return
        val uri = FileProvider.getUriForFile(this, "$packageName.files", file)
        val send = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_STREAM, uri)
            putExtra(Intent.EXTRA_SUBJECT, getString(R.string.capture_subject))
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
        startActivity(Intent.createChooser(send, getString(R.string.capture_share_title)))
    }

    private fun isServiceEnabled(): Boolean {
        if (!BuildConfig.ACCESSIBILITY) return false
        val me = ComponentName(this, BlockerService::class.java)
        val enabled = Settings.Secure.getString(contentResolver, Settings.Secure.ENABLED_ACCESSIBILITY_SERVICES) ?: return false
        return enabled.split(':').any { ComponentName.unflattenFromString(it) == me }
    }

    private companion object {
        const val CAPTURE_WINDOW_MS = 3 * 60 * 1000L
    }
}

internal class ScreenActions(
    val openAccessibility: () -> Unit,
    val openAppInfo: () -> Unit,
    val startCapture: () -> Unit,
    val stopCapture: () -> Unit,
    val shareCaptures: () -> Unit,
    val clearCaptures: () -> Unit,
    val captureCount: () -> Int,
    val adPrivacy: () -> Unit,
    val adPrivacyRequired: () -> Boolean,
)

/** Installed by the Play Store (vs. sideloaded as an APK file)? */
private fun installedFromPlay(ctx: android.content.Context): Boolean = runCatching {
    val pm = ctx.packageManager
    val installer = if (android.os.Build.VERSION.SDK_INT >= 30) pm.getInstallSourceInfo(ctx.packageName).installingPackageName
    else @Suppress("DEPRECATION") pm.getInstallerPackageName(ctx.packageName)
    installer == "com.android.vending"
}.getOrDefault(false)

/** The last answer, so reopening the screen doesn't flash an empty list while it re-checks. */
@Volatile private var lastInstalled: Set<String>? = null

@Composable
internal fun HomeScreen(
    prefs: Prefs,
    version: Int,
    resumes: Int,
    serviceOn: Boolean,
    showAds: Boolean,
    premiumActions: PremiumActions,
    actions: ScreenActions,
) {
    val bars = WindowInsets.systemBars.asPaddingValues()
    // Reading prefs here, with `version` as a parameter, re-reads them on every change.
    val blockedToday = prefs.blockedToday()
    // Premium state and the study plan are read once here, not once per switch.
    val premium = prefs.premium
    val plan = prefs.studyPlan
    val clock = java.time.LocalDateTime.now()
    val switches: Map<String, Boolean> = Rules.apps
        .flatMap { app -> app.features.map { f -> "${app.id}.${f.id}" to Policy.isOn(app, f, prefs::chosen, premium, plan, clock) } }
        .toMap()
    // Switches forced on by exam mode right now (shown on, but not changeable).
    val forced: Set<String> = Rules.apps
        .flatMap { app -> app.features.filter { f -> switches["${app.id}.${f.id}"] == true && !prefs.chosen(app, f) }.map { "${app.id}.${it.id}" } }
        .toSet()
    val strictActive = prefs.strictActive
    val context = androidx.compose.ui.platform.LocalContext.current
    val lockedMsg = stringResource(R.string.strict_locked)
    // Only apps installed on this phone are listed. Checked off the main thread, and only when
    // the screen comes back (not on every switch): it asks the system about ~100 packages.
    val installedOrNull by androidx.compose.runtime.produceState(initialValue = lastInstalled ?: prefs.savedInstalled, resumes) {
        value = kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.IO) { installedRuleApps(context) }.also {
            lastInstalled = it
            if (it != prefs.savedInstalled) prefs.savedInstalled = it
        }
    }
    val installed = installedOrNull ?: emptySet()
    val captureUntil = prefs.captureUntil
    // One engine per app: FeedBlock uses Accessibility, FeedBlock Lite uses App blocking.
    val full = Guard.accessibilityApp
    val guardOn = remember(resumes) { !full && Guard.ready(context) }
    val engineOn = if (full) serviceOn else guardOn
    var guardSetup by rememberSaveable { mutableStateOf(false) }
    var showCapture by rememberSaveable { mutableStateOf(false) }
    var keepAliveTick by remember { mutableIntStateOf(0) }
    val keepAlive = remember(resumes, serviceOn, guardOn, keepAliveTick) {
        KeepAlive.cardNeeded(
            batteryFree = KeepAlive.batteryFree(context), aggressive = KeepAlive.aggressiveMaker(),
            autostartOpened = prefs.autostartOpened, accessibilityOn = serviceOn, appBlockingOn = guardOn,
        )
    }
    // Until the first block ever: one button that opens an app with a feed, to see FeedBlock work.
    // (FeedBlock only: Lite can't block feeds, so YouTube would just open.)
    val tryApp: TargetApp? = if (!full || prefs.triedBlock || keepAlive) null else
        listOf("youtube", "instagram", "facebook").firstNotNullOfOrNull { id -> Rules.apps.firstOrNull { it.id == id && it.id in installed } }
    // Lite can only close whole apps, so it shows just that switch for each app.
    val shownApps = if (full) Rules.apps else Rules.apps.map { a -> a.copy(features = a.features.filter { it.wholeApp }) }
    val captureCount = remember(resumes, captureUntil) { if (full) actions.captureCount() else 0 } // reads a folder: not on every redraw
    var expanded by rememberSaveable { mutableStateOf<String?>(null) }
    var askConsent by rememberSaveable { mutableStateOf(false) }

    val turnOn = {
        if (!full) guardSetup = true
        else if (prefs.disclosureAccepted) actions.openAccessibility() else askConsent = true
    }
    // "Bank or UPI app won't open?" → FeedBlock Lite's Play page, once Lite is on Play.
    val openLite: (() -> Unit)? = if (!full || !BuildConfig.LITE_ON_PLAY) null else {
        {
            val id = "${context.packageName}.lite"
            runCatching { context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("market://details?id=$id"))) }
                .onFailure { runCatching { context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://play.google.com/store/apps/details?id=$id"))) } }
        }
    }

    if (guardSetup) GuardSetupDialog(resumes, onDismiss = { guardSetup = false })
    if (askConsent) {
        DisclosureDialog(
            onAccept = { prefs.disclosureAccepted = true; askConsent = false; actions.openAccessibility() },
            onDismiss = { askConsent = false },
        )
    }

    Surface(color = MaterialTheme.colorScheme.background, modifier = Modifier.fillMaxSize()) {
        LazyColumn(
            contentPadding = PaddingValues(
                start = 20.dp, end = 20.dp,
                top = bars.calculateTopPadding() + 20.dp,
                bottom = bars.calculateBottomPadding() + 32.dp,
            ),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            item(key = "header") { Header(engineOn) }
            item(key = "status") {
                AnimatedContent(engineOn, transitionSpec = { fadeIn() togetherWith fadeOut() }, label = "status") { on ->
                    if (on) ActiveCard(if (prefs.statsHidden) null else blockedToday, examStatusLine(prefs), tryApp)
                    else if (full) SetupCard(turnOn, actions.openAppInfo, onBankLink = openLite)
                    else LiteSetupCard(resumes)
                }
            }
            if (keepAlive) item(key = "keepalive") { KeepAliveCard(prefs, onDone = { keepAliveTick++ }) }
            if (prefs.premium) item(key = "stats") { StatsCard(prefs, version) }
            Section.entries.filter { it != Section.CUSTOM }.forEach { section ->
                val apps = shownApps.filter { it.section == section && it.id in installed }
                if (apps.isEmpty()) return@forEach
                item(key = "label-${section.name}") { SectionLabel(stringResource(section.title)) }
                item(key = "card-${section.name}") {
                    Group {
                        apps.forEachIndexed { i, app ->
                            if (i > 0) RowDivider()
                            AppRow(
                                app = app,
                                switches = switches,
                                forced = forced,
                                expanded = expanded == app.id,
                                onExpand = { expanded = if (expanded == app.id) null else app.id },
                                onToggle = { f, on ->
                                    if (Strict.mayChange(strictActive, turningOn = on)) prefs.set(app, f, on)
                                    else android.widget.Toast.makeText(context, lockedMsg, android.widget.Toast.LENGTH_SHORT).show()
                                },
                            )
                        }
                    }
                }
                if (section == Section.SOCIAL) {
                    // "Your apps" sits right under the first group: blocking any other app is a core job.
                    item(key = "label-custom") { SectionLabel(stringResource(R.string.section_custom)) }
                    item(key = "custom") {
                        CustomAppsCard(prefs, version, onLocked = {
                            android.widget.Toast.makeText(context, lockedMsg, android.widget.Toast.LENGTH_SHORT).show()
                        }, onNeedEngine = turnOn)
                    }
                }
            }
            // One small banner in the free version, below all the switches (so it can't push them
            // under a finger), with its space reserved before it loads. Never anywhere else.
            if (showAds) item(key = "ad") { AdBanner() }
            // Before FeedBlock is set up, nothing else: one job at a time.
            if (engineOn) {
            item(key = "label-premium") { SectionLabel(stringResource(R.string.section_premium)) }
            item(key = "premium") { PremiumCard(prefs, premiumActions, version) }
            if (prefs.premium) {
                item(key = "zen") { ZenCard(prefs, version, onNeedEngine = turnOn) }
                item(key = "exam") { ExamCard(prefs, version) }
                item(key = "strict") { StrictCard(prefs, version) }
            }
            }
            // Screen capture (for fixing feed rules) reads the screen: FeedBlock only.
            if (full && serviceOn) {
            item(key = "label-tools") { SectionLabel(stringResource(R.string.section_tools)) }
            item(key = "capture-link") {
                if (!showCapture && captureUntil <= System.currentTimeMillis() && captureCount == 0) {
                    Text(
                        stringResource(R.string.capture_link),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier
                            .clip(RoundedCornerShape(8.dp))
                            .clickable { showCapture = true }
                            .padding(horizontal = 6.dp, vertical = 10.dp),
                    )
                }
            }
            if (showCapture || captureUntil > System.currentTimeMillis() || captureCount > 0) item(key = "capture") {
                CaptureCard(
                    serviceOn = serviceOn,
                    captureUntil = captureUntil,
                    count = captureCount,
                    actions = actions,
                )
            }
            }
            item(key = "footer") {
                Column(Modifier.fillMaxWidth().padding(top = 16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    // About what the Accessibility service sees: FeedBlock only.
                    if (full) Text(
                        stringResource(R.string.footer_v2),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center,
                    )
                    if (showAds && actions.adPrivacyRequired()) {
                        TextButton(onClick = actions.adPrivacy) { Text(stringResource(R.string.ad_privacy), style = MaterialTheme.typography.bodySmall) }
                    }
                }
            }
        }
    }
}

// ---------- header & status ----------

@Composable
private fun Header(serviceOn: Boolean) {
    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(start = 4.dp, bottom = 4.dp)) {
        Column(Modifier.weight(1f)) {
            Text(stringResource(R.string.app_name), style = MaterialTheme.typography.headlineLarge, color = MaterialTheme.colorScheme.onBackground)
            Text(stringResource(if (Guard.accessibilityApp) R.string.tagline else R.string.lite_tagline), style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
private fun StatusPill(on: Boolean) {
    val color = if (on) Color(0xFF22C55E) else MaterialTheme.colorScheme.tertiary
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .clip(CircleShape)
            .background(color.copy(alpha = 0.14f))
            .padding(horizontal = 12.dp, vertical = 6.dp),
    ) {
        Box(Modifier.size(8.dp).clip(CircleShape).background(color))
        Spacer(Modifier.width(6.dp))
        Text(stringResource(if (on) R.string.status_on else R.string.status_off), style = MaterialTheme.typography.labelMedium, color = color, fontWeight = FontWeight.SemiBold)
    }
}

@Composable
/** [blockedToday] is null while the user has hidden their stats. */
private fun ActiveCard(blockedToday: Int?, examLine: String?, tryApp: TargetApp? = null) {
    val ctx = androidx.compose.ui.platform.LocalContext.current
    Box(
        Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(24.dp))
            .background(Brush.linearGradient(listOf(BrandDeep, Brand, BrandGlow)))
            .padding(horizontal = 22.dp, vertical = 20.dp),
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                if (blockedToday == null) {
                    Text(stringResource(if (Guard.accessibilityApp) R.string.stats_on_hidden else R.string.lite_stats_on_hidden), color = Color.White, style = MaterialTheme.typography.titleLarge)
                } else {
                    AnimatedContent(
                        targetState = blockedToday,
                        transitionSpec = { (slideInVertically { it / 2 } + fadeIn()) togetherWith (slideOutVertically { -it / 2 } + fadeOut()) },
                        label = "count",
                    ) { n -> Text("$n", color = Color.White, fontSize = 44.sp, fontWeight = FontWeight.Bold, lineHeight = 46.sp) }
                    Text(
                        // FeedBlock counts feeds; Lite only ever closes whole apps.
                        pluralStringResource(if (Guard.accessibilityApp) R.plurals.blocked_today else R.plurals.lite_blocked_today, blockedToday),
                        color = Color.White.copy(alpha = 0.85f),
                        style = MaterialTheme.typography.bodyMedium,
                    )
                }
                if (tryApp != null) {
                    Spacer(Modifier.height(12.dp))
                    Text(
                        stringResource(R.string.try_open, tryApp.name),
                        color = Color.White,
                        style = MaterialTheme.typography.labelLarge,
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(Color.White.copy(alpha = 0.22f))
                            .clickable {
                                tryApp.packages.firstNotNullOfOrNull { ctx.packageManager.getLaunchIntentForPackage(it) }
                                    ?.let { runCatching { ctx.startActivity(it) } }
                            }
                            .padding(horizontal = 14.dp, vertical = 8.dp),
                    )
                }
                if (examLine != null) {
                    Spacer(Modifier.height(10.dp))
                    Text(
                        examLine,
                        color = Color.White,
                        style = MaterialTheme.typography.labelLarge,
                        modifier = Modifier.clip(CircleShape).background(Color.White.copy(alpha = 0.16f)).padding(horizontal = 10.dp, vertical = 5.dp),
                    )
                }
            }
            Box(
                Modifier.size(52.dp).clip(CircleShape).background(Color.White.copy(alpha = 0.16f)),
                contentAlignment = Alignment.Center,
            ) { Icon(painterResource(R.drawable.ic_shield), null, tint = Color.White, modifier = Modifier.size(26.dp)) }
        }
    }
}

@Composable
/** [onBankLink] opens FeedBlock Lite's Play page; null hides the link (Lite not on Play yet). */
private fun SetupCard(onTurnOn: () -> Unit, onAppInfo: () -> Unit, onBankLink: (() -> Unit)?) {
    val ctx = androidx.compose.ui.platform.LocalContext.current
    // Android's "restricted settings" block only hits apps installed outside the Play Store.
    val sideloaded = remember { !installedFromPlay(ctx) }
    var showHelp by rememberSaveable { mutableStateOf(false) }
    Surface(shape = RoundedCornerShape(24.dp), color = MaterialTheme.colorScheme.tertiaryContainer, modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(22.dp).animateContentSize()) {
            Text(stringResource(R.string.setup_title), style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.onTertiaryContainer)
            Spacer(Modifier.height(6.dp))
            Text(
                stringResource(R.string.setup_body),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onTertiaryContainer.copy(alpha = 0.85f),
            )
            Spacer(Modifier.height(16.dp))
            Button(
                onClick = onTurnOn,
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Brand, contentColor = Color.White),
                contentPadding = PaddingValues(vertical = 14.dp),
                modifier = Modifier.fillMaxWidth(),
            ) { Text(stringResource(R.string.turn_on), style = MaterialTheme.typography.bodyLarge) }
            if (onBankLink != null) Text(
                stringResource(R.string.guard_bank_link),
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onTertiaryContainer,
                modifier = Modifier
                    .padding(top = 8.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .clickable(onClick = onBankLink)
                    .padding(vertical = 8.dp, horizontal = 4.dp),
            )
            if (sideloaded) Text(
                stringResource(if (showHelp) R.string.help_hide else R.string.help_show),
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onTertiaryContainer,
                modifier = Modifier
                    .padding(top = 8.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .clickable { showHelp = !showHelp }
                    .padding(vertical = 8.dp, horizontal = 4.dp),
            )
            AnimatedVisibility(visible = showHelp) {
                Column {
                    Text(
                        stringResource(R.string.help_restricted),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onTertiaryContainer.copy(alpha = 0.85f),
                    )
                    Spacer(Modifier.height(12.dp))
                    OutlinedButton(onClick = onAppInfo, shape = RoundedCornerShape(14.dp), modifier = Modifier.fillMaxWidth()) {
                        Text(stringResource(R.string.open_app_info), color = MaterialTheme.colorScheme.onTertiaryContainer)
                    }
                }
            }
        }
    }
}

@Composable
private fun DisclosureDialog(onAccept: () -> Unit, onDismiss: () -> Unit) {
    AlertDialog(
        onDismissRequest = onDismiss,
        icon = { Icon(painterResource(R.drawable.ic_shield), null, tint = MaterialTheme.colorScheme.primary) },
        title = { Text(stringResource(R.string.disclosure_title)) },
        text = { Text(stringResource(R.string.disclosure_body_v2), style = MaterialTheme.typography.bodyMedium) },
        confirmButton = { Button(onClick = onAccept, shape = RoundedCornerShape(12.dp)) { Text(stringResource(R.string.agree_continue)) } },
        dismissButton = { TextButton(onClick = onDismiss) { Text(stringResource(R.string.not_now)) } },
    )
}

// ---------- app list ----------

@Composable
private fun SectionLabel(title: String) {
    Text(
        title.uppercase(),
        style = MaterialTheme.typography.labelLarge,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        modifier = Modifier.padding(start = 6.dp, top = 14.dp),
    )
}

@Composable
internal fun Group(content: @Composable () -> Unit) {
    Surface(shape = RoundedCornerShape(20.dp), color = MaterialTheme.colorScheme.surface, modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(vertical = 4.dp)) { content() }
    }
}

@Composable
private fun RowDivider() {
    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant, modifier = Modifier.padding(start = 68.dp))
}

@Composable
private fun AppRow(
    app: TargetApp,
    switches: Map<String, Boolean>,
    forced: Set<String>,
    expanded: Boolean,
    onExpand: () -> Unit,
    onToggle: (Feature, Boolean) -> Unit,
) {
    fun isOn(f: Feature) = switches["${app.id}.${f.id}"] ?: f.defaultOn
    fun isForced(f: Feature) = "${app.id}.${f.id}" in forced
    val single = app.features.singleOrNull()

    if (single != null) {
        // One switch only (streaming, short-video apps): put it right on the row.
        val on = isOn(single)
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .clickable(enabled = !isForced(single), role = Role.Switch) { onToggle(single, !on) }
                .padding(horizontal = 16.dp, vertical = 12.dp),
        ) {
            AppBadge(app)
            Spacer(Modifier.width(14.dp))
            Column(Modifier.weight(1f)) {
                Text(app.name, style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.onSurface)
                Text(
                    if (on) stringResource(R.string.row_blocked) else stringResource(single.subtitle, app.name),
                    style = MaterialTheme.typography.bodySmall,
                    color = if (on) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1, overflow = TextOverflow.Ellipsis,
                )
            }
            FeedSwitch(on, enabled = !isForced(single))
        }
        return
    }

    val whole = app.features.firstOrNull { it.wholeApp }
    val wholeOn = whole != null && isOn(whole)
    val partial = app.features.filterNot { it.wholeApp }
    val onTitles = partial.filter { isOn(it) }.map { stringResource(it.title) }
    val status = when {
        wholeOn -> stringResource(R.string.row_whole_app_blocked)
        onTitles.isEmpty() -> stringResource(R.string.row_nothing_blocked)
        else -> onTitles.joinToString(" · ")
    }
    val chevron by animateFloatAsState(if (expanded) 180f else 0f, label = "chevron")

    Column(Modifier.animateContentSize()) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .clickable(onClick = onExpand)
                .padding(horizontal = 16.dp, vertical = 12.dp),
        ) {
            AppBadge(app)
            Spacer(Modifier.width(14.dp))
            Column(Modifier.weight(1f)) {
                Text(app.name, style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.onSurface)
                Text(
                    status,
                    style = MaterialTheme.typography.bodySmall,
                    color = if (wholeOn || onTitles.isNotEmpty()) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1, overflow = TextOverflow.Ellipsis,
                )
            }
            Icon(
                Icons.Rounded.KeyboardArrowDown, contentDescription = stringResource(if (expanded) R.string.collapse else R.string.expand),
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.rotate(chevron),
            )
        }
        AnimatedVisibility(visible = expanded, enter = expandVertically() + fadeIn(), exit = shrinkVertically() + fadeOut()) {
            Column(Modifier.padding(start = 54.dp, bottom = 6.dp)) {
                partial.forEach { f ->
                    FeatureRow(app, f, checked = isOn(f), enabled = !wholeOn && !isForced(f)) { onToggle(f, it) }
                }
                if (whole != null) FeatureRow(app, whole, checked = wholeOn, enabled = !isForced(whole)) { onToggle(whole, it) }
            }
        }
    }
}

/** The app's real icon (recognised at a glance, in any language), or a coloured letter. */
@Composable
private fun AppBadge(app: TargetApp) {
    val ctx = androidx.compose.ui.platform.LocalContext.current
    val icon by androidx.compose.runtime.produceState(
        initialValue = app.packages.firstNotNullOfOrNull { IconCache.get(it, 38) }, app.id,
    ) {
        if (value == null) value = kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.IO) {
            app.packages.firstNotNullOfOrNull { loadIcon(ctx, it, 38) }
        }
    }
    icon?.let {
        androidx.compose.foundation.Image(it, contentDescription = null, modifier = Modifier.size(38.dp).clip(RoundedCornerShape(11.dp)))
        return
    }
    val color = Color(app.color)
    Box(Modifier.size(38.dp).clip(RoundedCornerShape(11.dp)).background(color), contentAlignment = Alignment.Center) {
        Text(
            app.name.take(1),
            color = if (color.luminance() > 0.5f) Color(0xFF16161D) else Color.White,
            fontSize = 17.sp,
            fontWeight = FontWeight.Bold,
        )
    }
}

@Composable
private fun FeatureRow(app: TargetApp, feature: Feature, checked: Boolean, enabled: Boolean, onToggle: (Boolean) -> Unit) {
    val alpha by animateFloatAsState(if (enabled) 1f else 0.4f, label = "alpha")
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .alpha(alpha)
            .clip(RoundedCornerShape(12.dp))
            .clickable(enabled = enabled, role = Role.Switch) { onToggle(!checked) }
            .padding(start = 14.dp, end = 16.dp, top = 8.dp, bottom = 8.dp),
    ) {
        Column(Modifier.weight(1f)) {
            Text(stringResource(feature.title), style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Medium, color = MaterialTheme.colorScheme.onSurface)
            Text(stringResource(feature.subtitle, app.name), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        Spacer(Modifier.width(12.dp))
        FeedSwitch(checked || !enabled, enabled)
    }
}

@Composable
private fun FeedSwitch(checked: Boolean, enabled: Boolean) {
    Switch(
        checked = checked,
        onCheckedChange = null, // the whole row is the touch target
        enabled = enabled,
        colors = SwitchDefaults.colors(
            checkedTrackColor = MaterialTheme.colorScheme.primary,
            disabledCheckedTrackColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.6f),
        ),
    )
}

// ---------- tips ----------

/** The apps' own switches. They work alongside FeedBlock, and catch what a cover can't (autoplay). */
// ---------- capture ----------

@Composable
private fun CaptureCard(serviceOn: Boolean, captureUntil: Long, count: Int, actions: ScreenActions) {
    var now by remember { mutableLongStateOf(System.currentTimeMillis()) }
    val capturing = now < captureUntil
    LaunchedEffect(captureUntil) {
        while (true) {
            now = System.currentTimeMillis()
            if (now >= captureUntil) break
            delay(1000)
        }
    }

    Group {
        Column(Modifier.padding(horizontal = 18.dp, vertical = 14.dp).animateContentSize()) {
            Text(stringResource(R.string.capture_title), style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.onSurface)
            Spacer(Modifier.height(4.dp))
            Text(
                if (capturing) {
                    val left = ((captureUntil - now).coerceAtLeast(0) / 1000).toInt()
                    stringResource(R.string.capture_running, left / 60, left % 60)
                } else {
                    stringResource(R.string.capture_body)
                },
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Spacer(Modifier.height(12.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                if (capturing) {
                    OutlinedButton(onClick = actions.stopCapture, shape = RoundedCornerShape(12.dp)) { Text(stringResource(R.string.capture_stop)) }
                } else {
                    Button(
                        onClick = actions.startCapture,
                        enabled = serviceOn,
                        shape = RoundedCornerShape(12.dp),
                    ) { Text(stringResource(R.string.capture_start)) }
                }
                if (count > 0 && !capturing) {
                    OutlinedButton(onClick = actions.shareCaptures, shape = RoundedCornerShape(12.dp)) { Text(stringResource(R.string.capture_share, count)) }
                }
            }
            if (count > 0 && !capturing) {
                Text(
                    stringResource(R.string.capture_delete),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier
                        .padding(top = 6.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .clickable(onClick = actions.clearCaptures)
                        .padding(vertical = 6.dp, horizontal = 2.dp),
                )
            }
        }
    }
}
