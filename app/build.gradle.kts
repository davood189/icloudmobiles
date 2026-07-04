plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.ksp)
}

android {

    namespace = "com.davoos.icloudmobiles"

    compileSdk = 36

    defaultConfig {

        applicationId = "com.davoos.icloudmobiles"

        minSdk = 24

        targetSdk = 36

        versionCode = 1

        versionName = "1.0"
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

    implementation(libs.androidx.core.ktx)

    implementation(libs.androidx.lifecycle.runtime.ktx)

    implementation(libs.androidx.activity.compose)

    implementation(platform(libs.androidx.compose.bom))

    implementation(libs.androidx.compose.ui)

    implementation(libs.androidx.compose.ui.graphics)

    implementation(libs.androidx.compose.ui.tooling.preview)

    implementation(libs.androidx.compose.material3)

    // MATERIAL ICONS

    implementation(
        "androidx.compose.material:material-icons-extended"
    )

    debugImplementation(
        libs.androidx.compose.ui.tooling
    )

    // ROOM DATABASE

    implementation(
        "androidx.room:room-runtime:2.6.1"
    )

    implementation(
        "androidx.room:room-ktx:2.6.1"
    )

    ksp(
        "androidx.room:room-compiler:2.6.1"
    )

    // COIL IMAGE LOADING

    implementation(
        "io.coil-kt:coil-compose:2.6.0"
    )

    // -----------------------------
    // CAMERAX
    // -----------------------------

    val cameraxVersion = "1.4.2"

    implementation(
        "androidx.camera:camera-camera2:$cameraxVersion"
    )

    implementation(
        "androidx.camera:camera-lifecycle:$cameraxVersion"
    )

    implementation(
        "androidx.camera:camera-view:$cameraxVersion"
    )

    implementation(
        "androidx.camera:camera-core:$cameraxVersion"
    )

    implementation(
        "androidx.camera:camera-extensions:$cameraxVersion"
    )

    // -----------------------------
    // GOOGLE ML KIT BARCODE SCANNER
    // -----------------------------

    implementation(
        "com.google.mlkit:barcode-scanning:17.3.0"
    )
}