plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("org.jetbrains.kotlin.plugin.compose")
}

android {
    namespace = "ma.projet.soapclient"
    compileSdk = 35

    defaultConfig {
        applicationId = "ma.projet.soapclient"
        minSdk = 23
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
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

    implementation("androidx.navigation:navigation-runtime-ktx:2.7.3")
    implementation("com.google.android.material:material:1.4.0")
    implementation("com.github.simpligility:ksoap2-android:3.6.4") {
        exclude(group = "net.sourceforge.kxml", module = "kxml")
        exclude(group = "net.sourceforge.kobjects", module = "kobjects-j2me")
        exclude(group = "net.sourceforge.me4se", module = "me4se")
    }

    implementation("androidx.core:core-ktx:1.12.0")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.6.2")
    implementation("androidx.activity:activity-compose:1.8.2")
    implementation(platform("androidx.compose:compose-bom:2023.10.01"))
    implementation("androidx.compose.ui:ui") {
        exclude(group = "androidx.navigationevent", module = "navigationevent-android")
    }
    implementation("androidx.compose.ui:ui-graphics") {
        exclude(group = "androidx.navigationevent", module = "navigationevent-android")
    }
    implementation("androidx.compose.ui:ui-tooling-preview") {
        exclude(group = "androidx.navigationevent", module = "navigationevent-android")
    }
    implementation("androidx.compose.material3:material3") {
        exclude(group = "androidx.navigationevent", module = "navigationevent-android")
    }
    testImplementation("junit:junit:4.13.2")
    androidTestImplementation("androidx.test.ext:junit:1.3.0")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.7.0")
    androidTestImplementation(platform("androidx.compose:compose-bom:2023.10.01"))
    androidTestImplementation("androidx.compose.ui:ui-test-junit4") {
        exclude(group = "androidx.navigationevent", module = "navigationevent-android")
    }
    debugImplementation("androidx.compose.ui:ui-tooling") {
        exclude(group = "androidx.navigationevent", module = "navigationevent-android")
    }
    debugImplementation("androidx.compose.ui:ui-test-manifest") {
        exclude(group = "androidx.navigationevent", module = "navigationevent-android")
    }
}
