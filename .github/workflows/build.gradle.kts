plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}
android {
    namespace = "com.visiondz.boost"
    compileSdk = 35
    defaultConfig {
        applicationId = "com.visiondz.boost"
        minSdk = 26
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }
}
