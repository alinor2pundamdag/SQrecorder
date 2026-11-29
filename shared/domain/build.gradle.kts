plugins {
    kotlin("multiplatform")
    kotlin("plugin.serialization")
    id("com.android.kotlin.multiplatform.library")
}

kotlin {
    // The named JVM target exposes desktopMain/desktopTest source sets.
    jvm("desktop")
    iosArm64()
    iosSimulatorArm64()
    macosArm64()
    watchosDeviceArm64()
    watchosSimulatorArm64()
    mingwX64()
    linuxX64()
    android {
        // The Android-KMP plugin disables host tests unless explicitly enabled.
        withHostTest {}
        namespace = "com.alinor.sqrecorder.domain"
        compileSdk = 36
        minSdk = 23
    }
    sourceSets {
        commonMain {
            dependencies {
                implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.10.2")
                implementation("org.jetbrains.kotlinx:kotlinx-datetime:0.7.1")
                implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.13.0")
            }
        }
        commonTest {
            dependencies {
                implementation(kotlin("test"))
                implementation("org.jetbrains.kotlinx:kotlinx-coroutines-test:1.10.2")
            }
        }
    }
}
