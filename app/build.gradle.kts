plugins { id("com.android.application"); kotlin("android") }
android {
    namespace = "com.treasurecove.app"
    compileSdk = 36
    defaultConfig {
        applicationId = "com.treasurecove.app"
        minSdk = 26; targetSdk = 36
        versionCode = 5; versionName = "0.5.0-luna"
    }
}
