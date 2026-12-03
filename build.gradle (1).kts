plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}
android {
    namespace = "uz.nur.assistant"
    compileSdk = 35

    // Java va Kotlin kompilyatsiyasini bir xil JVM 17 versiyasiga moslaymiz.
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = "17"
    }
    defaultConfig {
        applicationId = "uz.nur.assistant"
        minSdk = 26
        targetSdk = 32
        versionCode = 2
        versionName = "0.2"
    }
}
