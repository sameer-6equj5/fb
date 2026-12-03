package com.feedblock

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import java.time.format.TextStyle

/**
 * Premium: the last 7 days, read from this phone only. Deliberately calm: no streaks to lose,
 * no "time saved" guesses, no comparisons. Hide and Reset are always one tap away.
 */
@Composable
fun StatsCard(prefs: Prefs, version: Int) {
    if (!prefs.premium) return
    var confirmReset by rememberSaveable { mutableStateOf(false) }

    if (prefs.statsHidden) {
        Group {
            Row(Modifier.padding(start = 18.dp, end = 8.dp, top = 6.dp, bottom = 6.dp), verticalAlignment = Alignment.CenterVertically) {
                Text(stringResource(R.string.stats_hidden), style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.weight(1f))
                TextButton(onClick = { prefs.statsHidden = false }) { Text(stringResource(R.string.stats_show)) }
            }
        }
        return
    }

    val week = prefs.week()
    val apps = remember(version) { prefs.allApps().associateBy { it.id } }

    Group {
        Column(Modifier.padding(start = 18.dp, end = 18.dp, top = 14.dp, bottom = 4.dp)) {
            Row(verticalAlignment = Alignment.Bottom) {
                Text(stringResource(R.string.stats_title), style = MaterialTheme.typography.titleMedium, modifier = Modifier.weight(1f))
                Text(
                    pluralStringResource(R.plurals.stats_total, week.total, week.total),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            Spacer(Modifier.height(14.dp))
            WeekBars(week)

            if (week.total == 0 && week.monkMs < 60_000L) {
                Spacer(Modifier.height(12.dp))
                Text(stringResource(R.string.stats_empty), style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }

            if (week.top.isNotEmpty()) {
                Spacer(Modifier.height(16.dp))
                Text(stringResource(R.string.stats_top), style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.onSurfaceVariant)
                week.top.forEach { (id, n) ->
                    Row(Modifier.fillMaxWidth().padding(vertical = 6.dp), verticalAlignment = Alignment.CenterVertically) {
                        val app = apps[id]
                        when {
                            id == Stats.MONK -> Box(
                                Modifier.size(26.dp).clip(RoundedCornerShape(8.dp)).background(MaterialTheme.colorScheme.primary.copy(alpha = 0.14f)),
                                contentAlignment = Alignment.Center,
                            ) { Icon(painterResource(R.drawable.ic_shield), null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(15.dp)) }
                            app != null -> AppIcon(app.packages.first(), size = 26)
                            else -> Spacer(Modifier.size(26.dp))
                        }
                        Spacer(Modifier.width(12.dp))
                        Text(
                            when {
                                id == Stats.MONK -> stringResource(R.string.zen_title)
                                app != null -> app.name
                                else -> id.removePrefix("custom:")
                            },
                            style = MaterialTheme.typography.bodyLarge,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.weight(1f),
                        )
                        Text("$n", style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.SemiBold)
                    }
                }
            }

            if (week.monkMs >= 60_000L) {
                Spacer(Modifier.height(10.dp))
                Text(
                    stringResource(R.string.stats_monk, duration(week.monkMs)),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.SemiBold,
                )
            }

            Spacer(Modifier.height(12.dp))
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                TextButton(onClick = { prefs.statsHidden = true }) { Text(stringResource(R.string.stats_hide)) }
                TextButton(onClick = { confirmReset = true }) { Text(stringResource(R.string.stats_reset)) }
            }
        }
    }

    if (confirmReset) {
        AlertDialog(
            onDismissRequest = { confirmReset = false },
            title = { Text(stringResource(R.string.stats_reset_title)) },
            text = { Text(stringResource(R.string.stats_reset_body)) },
            confirmButton = { TextButton(onClick = { prefs.resetStats(); confirmReset = false }) { Text(stringResource(R.string.stats_reset)) } },
            dismissButton = { TextButton(onClick = { confirmReset = false }) { Text(stringResource(R.string.cancel)) } },
        )
    }
}

@Composable
private fun WeekBars(week: Stats.Week) {
    val locale = LocalConfiguration.current.locales[0]
    val max = (week.perDay.maxOrNull() ?: 0).coerceAtLeast(1)
    val primary = MaterialTheme.colorScheme.primary
    Row(Modifier.fillMaxWidth().height(96.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        week.days.forEachIndexed { i, day ->
            val n = week.perDay[i]
            val isToday = i == week.days.lastIndex
            val name = day.dayOfWeek.getDisplayName(TextStyle.SHORT, locale)
            val desc = stringResource(R.string.stats_bar_desc, name, n)
            val fraction by animateFloatAsState(n.toFloat() / max, label = "bar")
            Column(
                Modifier.weight(1f).fillMaxHeight().clearAndSetSemantics { contentDescription = desc },
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Box(Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.BottomCenter) {
                    Box(
                        Modifier
                            .fillMaxWidth()
                            .fillMaxHeight(fraction.coerceAtLeast(0.04f))
                            .clip(RoundedCornerShape(6.dp))
                            .background(if (isToday) primary else primary.copy(alpha = if (n == 0) 0.12f else 0.35f)),
                    )
                }
                Spacer(Modifier.height(6.dp))
                Text(
                    day.dayOfWeek.getDisplayName(TextStyle.NARROW, locale),
                    style = MaterialTheme.typography.bodySmall,
                    color = if (isToday) primary else MaterialTheme.colorScheme.onSurfaceVariant,
                    fontWeight = if (isToday) FontWeight.SemiBold else FontWeight.Normal,
                )
            }
        }
    }
}

/** "3 hours 20 minutes", in the app's language (reuses Monk mode's own plurals). */
@Composable
private fun duration(ms: Long): String {
    val minutes = ms / 60_000L
    val h = (minutes / 60).toInt()
    val m = (minutes % 60).toInt()
    val hours = if (h > 0) pluralStringResource(R.plurals.zen_hours, h, h) else null
    val mins = if (m > 0 || h == 0) pluralStringResource(R.plurals.zen_minutes, m, m) else null
    return listOfNotNull(hours, mins).joinToString(" ")
}
