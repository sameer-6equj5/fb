package com.feedblock

import android.content.Context
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.KeyboardArrowDown
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import androidx.core.graphics.drawable.toBitmap
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

private const val COLLAPSED_ROWS = 5

/** "Your apps": any installed app the user wants blocked completely. */
@Composable
fun CustomAppsCard(prefs: Prefs, version: Int, onLocked: () -> Unit, onNeedEngine: () -> Unit = {}) {
    // Using `version` makes Compose redraw this card whenever a preference changes; a parameter
    // the body never reads is ignored when deciding what to redraw (the Monk card stayed locked).
    val added = remember(version) { CustomApps.blocked(prefs) }
    var picking by rememberSaveable { mutableStateOf(false) }
    var showAll by rememberSaveable { mutableStateOf(false) }
    var confirmBlockAll by rememberSaveable { mutableStateOf(false) }
    var confirmUnblockAll by rememberSaveable { mutableStateOf(false) }
    val ctx = LocalContext.current
    var blocking by remember { mutableStateOf(false) }

    Group {
        Column(Modifier.padding(vertical = 4.dp)) {
            // "Block all apps" runs in the background: show that something is happening.
            if (blocking) androidx.compose.material3.LinearProgressIndicator(Modifier.fillMaxWidth().padding(horizontal = 18.dp, vertical = 6.dp))
            // After "Block all apps" the list can be 150 long: show a few, the rest on request.
            val shown = if (showAll || added.size <= COLLAPSED_ROWS + 1) added else added.take(COLLAPSED_ROWS)
            shown.forEach { app ->
                val pkg = app.packages.first()
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth().padding(start = 16.dp, end = 4.dp, top = 6.dp, bottom = 6.dp),
                ) {
                    AppIcon(pkg)
                    Spacer(Modifier.width(14.dp))
                    Column(Modifier.weight(1f)) {
                        Text(app.name, style = MaterialTheme.typography.bodyLarge)
                        Text(stringResource(R.string.custom_blocked_sub), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary)
                    }
                    IconButton(onClick = { if (prefs.strictActive) onLocked() else prefs.removeCustom(pkg) }) {
                        Icon(Icons.Rounded.Close, contentDescription = stringResource(R.string.custom_remove), tint = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }
            if (shown.size < added.size) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth().clickable { showAll = true }.padding(horizontal = 18.dp, vertical = 12.dp),
                ) {
                    Icon(Icons.Rounded.KeyboardArrowDown, contentDescription = stringResource(R.string.expand), tint = MaterialTheme.colorScheme.primary)
                    Spacer(Modifier.width(12.dp))
                    Text("+${added.size - shown.size}", style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.primary)
                }
            }
            if (added.isNotEmpty()) HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant, modifier = Modifier.padding(start = 18.dp))
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth().clickable { picking = true }.padding(horizontal = 18.dp, vertical = 14.dp),
            ) {
                Icon(Icons.Rounded.Add, null, tint = MaterialTheme.colorScheme.primary)
                Spacer(Modifier.width(12.dp))
                Text(stringResource(R.string.custom_add), style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.primary)
            }
            if (added.size >= 2 || prefs.blockAllUsed) {
                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant, modifier = Modifier.padding(start = 18.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                        .clickable { if (prefs.strictActive) onLocked() else confirmUnblockAll = true }
                        .padding(horizontal = 18.dp, vertical = 14.dp),
                ) {
                    Icon(Icons.Rounded.Close, null, tint = MaterialTheme.colorScheme.onSurfaceVariant)
                    Spacer(Modifier.width(12.dp))
                    Text(stringResource(R.string.custom_unblock_all), style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        }
    }

    if (picking) AppPicker(prefs, onDismiss = { picking = false }, onBlockAll = {
        picking = false
        // No engine can close apps yet: go straight to setting one up, instead of a dead end.
        if (Guard.anyEngine(ctx)) confirmBlockAll = true else onNeedEngine()
    })
    if (confirmBlockAll) {
        AlertDialog(
            onDismissRequest = { confirmBlockAll = false },
            title = { Text(stringResource(R.string.custom_block_all_title)) },
            text = { Text(stringResource(R.string.custom_block_all_body)) },
            confirmButton = {
                Button(onClick = {
                    confirmBlockAll = false
                    if (!Guard.anyEngine(ctx)) { onNeedEngine(); return@Button }
                    blocking = true
                    // A plain thread, not the card's scope: the card may scroll away before it's done.
                    val app = ctx.applicationContext
                    Thread {
                        val apps = CustomApps.blockAllCandidates(CustomApps.installed(app), Zen.essentials(app, emptySet()))
                        prefs.blockAll(apps, installedRuleApps(app))
                        android.os.Handler(android.os.Looper.getMainLooper()).post { blocking = false }
                    }.start()
                }) { Text(stringResource(R.string.custom_block_all_confirm)) }
            },
            dismissButton = { TextButton(onClick = { confirmBlockAll = false }) { Text(stringResource(R.string.cancel)) } },
        )
    }
    if (confirmUnblockAll) {
        AlertDialog(
            onDismissRequest = { confirmUnblockAll = false },
            title = { Text(stringResource(R.string.custom_unblock_all_title)) },
            text = { Text(stringResource(R.string.custom_unblock_all_body)) },
            confirmButton = { TextButton(onClick = { prefs.unblockAll(); confirmUnblockAll = false }) { Text(stringResource(R.string.custom_unblock_all)) } },
            dismissButton = { TextButton(onClick = { confirmUnblockAll = false }) { Text(stringResource(R.string.cancel)) } },
        )
    }
}

@Composable
private fun AppPicker(prefs: Prefs, onDismiss: () -> Unit, onBlockAll: () -> Unit) {
    val ctx = LocalContext.current
    var query by rememberSaveable { mutableStateOf("") }
    val all by produceState<List<CustomApps.Installed>?>(initialValue = null) {
        value = withContext(Dispatchers.IO) { CustomApps.installed(ctx) }
    }
    val already = prefs.customPackages
    val available = all.orEmpty().filter { it.pkg !in already }
    val shown = available.filter { it.label.contains(query.trim(), ignoreCase = true) }
    val selected = remember { mutableStateListOf<String>() }
    val allShownSelected = shown.isNotEmpty() && shown.all { it.pkg in selected }

    fun toggle(pkg: String) { if (pkg in selected) selected.remove(pkg) else selected.add(pkg) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(stringResource(R.string.custom_add)) },
        text = {
            Column {
                OutlinedTextField(
                    value = query,
                    onValueChange = { query = it },
                    singleLine = true,
                    leadingIcon = { Icon(Icons.Rounded.Search, null) },
                    placeholder = { Text(stringResource(R.string.custom_search)) },
                    modifier = Modifier.fillMaxWidth(),
                )
                // The drastic option lives here, next to choosing apps one by one.
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .clickable(onClick = onBlockAll)
                        .padding(horizontal = 6.dp, vertical = 10.dp),
                ) {
                    Icon(painterResource(R.drawable.ic_shield), null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(20.dp))
                    Spacer(Modifier.width(12.dp))
                    Column(Modifier.weight(1f)) {
                        Text(stringResource(R.string.custom_block_all), style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.primary)
                        Text(stringResource(R.string.custom_block_all_sub), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                Spacer(Modifier.padding(4.dp))
                if (all == null) {
                    // Reading the installed apps takes a moment on some phones.
                    Box(Modifier.fillMaxWidth().padding(24.dp), contentAlignment = Alignment.Center) {
                        androidx.compose.material3.CircularProgressIndicator(Modifier.size(28.dp))
                    }
                }
                if (all != null && shown.isEmpty()) {
                    Text(stringResource(R.string.custom_none_left), style = MaterialTheme.typography.bodySmall, modifier = Modifier.padding(8.dp))
                }
                if (shown.size > 1) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .clickable(role = Role.Checkbox) {
                                if (allShownSelected) selected.removeAll(shown.map { it.pkg }.toSet())
                                else shown.forEach { if (it.pkg !in selected) selected.add(it.pkg) }
                            }
                            .padding(end = 6.dp),
                    ) {
                        Checkbox(checked = allShownSelected, onCheckedChange = null, modifier = Modifier.padding(12.dp))
                        Text(stringResource(R.string.custom_select_all), style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.primary)
                    }
                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                }
                LazyColumn(Modifier.heightIn(max = 360.dp)) {
                    items(shown, key = { it.pkg }) { app ->
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(12.dp))
                                .clickable(role = Role.Checkbox) { toggle(app.pkg) }
                                .padding(start = 6.dp, end = 6.dp, top = 6.dp, bottom = 6.dp),
                        ) {
                            AppIcon(app.pkg)
                            Spacer(Modifier.width(12.dp))
                            Text(app.label, style = MaterialTheme.typography.bodyLarge, modifier = Modifier.weight(1f))
                            Checkbox(checked = app.pkg in selected, onCheckedChange = null)
                        }
                    }
                }
            }
        },
        confirmButton = {
            Button(
                enabled = selected.isNotEmpty(),
                onClick = {
                    prefs.addCustomAll(available.filter { it.pkg in selected })
                    onDismiss()
                },
            ) {
                Text(if (selected.isEmpty()) stringResource(R.string.custom_add) else pluralStringResource(R.plurals.custom_block_n, selected.size, selected.size))
            }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text(stringResource(R.string.cancel)) } },
    )
}

