package com.feedblock

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TimePicker
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.material3.rememberTimePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import java.time.DayOfWeek
import java.time.Instant
import java.time.LocalDate
import java.time.LocalTime
import java.time.ZoneOffset
import java.time.format.DateTimeFormatter
import java.time.format.FormatStyle
import java.time.format.TextStyle
import java.util.Locale

/** What the Premium screens need from the activity. */
class PremiumActions(
    val buy: (Billing.Offer) -> Unit,
    val offers: () -> List<Billing.Offer>,
    val billingAvailable: () -> Boolean,
)

// ---------- Premium card ----------

@Composable
fun PremiumCard(prefs: Prefs, actions: PremiumActions, version: Int) {
    var showPaywall by rememberSaveable { mutableStateOf(false) }
    // Using `version` makes Compose redraw this card whenever a preference changes; a parameter
    // the body never reads is ignored when deciding what to redraw (the Monk card stayed locked).
    val premium = remember(version) { prefs.premium }

    Surface(shape = RoundedCornerShape(20.dp), color = MaterialTheme.colorScheme.surface, modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(horizontal = 18.dp, vertical = 16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    Modifier.size(34.dp).clip(RoundedCornerShape(10.dp)).background(Brand),
                    contentAlignment = Alignment.Center,
                ) { Icon(Icons.Rounded.Star, null, tint = Color.White, modifier = Modifier.size(20.dp)) }
                Spacer(Modifier.width(12.dp))
                Column(Modifier.weight(1f)) {
                    Text(stringResource(R.string.premium_title), style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.SemiBold)
                    Text(
                        stringResource(if (premium) R.string.premium_active else R.string.premium_pitch),
                        style = MaterialTheme.typography.bodySmall,
                        color = if (premium) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
            if (!premium) {
                Spacer(Modifier.height(12.dp))
                listOf(R.string.premium_feature_monk, R.string.premium_feature_strict, R.string.premium_feature_exam, R.string.premium_feature_stats, R.string.premium_feature_no_ads).forEach {
                    Row(Modifier.padding(vertical = 3.dp)) {
                        Icon(Icons.Rounded.Check, null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(8.dp))
                        Text(stringResource(it), style = MaterialTheme.typography.bodySmall)
                    }
                }
                Spacer(Modifier.height(12.dp))
                Button(onClick = { showPaywall = true }, shape = RoundedCornerShape(12.dp), modifier = Modifier.fillMaxWidth()) {
                    Text(stringResource(R.string.premium_go))
                }
            }
            if (BuildConfig.TESTER_UNLOCK) {
                Spacer(Modifier.height(8.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth().clickable(role = Role.Switch) { prefs.testerPremium = !prefs.testerPremium },
                ) {
                    Text(stringResource(R.string.premium_tester), style = MaterialTheme.typography.bodySmall, modifier = Modifier.weight(1f))
                    Switch(checked = prefs.testerPremium, onCheckedChange = null)
                }
            }
        }
    }

    if (showPaywall) Paywall(actions, onDismiss = { showPaywall = false })
}

@Composable
private fun Paywall(actions: PremiumActions, onDismiss: () -> Unit) {
    val offers = actions.offers()
    AlertDialog(
        onDismissRequest = onDismiss,
        icon = { Icon(Icons.Rounded.Star, null, tint = MaterialTheme.colorScheme.primary) },
        title = { Text(stringResource(R.string.premium_title)) },
        text = {
            if (!actions.billingAvailable() || offers.isEmpty()) {
                Text(stringResource(R.string.premium_unavailable), style = MaterialTheme.typography.bodyMedium)
            } else {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    offers.forEach { offer ->
                        val label = when (offer.productId) {
                            Billing.YEARLY -> R.string.premium_yearly
                            Billing.MONTHLY -> R.string.premium_monthly
                            else -> R.string.premium_lifetime
                        }
                        OutlinedButton(
                            onClick = { actions.buy(offer); onDismiss() },
                            shape = RoundedCornerShape(12.dp),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = if (offer.productId == Billing.YEARLY) 1f else 0.4f)),
                            modifier = Modifier.fillMaxWidth(),
                        ) {
                            Text(stringResource(label), modifier = Modifier.weight(1f))
                            Text(offer.price, fontWeight = FontWeight.SemiBold)
                        }
                    }
                }
            }
        },
        confirmButton = { TextButton(onClick = onDismiss) { Text(stringResource(R.string.cancel)) } },
    )
}

