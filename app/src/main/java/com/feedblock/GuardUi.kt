package com.feedblock

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRight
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp

/**
 * FeedBlock Lite's setup card ("App blocking", see Guard): the two permissions as steps, until
 * both are given. [resumes] changes whenever the screen comes back, e.g. from Settings.
 */
@Composable
fun LiteSetupCard(resumes: Int) {
    val ctx = LocalContext.current
    val usage = remember(resumes) { Guard.hasUsageAccess(ctx) }
    val overlay = remember(resumes) { Guard.hasOverlay(ctx) }
    var disclose by rememberSaveable { mutableStateOf(false) }
    androidx.compose.material3.Surface(
        shape = RoundedCornerShape(24.dp),
        color = MaterialTheme.colorScheme.tertiaryContainer,
        modifier = Modifier.fillMaxWidth(),
    ) {
        Column(Modifier.padding(22.dp).animateContentSize()) {
            Text(stringResource(R.string.lite_setup_title), style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.onTertiaryContainer)
            Spacer(Modifier.height(6.dp))
            Text(
                stringResource(R.string.guard_body),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onTertiaryContainer.copy(alpha = 0.85f),
            )
            Spacer(Modifier.height(12.dp))
            Checklist(usage, overlay, color = MaterialTheme.colorScheme.onTertiaryContainer)
            Spacer(Modifier.height(16.dp))
            // One big button that always does the next thing.
            androidx.compose.material3.Button(
                onClick = { if (!usage) disclose = true else openOverlay(ctx) },
                shape = RoundedCornerShape(14.dp),
                colors = androidx.compose.material3.ButtonDefaults.buttonColors(containerColor = Brand, contentColor = androidx.compose.ui.graphics.Color.White),
                contentPadding = androidx.compose.foundation.layout.PaddingValues(vertical = 14.dp),
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text(stringResource(if (!usage) R.string.guard_step_usage else R.string.guard_step_overlay), style = MaterialTheme.typography.bodyLarge)
            }
        }
    }
    if (disclose) UsageDisclosure(onDismiss = { disclose = false })
}

/** Opened when Monk mode or Block all apps needs App blocking (FeedBlock Lite). Closes itself once set up. */
@Composable
fun GuardSetupDialog(resumes: Int, onDismiss: () -> Unit) {
    val ctx = LocalContext.current
    val usage = remember(resumes) { Guard.hasUsageAccess(ctx) }
    val overlay = remember(resumes) { Guard.hasOverlay(ctx) }
    var disclose by rememberSaveable { mutableStateOf(false) }
    if (usage && overlay) {
        androidx.compose.runtime.LaunchedEffect(Unit) { onDismiss() }
        return
    }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(stringResource(R.string.lite_setup_title)) },
        text = {
            Column {
                Text(stringResource(R.string.guard_body), style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Spacer(Modifier.height(6.dp))
                Step(stringResource(R.string.guard_step_usage), done = usage, onClick = { disclose = true })
                Step(stringResource(R.string.guard_step_overlay), done = overlay) { openOverlay(ctx) }
            }
        },
        confirmButton = { TextButton(onClick = onDismiss) { Text(stringResource(R.string.cancel)) } },
    )
    if (disclose) UsageDisclosure(onDismiss = { disclose = false })
}

/** The two permissions, ticked off as they're given. */
@Composable
private fun Checklist(usage: Boolean, overlay: Boolean, color: androidx.compose.ui.graphics.Color) {
    Column(verticalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(8.dp)) {
        listOf(R.string.guard_step_usage to usage, R.string.guard_step_overlay to overlay).forEachIndexed { i, (label, done) ->
            Row(verticalAlignment = Alignment.CenterVertically) {
                if (done) {
                    Icon(Icons.Rounded.CheckCircle, null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(22.dp))
                } else {
                    androidx.compose.foundation.layout.Box(
                        Modifier.size(22.dp).clip(androidx.compose.foundation.shape.CircleShape)
                            .background(color.copy(alpha = 0.12f)),
                        contentAlignment = Alignment.Center,
                    ) { Text("${i + 1}", style = MaterialTheme.typography.labelMedium, color = color) }
                }
                Spacer(Modifier.width(12.dp))
                Text(
                    stringResource(label),
                    style = MaterialTheme.typography.bodyMedium,
                    color = if (done) color.copy(alpha = 0.6f) else color,
                    textDecoration = if (done) androidx.compose.ui.text.style.TextDecoration.LineThrough else null,
                )
            }
        }
    }
}

private fun openOverlay(ctx: android.content.Context) {
    Guard.returnWhenGranted(ctx)
    runCatching { ctx.startActivity(Guard.overlayIntent(ctx)) }
}

@Composable
private fun UsageDisclosure(onDismiss: () -> Unit) {
    val ctx = LocalContext.current
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(stringResource(R.string.guard_disclosure_title)) },
        text = { Text(stringResource(R.string.guard_disclosure_body)) },
        confirmButton = {
            TextButton(onClick = {
                onDismiss()
                Guard.returnWhenGranted(ctx)
                runCatching { ctx.startActivity(Guard.usageAccessIntent(ctx)) }
            }) { Text(stringResource(R.string.guard_continue)) }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text(stringResource(R.string.cancel)) } },
    )
}

/**
 * "Keep FeedBlock running": shown only on phones whose battery savers kill apps, or when App
 * blocking needs it, and only until done. Each step is one tap to the right Settings page.
 */
@Composable
fun KeepAliveCard(prefs: Prefs, onDone: () -> Unit) {
    val ctx = LocalContext.current
    val batteryFree = KeepAlive.batteryFree(ctx)
    val aggressive = KeepAlive.aggressiveMaker()
    Group {
        Column(Modifier.padding(horizontal = 18.dp, vertical = 14.dp).animateContentSize()) {
            Text(stringResource(if (Guard.accessibilityApp) R.string.keepalive_title else R.string.lite_keepalive_title), style = MaterialTheme.typography.bodyLarge)
            Step(stringResource(R.string.keepalive_battery), done = batteryFree) { KeepAlive.openBattery(ctx) }
            if (aggressive) Step(stringResource(R.string.keepalive_autostart), done = prefs.autostartOpened) {
                prefs.autostartOpened = true
                KeepAlive.openAutostart(ctx)
                onDone()
            }
        }
    }
}

@Composable
private fun Step(label: String, done: Boolean, onClick: () -> Unit) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .clickable(enabled = !done, role = Role.Button, onClick = onClick)
            .padding(vertical = 10.dp),
    ) {
        Icon(
            if (done) Icons.Rounded.CheckCircle else Icons.AutoMirrored.Rounded.KeyboardArrowRight, null,
            tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(20.dp),
        )
        Spacer(Modifier.width(12.dp))
        Text(
            label,
            style = MaterialTheme.typography.bodyMedium,
            color = if (done) MaterialTheme.colorScheme.onSurfaceVariant else MaterialTheme.colorScheme.primary,
        )
    }
}
