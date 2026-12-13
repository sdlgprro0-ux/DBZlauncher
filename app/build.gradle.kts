plugins { id("com.android.application"); id("org.jetbrains.kotlin.android") }
android {
  namespace = "com.dbz.launcher"
  compileSdk = 34
  defaultConfig {
    applicationId = "com.dbz.launcher"
    minSdk = 26
    targetSdk = 34
    versionCode = 1
    versionName = "1.0"
  }
}
dependencies { implementation("androidx.core:core-ktx:1.13.1") }