// ---------- Strict mode ----------

@Composable
fun StrictCard(prefs: Prefs, version: Int) {
    // Using `version` makes Compose redraw this card whenever a preference changes; a parameter
    // the body never reads is ignored when deciding what to redraw (the Monk card stayed locked).
    val premium = remember(version) { prefs.premium }
    var confirmOn by rememberSaveable { mutableStateOf(false) }
    var typed by rememberSaveable { mutableStateOf("") }
    var now by remember { mutableLongStateOf(System.currentTimeMillis()) }
    val request = Strict.offRequest(prefs.strictOffRequestedAt, now)
    LaunchedEffect(prefs.strictOffRequestedAt) {
        while (prefs.strictOffRequestedAt > 0) {
            now = System.currentTimeMillis()
            delay(1000)
        }
    }

    Group {
        Column(Modifier.padding(horizontal = 18.dp, vertical = 14.dp).animateContentSize()) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .alpha(if (premium) 1f else 0.5f)
                    .clickable(enabled = premium && !prefs.strictOn, role = Role.Switch) { confirmOn = true },
            ) {
                Icon(Icons.Rounded.Lock, null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(20.dp))
                Spacer(Modifier.width(12.dp))
                Column(Modifier.weight(1f)) {
                    Text(stringResource(R.string.strict_title), style = MaterialTheme.typography.bodyLarge)
                    Text(
                        stringResource(if (premium) R.string.strict_sub else R.string.premium_needed),
                        style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
                Switch(checked = prefs.strictActive, onCheckedChange = null, enabled = premium)
            }

            if (prefs.strictActive) {
                Spacer(Modifier.height(10.dp))
                when (request) {
                    Strict.OffRequest.None -> TextButton(onClick = { prefs.strictOffRequestedAt = System.currentTimeMillis(); typed = "" }) {
                        Text(stringResource(R.string.strict_request_off))
                    }
                    is Strict.OffRequest.Waiting -> {
                        val s = (request.remainingMs / 1000).toInt()
                        Text(stringResource(R.string.strict_waiting, s / 60, s % 60), style = MaterialTheme.typography.bodySmall)
                        TextButton(onClick = { prefs.strictOffRequestedAt = 0L }) { Text(stringResource(R.string.strict_keep)) }
                    }
                    Strict.OffRequest.Ready -> {
                        val phrase = stringResource(R.string.strict_phrase)
                        Text(stringResource(R.string.strict_ready, phrase), style = MaterialTheme.typography.bodySmall)
                        Spacer(Modifier.height(6.dp))
                        OutlinedTextField(value = typed, onValueChange = { typed = it }, singleLine = true, modifier = Modifier.fillMaxWidth())
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            TextButton(onClick = { prefs.strictOffRequestedAt = 0L }) { Text(stringResource(R.string.strict_keep)) }
                            Button(
                                onClick = { prefs.strictOn = false },
                                enabled = Strict.phraseMatches(typed, phrase),
                                shape = RoundedCornerShape(12.dp),
                            ) { Text(stringResource(R.string.strict_confirm_off)) }
                        }
                    }
                }
            }
        }
    }

    if (confirmOn) {
        AlertDialog(
            onDismissRequest = { confirmOn = false },
            icon = { Icon(Icons.Rounded.Lock, null, tint = MaterialTheme.colorScheme.primary) },
            title = { Text(stringResource(R.string.strict_confirm_title)) },
            text = { Text(stringResource(if (Guard.accessibilityApp) R.string.strict_confirm_body else R.string.lite_strict_confirm_body), style = MaterialTheme.typography.bodyMedium) },
            confirmButton = { Button(onClick = { prefs.strictOn = true; confirmOn = false }, shape = RoundedCornerShape(12.dp)) { Text(stringResource(R.string.strict_turn_on)) } },
            dismissButton = { TextButton(onClick = { confirmOn = false }) { Text(stringResource(R.string.cancel)) } },
        )
    }
}

