import org.gradle.testing.jacoco.tasks.JacocoReport
import org.gradle.testing.jacoco.plugins.JacocoTaskExtension
import org.gradle.api.tasks.testing.Test

import org.gradle.testing.jacoco.tasks.JacocoReport
import org.gradle.testing.jacoco.plugins {
 id("com.android.application")
 id("jacoco")
}

jacoco {
 toolVersion = "0.8.11"
}

tasks.withType<Test>().configureEach {
 extensions.configure<JacocoTaskExtension> {
  isEnabled = true
 }
}

tasks.register<JacocoReport>("testDebugUnitTestCoverage") {
 dependsOn(tasks.named("testDebugUnitTest"))
 reports {
  xml.required.set(true)
  html.required.set(true)
 }
 val debugKotlinClasses = fileTree("$buildDir/tmp/kotlin-classes/debug") {
  exclude("**/R.class", "**/R\$*.class", "**/BuildConfig.*", "**/Manifest*.*")
 }
 val debugJavaClasses = fileTree("$buildDir/intermediates/javac/debug/compileDebugJavaWithJavac/classes") {
  exclude("**/R.class", "**/R\$*.class", "**/BuildConfig.*", "**/Manifest*.*")
 }
 classDirectories.setFrom(files(debugKotlinClasses, debugJavaClasses))
 sourceDirectories.setFrom(files("src/main/java", "src/main/kotlin"))
 executionData.setFrom(fileTree(buildDir) {
  include("jacoco/testDebugUnitTest.exec", "outputs/unit_test_code_coverage/debugUnitTest/testDebugUnitTest.exec")
 })
}

android {
 namespace = "com.alinor.sqrecorder"
 compileSdk = 36
 defaultConfig {
  applicationId = "com.alinor.sqrecorder"
  minSdk = 23
  targetSdk = 36
  versionCode = 1
  versionName = "0.1.0"
 }
 compileOptions {
  sourceCompatibility = JavaVersion.VERSION_17
  targetCompatibility = JavaVersion.VERSION_17
 }
 splits {
  abi {
   isEnable = true
   reset()
   include("arm64-v8a", "x86_64")
   isUniversalApk = false
  }
 }
}
dependencies {
 implementation(project(":shared:domain"))
 implementation(project(":shared:capability-system"))
 implementation(project(":shared:vault-keystore-android"))
 implementation("androidx.fragment:fragment-ktx:1.8.6")
 implementation("androidx.datastore:datastore-preferences:1.1.7")
 implementation("androidx.recyclerview:recyclerview:1.4.0")
 implementation("androidx.lifecycle:lifecycle-livedata-ktx:2.9.4")
 implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:2.9.4")
 implementation("androidx.media3:media3-exoplayer:1.8.0")
 implementation("com.google.android.material:material:1.13.0")
 testImplementation("junit:junit:4.13.2")
}
