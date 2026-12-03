# FeedBlock

Two Android apps built from one codebase (Kotlin and Jetpack Compose, no server, no account):

| App | Package | Engine | What it blocks |
|---|---|---|---|
| **FeedBlock** (`full` flavor) | `com.feedblock` | Accessibility service (`BlockerService`) | Feeds inside apps (YouTube Shorts and Home, Instagram Reels and Explore, TikTok, Facebook, Snapchat Spotlight, Netflix, Indian short-video apps…) and whole apps |
| **FeedBlock Lite** (`lite` flavor) | `com.feedblock.lite` | Usage access + overlay (`GuardService`, foreground service of type `specialUse`) | Whole apps only. Exists because some bank and UPI apps refuse to open while an accessibility app is on |

Idea: "search, don't scroll". You can still search and watch what you looked for; you never get pushed a suggested feed. Many users are Indian government-job aspirants, so study surfaces (YouTube search and lectures, Telegram, edtech apps) must never break.

## Build

```bash
./build.sh testFullDebugUnitTest testLiteDebugUnitTest assembleRelease -PtesterUnlock=true
```

- Output: `min-hash.parquet` (FeedBlock) and `max-hash.parquet` (Lite). These are APKs: rename to `.apk` to install.
- The owner wants **no "android", "apk" or app name in top-level file or folder names**. Keep the neutral output names.
- `build.sh` expects a toolchain folder `T=/fsx/shamiul.sheikh/q7lx2` with `j` (JDK 17), `j21` (JDK 21, needed by Robolectric for SDK 36 tests), `s` (Android SDK: platform 36, build-tools 36.0.0), `g` (Gradle home), `u` (holds `debug.keystore`), `h` (fake HOME), `o` (build output). On a new machine, recreate it or edit `T` and `local.properties` (`sdk.dir`).
- **Signing:** builds are signed with `q7lx2/u/debug.keystore` (SHA-256 starts `9ba355b7`). Keep that key, or new builds won't install over the owner's phone copy. Play uploads will use Play App Signing with a separate upload key.
- Toolchain: AGP 8.12.3, Gradle 8.13, Kotlin 2.0.20, compileSdk/targetSdk 36, minSdk 26, Robolectric 4.16.1. Current version: versionCode 4 / 1.3.
- No emulator was available, so engines are tested in Robolectric only. Real-phone checks are still needed (see Status).
- Screenshots without a phone: add `--tests '*ScreenshotTest*' -Pshots=<dir>` to render the real screens (light, dark, Hindi, Arabic, small phone, block page) to PNG.

### Gradle properties (per app; Lite uses the same names with a `Lite` suffix)

- `playLicenseKey` / `playLicenseKeyLite`: the Play licence key for verifying purchases.
- `admobAppId`, `admobBannerId` (+ `…Lite`): the default is Google's test IDs.
- `-PtesterUnlock=true` unlocks Premium for testing. **Never use it for a Play upload.**
- `-PliteOnPlay=true` shows FeedBlock's "Bank or UPI app won't open?" link to Lite's Play page. Turn it on only once Lite is live.

## Code map (`app/src/`)

- `main/`: shared code. `full/`: BlockerService, accessibility config, capture FileProvider, app name. `lite/`: GuardService manifest entries, boot receiver, teal icon, app name.
- Engine flag: `BuildConfig.ACCESSIBILITY`, exposed as `Guard.accessibilityApp`. Code gated on the BuildConfig constant lets R8 strip the other engine. Check `outputs/mapping/<variant>/mapping.txt` when changing this.
- `Rules.kt` (which apps and feeds), `FeedMatcher.kt` (screen to rule match, pure and unit-tested), `BlockerService.kt` (Accessibility), `Guard.kt` + `GuardService.kt` + `GuardUi.kt` (Lite engine and setup), `BlockScreen.kt` (the shared "X is blocked" page), `MainActivity.kt` (home screen), `PremiumUi.kt` / `Billing.kt` / `PurchaseVerifier.kt`, `Zen.kt` (Monk mode, keys use the `zen_` prefix), `Stats.kt` / `StatsUi.kt`, `Schedule.kt` (exam mode), `KeepAlive.kt` (battery-saver help), `Ads.kt`.
- Tests: `app/src/test/`. Run both flavors (`testFullDebugUnitTest`, `testLiteDebugUnitTest`).

## Product decisions (from the owner; keep them)

- No signup, no OTP, no account. Privacy first: nothing leaves the phone. Stats are local only; `allowBackup=false`.
- UI: minimal, smooth on a 6 GB phone, intuitive. **No hint or tips sections.** Help is a button that takes you to the right setting, not text.
- Language follows the phone or per-app language setting. There is no in-app language menu.
- Free version: **one** AdMob banner on the app's own screen only. No interstitials, nothing over other apps, maximum rating PG.
- Premium (Play Billing: `premium_monthly`, `premium_yearly`, `premium_lifetime`) adds strict mode, exam mode, Monk mode and no ads. It is bought separately in each app.
- **Strict mode only adds friction inside the app. It never blocks Android Settings or uninstalling** (Play policy).
- Each app has exactly one engine. The two apps don't hand over to each other.
- Telemetry: none for now. Later, opt-in only.
- The premium "only calls and SMS" mode is called **Monk mode**.
- A VPN / "offline study" idea is meant to be a **separate** app, not part of FeedBlock.

## Translations (78 locales, machine-translated)

- Files: `strings`, `strings_premium`, `strings_extra`, `strings_zen`, `strings_stats`, `strings_apps`, `strings_guard`, `strings_setup`, `strings_ux`, `strings_lite` in `values-xx/`.
- Brand names (FeedBlock, YouTube…) are never translated.
- **Owner's rule:** keep a translation if it's good enough. Remove it (fall back to English) if it's badly wrong **or the translator wasn't sure**.
- Because of that rule, `lite_tagline`, `lite_setup_title` and `lite_blocked_today` are intentionally missing in 15 locales: brx doi hne mni sat tcy trp ks sa raj mai bho kok yo ha. The "missing" report from `check_translations.py strings_lite.xml` for those is expected.
- Lite-only copies of lines that name the app (`lite_keepalive_title`, `lite_stats_on_hidden`, `lite_strict_confirm_body`) were derived from each locale's existing translation.
- Checks:
  - `python3 tools/check_translations.py <file>.xml`: same keys and placeholders as English.
  - `python3 tools/check_scripts.py app/src/main/res`: wrong script, leftover English, broken text.

## Status (2026-12-03)

- Both apps build and all tests pass.
- Real-phone checks still needed:
  - FeedBlock: YouTube Home cover fix (Instagram was confirmed working).
  - Lite: never run on a phone. Test setup and auto-return after each permission, blocking speed, bank and UPI apps alongside it, survival after a restart and under Xiaomi, Oppo, Vivo and Realme battery savers, and the overlay on Android 16.
- Play launch to-do:
  - Two listings, each with its own licence key and AdMob IDs.
  - Declarations: the Accessibility declaration for FeedBlock, and the foreground service `specialUse` and Usage access declarations for Lite.
  - A privacy policy URL for each app.
  - Store builds without tester unlock, as an AAB (`bundleRelease`).
  - Then turn on `liteOnPlay`.
- Play Protect may block sideloaded accessibility apps in India. The owner installs with Play Protect off.
- Feed rules break when Instagram or YouTube change their screens. Expect ongoing rule fixes.
- Research reports (market, time-wasting apps by region) are in `reports/`, with sources in `research_notes/`.
