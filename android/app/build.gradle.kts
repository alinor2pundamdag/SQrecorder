import org.gradle.testing.jacoco.tasks.JacocoReport
import org.gradle.testing.jacoco.plugins.JacocoTaskExtension
import org.gradle.api.tasks.testing.Test

plugins {\n id("com.android.application")\n id("jacoco")\n}\n\njacoco {\n toolVersion = "0.8.11"\n}\n\ntasks.withType<Test>().configureEach {\n extensions.configure<JacocoTaskExtension> {\n  isEnabled = true\n }\n}\n\ntasks.register<JacocoReport>("testDebugUnitTestCoverage") {\n dependsOn(tasks.named("testDebugUnitTest"))\n reports {\n  xml.required.set(true)\n  html.required.set(true)\n }\n val debugKotlinClasses = fileTree("$buildDir/tmp/kotlin-classes/debug") {\n  exclude("**/R.class", "**/R$*.class", "**/BuildConfig.*", "**/Manifest*.*")\n }\n val debugJavaClasses = fileTree("$buildDir/intermediates/javac/debug/compileDebugJavaWithJavac/classes") {\n  exclude("**/R.class", "**/R$*.class", "**/BuildConfig.*", "**/Manifest*.*")\n }\n classDirectories.setFrom(files(debugKotlinClasses, debugJavaClasses))\n sourceDirectories.setFrom(files("src/main/java", "src/main/kotlin"))\n executionData.setFrom(fileTree(buildDir) {\n  include("jacoco/testDebugUnitTest.exec", "outputs/unit_test_code_coverage/debugUnitTest/testDebugUnitTest.exec")\n })\n}\n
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
