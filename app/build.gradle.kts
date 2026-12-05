plugins { id("com.android.application") }

android {
    namespace = "com.mods.eventcompanion"
    compileSdk = 35
    defaultConfig {
        applicationId = "com.mods.eventcompanion"
        minSdk = 29
        targetSdk = 32
        versionCode = 1
        versionName = "1.0"
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}
