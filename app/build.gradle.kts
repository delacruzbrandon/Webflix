import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.google.devtools.ksp)
}

android {
    namespace = "com.dcbrh.webflix"
    compileSdk {
        version = release(36)
    }

    defaultConfig {
        applicationId = "com.dcbrh.webflix"
        minSdk = 25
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
    kotlin {
        compilerOptions {
            jvmTarget.set(JvmTarget.JVM_11)
        }
//    kotlinOptions {
//        jvmTarget = "11"
//    }
    }
    buildFeatures {
        compose = true
    }
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.material3)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    debugImplementation(libs.androidx.compose.ui.tooling)
    debugImplementation(libs.androidx.compose.ui.test.manifest)

    // 3rd Parties
    // Network/HTTP Calls
    implementation(libs.com.squareup.retrofit2)
    implementation(libs.com.squareup.converter)
    implementation(libs.com.google.gson)
    implementation(libs.io.coil.compose)
    implementation(libs.io.coil.network)

    // Dependency Injection
    implementation(libs.io.koin.android)
    implementation(libs.io.koin.compose)
    implementation(libs.io.koin.viewmodel)
    implementation(libs.io.koin.viewmodel.navigation)
    implementation(libs.io.koin.androidx.compose)
    implementation(libs.io.koin.annotations)
    ksp(libs.io.koin.ksp.compiler)

    testImplementation(libs.junit)
    testImplementation(libs.org.mockito.kotlin)
    testImplementation(libs.app.cash.turbine)
}