// ---------- Exam mode ----------

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun ExamCard(prefs: Prefs, version: Int) {
    // Using `version` makes Compose redraw this card whenever a preference changes; a parameter
    // the body never reads is ignored when deciding what to redraw (the Monk card stayed locked).
    val premium = remember(version) { prefs.premium }
    val plan = prefs.studyPlan
    val locked = prefs.strictActive && plan.enabled
    val editable = premium && !locked
    var pickDate by remember { mutableStateOf(false) }
    var pickTime by remember { mutableStateOf<Boolean?>(null) } // true = start, false = end
    fun save(p: StudyPlan) { prefs.studyPlan = p }

    Group {
        Column(Modifier.padding(horizontal = 18.dp, vertical = 14.dp).animateContentSize()) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .alpha(if (premium) 1f else 0.5f)
                    .clickable(enabled = editable, role = Role.Switch) { save(plan.copy(enabled = !plan.enabled)) },
            ) {
                Icon(painterIcon(), null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(20.dp))
                Spacer(Modifier.width(12.dp))
                Column(Modifier.weight(1f)) {
                    Text(stringResource(R.string.exam_title), style = MaterialTheme.typography.bodyLarge)
                    Text(
                        stringResource(
                            when {
                                !premium -> R.string.premium_needed
                                locked -> R.string.strict_locked
                                else -> R.string.exam_sub
                            },
                        ),
                        style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
                Switch(checked = premium && plan.enabled, onCheckedChange = null, enabled = editable)
            }

            AnimatedVisibility(visible = premium && plan.enabled) {
                Column(Modifier.padding(top = 12.dp).alpha(if (locked) 0.6f else 1f)) {
                    OutlinedTextField(
                        value = plan.examName,
                        onValueChange = { save(plan.copy(examName = it.take(40))) },
                        enabled = editable,
                        singleLine = true,
                        label = { Text(stringResource(R.string.exam_name_hint)) },
                        modifier = Modifier.fillMaxWidth(),
                    )
                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant, modifier = Modifier.padding(vertical = 10.dp))
                    SettingRow(stringResource(R.string.exam_date), plan.examDate?.let(::formatDate) ?: stringResource(R.string.exam_date_pick), editable) { pickDate = true }
                    SettingRow(
                        stringResource(R.string.exam_hours),
                        "${formatTime(plan.startMinute)} – ${formatTime(plan.endMinute)}",
                        editable,
                    ) { pickTime = true }

                    Text(stringResource(R.string.exam_days), style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.padding(top = 8.dp, bottom = 6.dp))
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        weekFrom(Locale.getDefault()).forEach { day ->
                            val on = day in plan.days
                            Box(
                                Modifier
                                    .size(36.dp)
                                    .clip(CircleShape)
                                    .background(if (on) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant)
                                    .clickable(enabled = editable) { save(plan.copy(days = if (on) plan.days - day else plan.days + day)) },
                                contentAlignment = Alignment.Center,
                            ) {
                                Text(
                                    day.getDisplayName(TextStyle.NARROW, Locale.getDefault()),
                                    color = if (on) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant,
                                    style = MaterialTheme.typography.labelMedium,
                                )
                            }
                        }
                    }

                    Text(stringResource(R.string.exam_block_also), style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.padding(top = 14.dp))
                    listOf(
                        ExamGroup.GAMES to R.string.exam_group_games,
                        ExamGroup.SHORT_VIDEO to R.string.exam_group_short_video,
                        ExamGroup.STREAMING to R.string.exam_group_streaming,
                        ExamGroup.SOCIAL to R.string.exam_group_social,
                    ).forEach { (group, label) ->
                        val on = group in plan.groups
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.fillMaxWidth().clickable(enabled = editable) {
                                save(plan.copy(groups = if (on) plan.groups - group else plan.groups + group))
                            },
                        ) {
                            Checkbox(checked = on, onCheckedChange = null, enabled = editable, modifier = Modifier.padding(8.dp))
                            Text(stringResource(label), style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                }
            }
        }
    }

    if (pickDate) {
        val state = rememberDatePickerState(
            initialSelectedDateMillis = (plan.examDate ?: LocalDate.now().plusMonths(1)).atStartOfDay(ZoneOffset.UTC).toInstant().toEpochMilli(),
        )
        DatePickerDialog(
            onDismissRequest = { pickDate = false },
            confirmButton = {
                TextButton(onClick = {
                    state.selectedDateMillis?.let { save(plan.copy(examDate = Instant.ofEpochMilli(it).atZone(ZoneOffset.UTC).toLocalDate())) }
                    pickDate = false
                }) { Text(stringResource(R.string.ok)) }
            },
            dismissButton = { TextButton(onClick = { pickDate = false }) { Text(stringResource(R.string.cancel)) } },
        ) { DatePicker(state = state) }
    }

    pickTime?.let { start -> androidx.compose.runtime.key(start) {
        val minute = if (start) plan.startMinute else plan.endMinute
        val state = rememberTimePickerState(initialHour = minute / 60, initialMinute = minute % 60)
        AlertDialog(
            onDismissRequest = { pickTime = null },
            title = { Text(stringResource(R.string.exam_hours) + " · " + if (start) "1/2" else "2/2") },
            text = { TimePicker(state = state) },
            confirmButton = {
                TextButton(onClick = {
                    val m = state.hour * 60 + state.minute
                    if (start) { save(plan.copy(startMinute = m)); pickTime = false } else { save(plan.copy(endMinute = m)); pickTime = null }
                }) { Text(stringResource(R.string.ok)) }
            },
            dismissButton = { TextButton(onClick = { pickTime = null }) { Text(stringResource(R.string.cancel)) } },
        )
    } }
}

