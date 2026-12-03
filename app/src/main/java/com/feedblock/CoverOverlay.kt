package com.feedblock

import android.accessibilityservice.AccessibilityService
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
 * The calm card drawn over a suggestion feed (e.g. YouTube Home). It sits above the app's
 * bottom tab bar, so tabs stay usable, and offers shortcuts like "Search YouTube".
 *
 * Plain Views on purpose: no Compose runtime inside the service keeps it light.
 */
class CoverOverlay(
    private val service: AccessibilityService,
    private val onShortcut: (pkg: String, TargetApp, Shortcut) -> Unit,
    private val onLeave: () -> Unit,
) {
    private val wm = service.getSystemService(Context.WINDOW_SERVICE) as WindowManager
    private var view: View? = null
    private var shownFor: Pair<String, Feature>? = null
    private var params: WindowManager.LayoutParams? = null

    val isShowing get() = view != null

    fun show(pkg: String, app: TargetApp, feature: Feature, top: Int, bottom: Int) {
        val height = (bottom - top).coerceAtLeast(dp(160))
        if (shownFor != pkg to feature) {
            hide()
            val v = build(pkg, app, feature)
            val p = WindowManager.LayoutParams(
                WindowManager.LayoutParams.MATCH_PARENT, height,
                WindowManager.LayoutParams.TYPE_ACCESSIBILITY_OVERLAY,
                WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE or
                    WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN or
                    WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS,
                PixelFormat.TRANSLUCENT,
            ).apply {
                gravity = Gravity.TOP or Gravity.START
                y = top
                if (Build.VERSION.SDK_INT >= 28) {
                    layoutInDisplayCutoutMode = WindowManager.LayoutParams.LAYOUT_IN_DISPLAY_CUTOUT_MODE_SHORT_EDGES
                }
            }
            runCatching { wm.addView(v, p) }.onSuccess {
                view = v; params = p; shownFor = pkg to feature
                // Opaque at once: a fade would let the feed (and autoplay) show through for a moment.
            }
        } else {
            val p = params ?: return
            if (p.y != top || p.height != height) {
                p.y = top; p.height = height
                runCatching { wm.updateViewLayout(view, p) }
            }
        }
    }

    fun hide() {
        view?.let { runCatching { wm.removeViewImmediate(it) } }
        view = null; params = null; shownFor = null
    }

    private fun build(pkg: String, app: TargetApp, feature: Feature): View {
        val ctx = service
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

        column.addView(text(ctx, ctx.getString(R.string.cover_title, ctx.getString(feature.title)), fg, 20f, bold = true))
        column.addView(
            text(ctx, ctx.getString(R.string.cover_body), muted, 14f).apply {
                setLineSpacing(0f, 1.25f)
                maxWidth = dp(300)
            },
            LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT)
                .apply { topMargin = dp(6); bottomMargin = dp(24) },
        )

        feature.shortcuts.forEachIndexed { i, s ->
            column.addView(
                pill(ctx, ctx.getString(s.title, app.name), filled = i == 0, brand = brand, fg = fg) { onShortcut(pkg, app, s) },
                LinearLayout.LayoutParams(dp(260), dp(48)).apply { topMargin = if (i == 0) 0 else dp(10) },
            )
        }
        column.addView(
            text(ctx, ctx.getString(R.string.cover_leave, app.name), muted, 14f, bold = true).apply {
                setPadding(dp(16), dp(12), dp(16), dp(12))
                setOnClickListener { onLeave() }
            },
            LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT)
                .apply { topMargin = dp(10) },
        )

        return FrameLayout(ctx).apply {
            setBackgroundColor(bg)
            isClickable = true // swallow touches so the feed underneath can't be scrolled
            addView(column, FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.WRAP_CONTENT, FrameLayout.LayoutParams.WRAP_CONTENT, Gravity.CENTER,
            ))
        }
    }

    private fun text(ctx: Context, s: String, color: Int, sp: Float, bold: Boolean = false) = TextView(ctx).apply {
        text = s
        setTextColor(color)
        setTextSize(TypedValue.COMPLEX_UNIT_SP, sp)
        gravity = Gravity.CENTER
        if (bold) typeface = Typeface.create("sans-serif-medium", Typeface.NORMAL)
    }

    private fun pill(ctx: Context, s: String, filled: Boolean, brand: Int, fg: Int, onClick: () -> Unit) = TextView(ctx).apply {
        text = s
        gravity = Gravity.CENTER
        maxLines = 1
        ellipsize = android.text.TextUtils.TruncateAt.END
        setPadding(dp(16), 0, dp(16), 0)
        setTextSize(TypedValue.COMPLEX_UNIT_SP, 15f)
        typeface = Typeface.create("sans-serif-medium", Typeface.NORMAL)
        setTextColor(if (filled) 0xFFFFFFFF.toInt() else fg)
        background = GradientDrawable().apply {
            cornerRadius = dp(24).toFloat()
            if (filled) setColor(brand) else { setColor(0); setStroke(dp(1), brand and 0x00FFFFFF or 0x66000000) }
        }
        isClickable = true
        setOnClickListener { onClick() }
    }

    private fun dp(v: Int) = (v * service.resources.displayMetrics.density).toInt()
}