/** The app's real launcher icon, loaded off the main thread. */
@Composable
fun AppIcon(pkg: String, size: Int = 38) {
    val ctx = LocalContext.current
    val icon by produceState<ImageBitmap?>(initialValue = null, pkg) {
        value = IconCache.get(pkg, size) ?: withContext(Dispatchers.IO) { loadIcon(ctx, pkg, size) }
    }
    Box(Modifier.size(size.dp).clip(RoundedCornerShape(11.dp)), contentAlignment = Alignment.Center) {
        icon?.let { Image(it, contentDescription = null, modifier = Modifier.size(size.dp)) }
    }
}

/** Loads (and remembers) an app's icon; null if the app isn't installed. Call off the main thread. */
internal fun loadIcon(ctx: Context, pkg: String, sizeDp: Int): ImageBitmap? = IconCache.get(pkg, sizeDp) ?: runCatching {
    val px = (sizeDp * ctx.resources.displayMetrics.density).toInt()
    ctx.packageManager.getApplicationIcon(pkg).toBitmap(px, px).asImageBitmap()
}.getOrNull()?.also { IconCache.put(pkg, sizeDp, it) }

/** Icons already drawn once, so lists and dialogs don't reload them (small: a few dozen icons). */
internal object IconCache {
    private val map = android.util.LruCache<String, ImageBitmap>(120)
    fun get(pkg: String, size: Int): ImageBitmap? = map.get("$pkg@$size")
    fun put(pkg: String, size: Int, b: ImageBitmap) { map.put("$pkg@$size", b) }
}

/** Which built-in apps are installed on this phone, so the lists only show what's relevant. */
fun installedRuleApps(ctx: Context): Set<String> {
    val pm = ctx.packageManager
    return Rules.apps.filter { app ->
        app.packages.any { runCatching { pm.getPackageInfo(it, 0) }.isSuccess }
    }.map { it.id }.toSet()
}
