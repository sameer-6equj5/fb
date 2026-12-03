package com.feedblock

/** The few fields of an on-screen view that the matcher needs. Kept plain so it's unit-testable. */
data class UiNode(
    val viewId: String? = null,
    val text: CharSequence? = null,
    val desc: CharSequence? = null,
    val selected: Boolean = false,
    val visible: Boolean = true,
    /** Top and bottom edges in screen pixels. */
    val top: Int = 0,
    val bottom: Int = 0,
)

/**
 * [tabTop]/[tabBottom] are the edges of the matched tab (null for a view-id match), so a
 * cover can sit between the app's toolbar and its tab bar and leave both usable.
 */
data class Match(val app: TargetApp, val feature: Feature, val tabTop: Int? = null, val tabBottom: Int? = null, val viaViewer: Boolean = false) {
    /** What to do: a viewer hit may use the feature's [Feature.viewerAction] (e.g. Back instead of a cover). */
    val action: Action get() = if (viaViewer) feature.viewerAction ?: feature.action else feature.action
}

/**
 * How the current phone language names the English labels used in [Rules], read from the
 * target app's own translations (see LabelTranslator). Empty means English only.
 */
data class Labels(
    val aliases: Map<String, Set<String>> = emptyMap(),
    /**
     * True when every exemption label (e.g. "Back") is understood in the phone's language, or
     * the phone is in English. Until then a cover may only appear through English labels:
     * otherwise a translated tab could match while its "Back" exemption can't, and the cover
     * would land on a post or on search results.
     */
    val exemptionsReady: Boolean = true,
) {
    fun of(english: String): List<String> = listOf(english) + aliases[english].orEmpty()
    fun localizedOnly(english: String): Set<String> = aliases[english].orEmpty()

    companion object {
        val ENGLISH = Labels()
    }
}

object FeedMatcher {

    /** Bottom-bar tabs sit in the lowest quarter of the screen; tabs on channel or profile pages don't. */
    private const val BOTTOM_BAR_START = 0.75f

    /**
     * Decides whether the current screen of [pkg] is a feed the user wants blocked.
     *
     * [nodes] is lazy and consumed only as far as needed: a whole-app block never walks the
     * screen, and a feature without exemptions stops at its first hit. Features with
     * exemptions need the whole (capped) screen, since the exempting marker may come later.
     *
     * [screenHeight] of 0 means unknown, which accepts a selected tab anywhere.
     */
    fun match(
        pkg: String?,
        nodes: () -> Sequence<UiNode>,
        isOn: (TargetApp, Feature) -> Boolean,
        screenHeight: Int = 0,
        labels: Labels = Labels.ENGLISH,
        apps: List<TargetApp> = Rules.apps,
    ): Match? {
        if (pkg == null) return null
        val app = apps.firstOrNull { pkg in it.packages } ?: return null
        val active = app.features.filter { isOn(app, it) }
        if (active.isEmpty()) return null

        active.firstOrNull { it.wholeApp }?.let { return Match(app, it) }

        // Worked out once per screen, not once per view: a screen can have 1,500 views.
        val markers = active.flatMap { f -> f.exemptions.flatMap { it.allOf + it.noneOf } }.toSet()
        val idMarkers = markers.filterNot(::looksLikeLabel)
        val labelMarkers = markers.filter(::looksLikeLabel).associateWith { m -> labels.of(m).mapTo(HashSet()) { it.lowercase() } }
        val localTabs = active.associateWith { f -> f.bottomTabs.flatMap { labels.localizedOnly(it) } }
        val seen = HashSet<String>()
        val hits = LinkedHashMap<Feature, Match>()

        for (node in nodes()) {
            if (!node.visible) continue
            val id = node.viewId?.substringAfter(":id/")
            val desc = node.desc?.toString()
            val text = node.text?.toString()
            for (feature in active) {
                if (feature in hits) continue
                val hit = hit(feature, node, id, desc, text, screenHeight, labels, localTabs.getValue(feature)) ?: continue
                val m = if (hit == Hit.TAB) Match(app, feature, node.top, node.bottom) else Match(app, feature, viaViewer = true)
                if (feature.exemptions.isEmpty()) return m
                hits[feature] = m
            }
            if (seen.size < markers.size) {
                if (id != null) for (m in idMarkers) if (m !in seen && id.contains(m, ignoreCase = true)) seen += m
                if (desc != null || text != null) {
                    val d = desc?.lowercase()
                    val t = text?.lowercase()
                    for ((m, names) in labelMarkers) if (m !in seen && (d in names || t in names)) seen += m
                }
            }
        }

        return active.firstNotNullOfOrNull { f ->
            hits[f]?.takeIf { f.exemptions.none { e -> e.allOf.all { it in seen } && e.noneOf.none { it in seen } } }
        }
    }

