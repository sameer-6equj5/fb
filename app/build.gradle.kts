plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("org.jetbrains.kotlin.plugin.compose")
}

android {
    namespace = "com.feedblock"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.feedblock"
        minSdk = 26
        targetSdk = 36
        versionCode = 4
        versionName = "1.3"

        // Tester builds (./gradlew -PtesterUnlock=true) can switch Premium on without paying.
        // Never pass this flag for a Google Play upload.
        buildConfigField("boolean", "TESTER_UNLOCK", ((project.findProperty("testerUnlock") as String?) ?: "false"))
    }

    // Two apps from one codebase, each with exactly one blocking engine:
    //  - full: "FeedBlock", Accessibility. Hides feeds inside apps (Reels, Shorts, Home) and closes whole apps.
    //  - lite: "FeedBlock Lite", Usage access + overlay, no Accessibility. Closes whole apps only;
    //    for people whose bank or UPI apps refuse to open while an accessibility app is on.
    // Each is its own Play app: its own license key, AdMob ids, purchases and listing.
    // Per-app settings in gradle.properties: playLicenseKey / admobAppId / admobBannerId for
    // FeedBlock, and the same names ending in "Lite" for FeedBlock Lite.
    flavorDimensions += "engine"
    productFlavors {
        create("full") { dimension = "engine" }
        create("lite") {
            dimension = "engine"
            // Permanent once uploaded to Play (the display name can change, this can't).
            applicationIdSuffix = ".lite"
        }
    }
    productFlavors.all {
        val lite = name == "lite"
        val suffix = if (lite) "Lite" else ""
        fun prop(key: String): String? = (project.findProperty(key + suffix) as String?)?.trim()?.takeIf { it.isNotEmpty() }
        buildConfigField("boolean", "ACCESSIBILITY", (!lite).toString())
        // Google's public AdMob TEST ids. Replace with your own from admob.google.com before
        // publishing (real ids shown in a sideloaded test build can get the AdMob account banned).
        manifestPlaceholders["admobAppId"] = prop("admobAppId") ?: "ca-app-pub-3940256099942544~3347511713"
        buildConfigField("String", "ADMOB_BANNER_ID", "\"" + (prop("admobBannerId") ?: "ca-app-pub-3940256099942544/9214589741") + "\"")
        // Play Console → Monetize → Monetization setup → Licensing: the base64 RSA public key.
        // Public by design (it can only check purchases, not make them). While empty, purchases
        // aren't signature-checked.
        buildConfigField("String", "PLAY_LICENSE_KEY", "\"" + (prop("playLicenseKey") ?: "") + "\"")
        if (prop("playLicenseKey") == null && project.findProperty("testerUnlock") != "true") {
            logger.warn("playLicenseKey$suffix is not set: $name purchases won't be signature-checked. Set it before uploading to Google Play.")
        }
        // FeedBlock links "Bank or UPI app won't open?" to FeedBlock Lite's Play page. Off until
        // Lite is live on Play (pass -PliteOnPlay=true), so the link never leads nowhere.
        buildConfigField("boolean", "LITE_ON_PLAY", ((project.findProperty("liteOnPlay") as String?) ?: "false"))
    }

    buildTypes {
        release {
            // R8 shrinking keeps the app small and Compose smooth.
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"))
            // Signed with the local debug key so it can be sideloaded directly.
            // Use a real keystore before publishing to the Play Store.
            signingConfig = signingConfigs.getByName("debug")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions { jvmTarget = "17" }
    testOptions { unitTests.isIncludeAndroidResources = true }

    buildFeatures {
        compose = true
        buildConfig = true
    }
    // Lists every translated language for Android 13+'s per-app language setting.
    androidResources { generateLocaleConfig = true }
}

dependencies {
    val composeBom = platform("androidx.compose:compose-bom:2024.09.00")
    implementation(composeBom)
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.material3:material3")
    implementation("androidx.compose.material:material-icons-core")
    implementation("androidx.activity:activity-compose:1.9.2")
    implementation("androidx.core:core-ktx:1.13.1")
    implementation("com.android.billingclient:billing-ktx:7.1.1")
    implementation("com.google.android.gms:play-services-ads:23.3.0")
    implementation("com.google.android.ump:user-messaging-platform:3.0.0")

    testImplementation("junit:junit:4.13.2")
    // Runs the real screens on a simulated phone inside unit tests (no device needed).
    testImplementation("org.robolectric:robolectric:4.16.1")
    testImplementation(composeBom)
    testImplementation("androidx.compose.ui:ui-test-junit4")
    debugImplementation("androidx.compose.ui:ui-test-manifest")
}

// Unit tests (Robolectric) keep their downloads and settings in the toolchain folder, not in ~.
tasks.withType<Test>().configureEach {
    // Robolectric needs Java 21 to simulate Android 16 (SDK 36); the build itself stays on Java 17.
    System.getenv("Q_TEST_JAVA")?.let { executable = it }
    // ./gradlew test...UnitTest -Pshots=<folder> renders the screens to PNGs (ScreenshotTest).
    (project.findProperty("shots") as String?)?.let { systemProperty("shots", it); outputs.upToDateWhen { false } }
    System.getenv("Q_HOME")?.let { home ->
        systemProperty("user.home", home)
        environment("HOME", home)
    }
}
