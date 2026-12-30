plugins { id("com.android.application"); kotlin("android") }
android {
    namespace = "com.treasurecove.app"
    compileSdk = 36
    defaultConfig {
        applicationId = "com.treasurecove.app"
        minSdk = 26; targetSdk = 36
        versionCode = 14; versionName = "0.14.0-luna"
    }
}
