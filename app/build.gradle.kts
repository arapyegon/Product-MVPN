plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
}

android {
    namespace = "com.example.productmvpn"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.productmvpn"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    kotlinOptions {
        jvmTarget = "11"
    }
    buildFeatures {
        compose = true
    }
}

dependencies {
    //supabase
    dependencies {
        // Supabase BOM - sets version for all Supabase modules
        implementation(platform("io.github.jan-tennert.supabase:bom:2.1.0"))

        // Supabase modules without versions
        implementation("io.github.jan-tennert.supabase:gotrue-kt")     // Auth
        implementation("io.github.jan-tennert.supabase:storage-kt")    // Storage
        implementation("io.github.jan-tennert.supabase:postgrest-kt")  // Database
        implementation("io.github.jan-tennert.supabase:core-kt")       // Core

        // Gson for JSON parsing
        implementation("com.google.code.gson:gson:2.10.1")

        // Kotlin coroutines (needed for suspend functions)
        implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.7.3")
        implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.3")
    }

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.ui)
    implementation(libs.androidx.ui.graphics)
    implementation(libs.androidx.ui.tooling.preview)
    implementation(libs.androidx.material3)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.ui.test.junit4)
    debugImplementation(libs.androidx.ui.tooling)
    debugImplementation(libs.androidx.ui.test.manifest)

    //navigation
    implementation("androidx.navigation:navigation-ui:2.9.3")
    implementation("androidx.navigation:navigation-compose:2.9.3")
}