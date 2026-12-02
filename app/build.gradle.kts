plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}
android {
    namespace = "com.akiskontrolu.mobile"
    compileSdk = 35
    defaultConfig {
        applicationId = "com.akiskontrolu.mobile"
        minSdk = 26
        targetSdk = 32
        versionCode = 1
        versionName = "1.0"
    }
}
