plugins { id("com.android.application") }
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
