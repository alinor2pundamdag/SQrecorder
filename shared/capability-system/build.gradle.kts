plugins {
    kotlin("multiplatform")
    id("com.android.kotlin.multiplatform.library")
}

kotlin {
    jvm()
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
        namespace = "com.alinor.sqrecorder.capability"
        compileSdk = 36
        minSdk = 23
    }
    sourceSets {
        commonMain {
            dependencies {
                implementation(project(":shared:domain"))
                implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.10.2")
            }
        }
        commonTest {
            dependencies {
                implementation(kotlin("test"))
            }
        }
    }
}