/** Countdown and "study time" line for the status card; null when exam mode isn't in use. */
@Composable
fun examStatusLine(prefs: Prefs): String? {
    if (!prefs.premium) return null
    val plan = prefs.studyPlan
    if (!plan.enabled) return null
    val name = plan.examName.ifBlank { stringResource(R.string.exam_your_exam) }
    val days = Schedule.daysToExam(plan, LocalDate.now())
    val countdown = when {
        days == null || days < 0 -> null
        days == 0L -> stringResource(R.string.exam_day)
        else -> androidx.compose.ui.res.pluralStringResource(R.plurals.exam_countdown, days.toInt(), days.toInt(), name)
    }
    val study = if (Schedule.isStudyTime(plan, java.time.LocalDateTime.now())) {
        stringResource(R.string.exam_study_now, formatTime(plan.endMinute))
    } else null
    return listOfNotNull(study, countdown).joinToString(" · ").ifBlank { null }
}

@Composable
private fun SettingRow(title: String, value: String, enabled: Boolean, onClick: () -> Unit) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp)).clickable(enabled = enabled, onClick = onClick).padding(vertical = 10.dp),
    ) {
        Text(title, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.weight(1f))
        Text(value, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Medium)
    }
}

@Composable
private fun painterIcon() = androidx.compose.ui.res.painterResource(R.drawable.ic_shield)

private fun formatTime(minute: Int): String =
    LocalTime.of(minute / 60, minute % 60).format(DateTimeFormatter.ofLocalizedTime(FormatStyle.SHORT))

private fun formatDate(d: LocalDate): String = d.format(DateTimeFormatter.ofLocalizedDate(FormatStyle.MEDIUM))

/** Mon..Sun or Sun..Sat, following the phone's region. */
private fun weekFrom(locale: Locale): List<DayOfWeek> {
    val first = java.time.temporal.WeekFields.of(locale).firstDayOfWeek
    return (0L until 7L).map { first.plus(it) }
}

// ---------- Zen mode ----------