    private enum class Hit { VIEW, TAB }

    /** How [node] shows [feature]: by a viewer id, by a selected tab, or not at all (null). */
    private fun hit(
        feature: Feature, node: UiNode, id: String?, desc: String?, text: String?,
        screenHeight: Int, labels: Labels, localTabs: List<String>,
    ): Hit? {
        if (id != null && feature.viewIds.any { id.contains(it, ignoreCase = true) }) return Hit.VIEW
        if (!node.selected) return null // only a handful of views are selected, so the rest is rare

        // A cover reached any way other than an English label needs working exemptions.
        val beyondEnglish = feature.action != Action.COVER || labels.exemptionsReady

        val texts = listOfNotNull(desc, text)
        val inBottomBar = screenHeight <= 0 || node.top >= screenHeight * BOTTOM_BAR_START
        if (inBottomBar) {
            if (texts.any { t -> feature.bottomTabs.any { isTabLabel(t, it) } }) return Hit.TAB
            if (beyondEnglish) {
                if (id != null && feature.bottomTabIds.any { id.contains(it, ignoreCase = true) }) return Hit.TAB
                if (texts.any { t -> localTabs.any { isTabLabel(t, it) } }) return Hit.TAB
            }
        }
        // Facebook's "tab N of M" is an English sentence; localized variants aren't supported yet.
        if (texts.any { t -> feature.numberedTabs.any { isNumberedTab(t, it) } }) return Hit.TAB
        return null
    }

    /**
     * A view-id marker (lower_snake_case) matches ids only; a label marker ("Back") matches
     * labels only. Otherwise "Back" would match ids like "playback" or "background".
     */
    internal fun isMarker(marker: String, node: UiNode, labels: Labels = Labels.ENGLISH): Boolean {
        if (!looksLikeLabel(marker)) {
            val id = node.viewId?.substringAfter(":id/") ?: return false
            return id.contains(marker, ignoreCase = true)
        }
        val desc = node.desc?.toString()
        val text = node.text?.toString()
        return labels.of(marker).any { desc.equals(it, ignoreCase = true) || text.equals(it, ignoreCase = true) }
    }

    /** "Reels", "Reels, tab 3 of 5" and "Reels tab" all count as the Reels tab; "Reels by Ana" doesn't. */
    internal fun isTabLabel(label: String, tab: String): Boolean {
        val l = label.trim()
        if (l.equals(tab, ignoreCase = true)) return true
        if (!l.startsWith(tab, ignoreCase = true)) return false
        val rest = l.substring(tab.length).trimStart()
        return rest.startsWith(",") || rest.startsWith("tab", ignoreCase = true)
    }

    /** Facebook-style "Video, tab 4 of 6". Profile and Page tabs don't carry the "tab N of M" part. */
    internal fun isNumberedTab(label: String, tab: String): Boolean =
        numberedTabRegex.getOrPut(tab) {
            Regex("""^\s*${Regex.escape(tab)}\s*,\s*tab\s+\d+\s+of\s+\d+""", RegexOption.IGNORE_CASE)
        }.containsMatchIn(label)

    private val numberedTabRegex = java.util.concurrent.ConcurrentHashMap<String, Regex>()

    /**
     * Pure part of the translation step: given (english, localized) string pairs read from an
     * app, returns the extra spellings for each wanted English label.
     */
    fun aliasesFrom(pairs: Sequence<Pair<String, String>>, wanted: Set<String>): Map<String, Set<String>> {
        val byLower = wanted.associateBy { it.lowercase() }
        val out = HashMap<String, MutableSet<String>>()
        for ((en, loc) in pairs) {
            val key = byLower[en.trim().lowercase()] ?: continue
            val l = loc.trim()
            if (l.isNotEmpty() && !l.equals(key, ignoreCase = true)) out.getOrPut(key) { LinkedHashSet() } += l
        }
        return out
    }

    /** Labels (not view ids) a rule set relies on, which therefore need translating. */
    fun labelsUsedBy(app: TargetApp): Set<String> = app.features.flatMap { f ->
        f.bottomTabs + f.shortcuts.flatMap { it.targets } + f.exemptions.flatMap { it.allOf + it.noneOf }.filter(::looksLikeLabel)
    }.toSet()

    /** Exemption labels of [app]'s cover features; all must be translated before localized covers turn on. */
    fun exemptionLabels(app: TargetApp): Set<String> = app.features.filter { it.action == Action.COVER }
        .flatMap { f -> f.exemptions.flatMap { it.allOf + it.noneOf } }.filter(::looksLikeLabel).toSet()

    /** View ids are lower_snake_case; labels have capitals or spaces ("Navigate up", "Back"). */
    private fun looksLikeLabel(marker: String) = marker.any { it.isUpperCase() || it == ' ' }
}
