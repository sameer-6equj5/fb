plugins {
    id("com.android.application") version "8.12.3" apply false
    id("org.jetbrains.kotlin.android") version "2.0.20" apply false
    id("org.jetbrains.kotlin.plugin.compose") version "2.0.20" apply false
}

// Build output goes outside the project when Q_OUT is set (see build.sh), keeping this folder clean.
System.getenv("Q_OUT")?.let { out -> allprojects { layout.buildDirectory.set(file("$out/${project.name}")) } }
