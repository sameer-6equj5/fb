package com.feedblock

import android.content.Context
import android.graphics.Rect
import android.view.accessibility.AccessibilityNodeInfo
import java.io.File
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

/**
 * Saves the *layout* of screens (view ids, short labels, tab state, positions) so new blocking
 * rules can be written for screens we can't inspect remotely. Long text is dropped, so message
 * bodies and captions aren't kept, but short labels like names can appear.
 *
 * Files stay in the app's private storage until the user taps Share.
 */
object ScreenCapture {
    private const val MAX_FILES = 40
    private const val MAX_NODES = 2500
    private const val MAX_LABEL = 30

    fun dir(ctx: Context) = File(ctx.filesDir, "captures").apply { mkdirs() }

    fun count(ctx: Context) = dir(ctx).listFiles { f -> f.name.endsWith(".txt") && f.name != BUNDLE }?.size ?: 0

    fun clear(ctx: Context) {
        dir(ctx).listFiles()?.forEach { it.delete() }
    }

    /** Joins every capture into one file for sharing. */
    fun bundle(ctx: Context): File? {
        val files = dir(ctx).listFiles { f -> f.name.endsWith(".txt") && f.name != BUNDLE }?.sortedBy { it.name }
        if (files.isNullOrEmpty()) return null
        val out = File(dir(ctx), BUNDLE)
        out.bufferedWriter().use { w -> files.forEach { w.write(it.readText()); w.write("\n\n") } }
        return out
    }

    /** A cheap fingerprint of a screen's structure, used to skip near-identical captures. */
    fun signature(root: AccessibilityNodeInfo): Int {
        val ids = HashSet<String>()
        walk(root) { node, _ -> node.viewIdResourceName?.let(ids::add) }
        return (root.packageName?.toString().hashCode() * 31) + ids.hashCode()
    }

    fun save(ctx: Context, root: AccessibilityNodeInfo, screenW: Int, screenH: Int) {
        val pkg = root.packageName?.toString() ?: return
        val stamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss-SSS"))
        val sb = StringBuilder()
        sb.append("# FeedBlock capture  app=").append(pkg)
            .append("  screen=").append(screenW).append('x').append(screenH)
            .append("  time=").append(stamp).append('\n')
        val r = Rect()
        walk(root) { node, depth ->
            node.getBoundsInScreen(r)
            sb.append("  ".repeat(depth.coerceAtMost(40)))
            sb.append(node.className?.toString()?.substringAfterLast('.') ?: "?")
            node.viewIdResourceName?.let { sb.append(" id=").append(it.substringAfter(":id/")) }
            label(node.contentDescription)?.let { sb.append(" desc=\"").append(it).append('"') }
            // Visible text only on buttons and tabs (their names); never on content like messages.
            if (node.isClickable || node.isSelected) label(node.text)?.let { sb.append(" text=\"").append(it).append('"') }
            if (node.isSelected) sb.append(" SELECTED")
            if (node.isClickable) sb.append(" click")
            if (node.isScrollable) sb.append(" scroll")
            sb.append(" [").append(r.left).append(',').append(r.top).append(',')
                .append(r.right).append(',').append(r.bottom).append("]\n")
        }
        val dir = dir(ctx)
        File(dir, "$stamp-$pkg.txt").writeText(sb.toString())

        dir.listFiles { f -> f.name != BUNDLE }?.sortedBy { it.name }?.dropLast(MAX_FILES)?.forEach { it.delete() }
    }

    /**
     * Keeps short labels like "Shorts" or "Search". Long text (messages, captions) and anything
     * with 3+ digits (OTPs, balances, phone numbers) is replaced by a placeholder.
     */
    internal fun label(s: CharSequence?): String? {
        if (s.isNullOrBlank()) return null
        val t = s.toString().replace('\n', ' ').replace('"', '\'')
        if (t.count { it.isDigit() } >= 3) return "…number"
        return if (t.length <= MAX_LABEL) t else "…${t.length} chars"
    }

    private inline fun walk(root: AccessibilityNodeInfo, visit: (AccessibilityNodeInfo, Int) -> Unit) {
        val stack = ArrayDeque<Pair<AccessibilityNodeInfo, Int>>()
        stack.addLast(root to 0)
        var seen = 0
        while (stack.isNotEmpty() && seen++ < MAX_NODES) {
            val (node, depth) = stack.removeLast()
            if (!node.isVisibleToUser) continue
            visit(node, depth)
            for (i in node.childCount - 1 downTo 0) node.getChild(i)?.let { stack.addLast(it to depth + 1) }
        }
    }

    private const val BUNDLE = "feedblock-captures.txt"
}