@Composable
fun ZenCard(prefs: Prefs, version: Int, onNeedEngine: () -> Unit = {}) {
    val ctx = androidx.compose.ui.platform.LocalContext.current
    // Using `version` makes Compose redraw this card whenever a preference changes; a parameter
    // the body never reads is ignored when deciding what to redraw (the Monk card stayed locked).
    val premium = remember(version) { prefs.premium }
    val until = prefs.zenUntil
    var now by remember { mutableLongStateOf(System.currentTimeMillis()) }
    val active = premium && Zen.isActive(until, now)
    var choosing by rememberSaveable { mutableStateOf(false) }
    var allowing by rememberSaveable { mutableStateOf(false) }
    LaunchedEffect(until) {
        while (Zen.isActive(until, System.currentTimeMillis())) {
            now = System.currentTimeMillis()
            delay(1000)
        }
        now = System.currentTimeMillis()
    }

    Group {
        Column(Modifier.padding(horizontal = 18.dp, vertical = 14.dp).animateContentSize()) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .alpha(if (premium) 1f else 0.5f)
                    .clickable(enabled = premium && !active) { choosing = true },
            ) {
                Icon(painterIcon(), null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(20.dp))
                Spacer(Modifier.width(12.dp))
                Column(Modifier.weight(1f)) {
                    Text(stringResource(R.string.zen_title), style = MaterialTheme.typography.bodyLarge)
                    Text(
                        when {
                            !premium -> stringResource(R.string.premium_needed)
                            active && until == Long.MAX_VALUE -> stringResource(R.string.zen_on)
                            active -> stringResource(R.string.zen_left, formatLeft(until - now))
                            else -> stringResource(R.string.zen_sub)
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = if (active) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
                Switch(checked = active, onCheckedChange = null, enabled = premium && !active)
            }
            if (active) {
                Spacer(Modifier.height(8.dp))
                if (prefs.strictActive) {
                    Text(stringResource(R.string.strict_locked), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                } else {
                    OutlinedButton(onClick = { prefs.zenUntil = 0L }, shape = RoundedCornerShape(12.dp)) { Text(stringResource(R.string.zen_end)) }
                }
            }
            if (premium) {
                TextButton(onClick = { allowing = true }, enabled = !(active && prefs.strictActive)) {
                    Text(stringResource(R.string.zen_also_allow) + if (prefs.zenExtras.isNotEmpty()) " (${prefs.zenExtras.size})" else "")
                }
            }
        }
    }

    if (choosing) {
        AlertDialog(
            onDismissRequest = { choosing = false },
            title = { Text(stringResource(R.string.zen_how_long)) },
            text = {
                Column {
                    Zen.DURATIONS.forEach { minutes ->
                        val label = when {
                            minutes == null -> stringResource(R.string.zen_until_off)
                            minutes < 60 -> androidx.compose.ui.res.pluralStringResource(R.plurals.zen_minutes, minutes, minutes)
                            else -> androidx.compose.ui.res.pluralStringResource(R.plurals.zen_hours, minutes / 60, minutes / 60)
                        }
                        Text(
                            label,
                            style = MaterialTheme.typography.bodyLarge,
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(10.dp))
                                .clickable {
                                    choosing = false
                                    if (!Guard.anyEngine(ctx)) {
                                        onNeedEngine()
                                    } else {
                                        prefs.zenUntil = if (minutes == null) Long.MAX_VALUE else System.currentTimeMillis() + minutes * 60_000L
                                    }
                                }
                                .padding(vertical = 12.dp, horizontal = 8.dp),
                        )
                    }
                    Text(stringResource(R.string.zen_note), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.padding(top = 8.dp))
                }
            },
            confirmButton = { TextButton(onClick = { choosing = false }) { Text(stringResource(R.string.cancel)) } },
        )
    }

    if (allowing) ZenAllowDialog(prefs, onDismiss = { allowing = false })
}

@Composable
private fun ZenAllowDialog(prefs: Prefs, onDismiss: () -> Unit) {
    val ctx = androidx.compose.ui.platform.LocalContext.current
    val all by androidx.compose.runtime.produceState<List<CustomApps.Installed>?>(initialValue = null) {
        value = kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.IO) {
            val essentials = Zen.essentials(ctx, emptySet())
            CustomApps.installedAll(ctx).filter { !Zen.isAllowed(it.pkg, essentials) }
        }
    }
    var extras by remember { mutableStateOf(prefs.zenExtras) }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(stringResource(R.string.zen_also_allow)) },
        text = {
            Column {
                Text(stringResource(R.string.zen_also_allow_hint), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                androidx.compose.foundation.lazy.LazyColumn(Modifier.padding(top = 8.dp).heightIn(max = 380.dp)) {
                    items(all.orEmpty().size) { i ->
                        val app = all!![i]
                        val on = app.pkg in extras
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.fillMaxWidth().clickable { extras = if (on) extras - app.pkg else extras + app.pkg }.padding(vertical = 6.dp),
                        ) {
                            Checkbox(checked = on, onCheckedChange = null, modifier = Modifier.padding(end = 8.dp))
                            AppIcon(app.pkg, size = 32)
                            Spacer(Modifier.width(10.dp))
                            Text(app.label, style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                }
            }
        },
        confirmButton = { TextButton(onClick = { prefs.zenExtras = extras; onDismiss() }) { Text(stringResource(R.string.ok)) } },
        dismissButton = { TextButton(onClick = onDismiss) { Text(stringResource(R.string.cancel)) } },
    )
}

private fun formatLeft(ms: Long): String {
    val total = (ms / 1000).coerceAtLeast(0)
    val h = total / 3600
    val m = (total % 3600) / 60
    val s = total % 60
    return if (h > 0) "%d:%02d:%02d".format(h, m, s) else "%d:%02d".format(m, s)
}
