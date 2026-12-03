package com.feedblock

import android.content.Context
import android.content.res.Configuration
import android.graphics.PixelFormat
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.os.Build
import android.util.TypedValue
import android.view.Gravity
import android.view.View
import android.view.WindowManager
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView

/**
 * The full-screen "this app is blocked" page the App blocking engine draws over a blocked app
 * (a "display over other apps" window). It only ever stays up while that app is in front, and
 * never longer than [MAX_SHOW_MS] without being re-confirmed, so it can't strand anyone.
 * Plain Views: no Compose runtime in the background service.
 */
class BlockScreen(
    private val ctx: Context,
    private val onHome: () -> Unit,
    /** App blocking draws a "display over other apps" window; the Accessibility service its own overlay type. */
    private val windowType: Int = if (Build.VERSION.SDK_INT >= 26) WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY
        else @Suppress("DEPRECATION") WindowManager.LayoutParams.TYPE_PHONE,
) {

    private val wm = ctx.getSystemService(Context.WINDOW_SERVICE) as WindowManager
    private var view: View? = null
    private var shownFor: String? = null
    var shownAt = 0L
        private set

    val isShowing get() = view != null

    /** [key] identifies what's blocked (app id); the page is rebuilt only when it changes. */
    fun show(key: String, title: String, body: String, now: Long) {
        shownAt = now
        if (shownFor == key && view != null) return
        hide()
        val v = build(title, body)
        val p = WindowManager.LayoutParams(
            WindowManager.LayoutParams.MATCH_PARENT, WindowManager.LayoutParams.MATCH_PARENT,
            windowType,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE or WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN,
            PixelFormat.OPAQUE,
        ).apply { gravity = Gravity.TOP or Gravity.START }
        runCatching { wm.addView(v, p) }.onSuccess {
            view = v; shownFor = key
            // A quick fade, so it never snaps in.
            v.alpha = 0f
            v.animate().alpha(1f).setDuration(120).start()
        }
    }

    fun hide() {
        view?.let { runCatching { wm.removeViewImmediate(it) } }
        view = null
        shownFor = null
    }

    internal fun build(title: String, body: String): View {
        val dark = (ctx.resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK) == Configuration.UI_MODE_NIGHT_YES
        val bg = if (dark) 0xFF0F0F14.toInt() else 0xFFF5F5FA.toInt()
        val fg = if (dark) 0xFFEDEDF4.toInt() else 0xFF16161D.toInt()
        val muted = if (dark) 0xFFA3A3B5.toInt() else 0xFF6B6B7B.toInt()
        val brand = if (dark) 0xFF8E84FF.toInt() else 0xFF5B4CF0.toInt()

        val column = LinearLayout(ctx).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            setPadding(dp(32), dp(24), dp(32), dp(24))
        }
        column.addView(ImageView(ctx).apply {
            setImageResource(R.drawable.ic_shield)
            setColorFilter(brand)
            background = GradientDrawable().apply { shape = GradientDrawable.OVAL; setColor(brand and 0x00FFFFFF or 0x1F000000) }
            setPadding(dp(14), dp(14), dp(14), dp(14))
        }, LinearLayout.LayoutParams(dp(56), dp(56)).apply { bottomMargin = dp(18) })
        column.addView(text(title, fg, 20f, bold = true))
        column.addView(
            text(body, muted, 14f).apply { setLineSpacing(0f, 1.25f); maxWidth = dp(300) },
            LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT)
                .apply { topMargin = dp(6); bottomMargin = dp(24) },
        )
        column.addView(TextView(ctx).apply {
            text = ctx.getString(R.string.guard_go_home)
            gravity = Gravity.CENTER
            setTextSize(TypedValue.COMPLEX_UNIT_SP, 15f)
            typeface = Typeface.create("sans-serif-medium", Typeface.NORMAL)
            setTextColor(0xFFFFFFFF.toInt())
            background = GradientDrawable().apply { cornerRadius = dp(24).toFloat(); setColor(brand) }
            setPadding(dp(16), 0, dp(16), 0)
            isClickable = true
            setOnClickListener { onHome() }
        }, LinearLayout.LayoutParams(dp(260), dp(48)))

        return FrameLayout(ctx).apply {
            setBackgroundColor(bg)
            isClickable = true // nothing underneath can be touched
            addView(column, FrameLayout.LayoutParams(FrameLayout.LayoutParams.WRAP_CONTENT, FrameLayout.LayoutParams.WRAP_CONTENT, Gravity.CENTER))
        }
    }

    private fun text(s: String, color: Int, sp: Float, bold: Boolean = false) = TextView(ctx).apply {
        text = s
        setTextColor(color)
        setTextSize(TypedValue.COMPLEX_UNIT_SP, sp)
        gravity = Gravity.CENTER
        if (bold) typeface = Typeface.create("sans-serif-medium", Typeface.NORMAL)
    }

    private fun dp(v: Int) = (v * ctx.resources.displayMetrics.density).toInt()

    companion object {
        /** Re-confirmed on every check (5 a second); if checks stop, the page goes away. */
        const val MAX_SHOW_MS = 4_000L
        /** How long the page shows before FeedBlock goes Home (or Back): long enough to read, short enough not to annoy. */
        const val HOLD_MS = 800L
    }
}
