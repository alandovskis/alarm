plugins {
  id("com.android.application")
  id("org.jetbrains.kotlin.android")
  alias(libs.plugins.compose.compiler)
}

android {
  compileOptions {
    sourceCompatibility = JavaVersion.VERSION_21 // Or your desired Java version
    targetCompatibility = JavaVersion.VERSION_21 // Or your desired Java version
  }

  kotlinOptions {
    jvmTarget = "21" // Or your desired Java version, matching compileOptions
  }

  namespace = "com.example.alarmapp"
  compileSdk = 34

  defaultConfig {
    applicationId = "com.example.alarmapp"
    minSdk = 24
    targetSdk = 34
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
    /*debug {
      // Enable test-only UI hooks
      buildConfigField("boolean", "TEST_HOOKS", "true")
    }*/
  }

  buildFeatures {
    compose = true
  }
  composeOptions {
    kotlinCompilerExtensionVersion = "1.5.14"
  }
  packaging {
    resources.excludes += "/META-INF/{AL2.0,LGPL2.1}"
  }
  testOptions {
    animationsDisabled = true
  }
}

dependencies {
  val composeBom = platform("androidx.compose:compose-bom:2024.06.00")
  implementation(composeBom)
  androidTestImplementation(composeBom)

  implementation("androidx.core:core-ktx:1.13.1")
  implementation("androidx.activity:activity-compose:1.9.2")
  implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.8.4")
  implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.8.4")
  implementation("androidx.compose.ui:ui")
  implementation("androidx.compose.material3:material3")
  implementation("androidx.compose.ui:ui-tooling-preview")

  debugImplementation("androidx.compose.ui:ui-tooling")

  // Testing
  testImplementation("junit:junit:4.13.2")
  testImplementation("com.google.truth:truth:1.4.4")

  androidTestImplementation("androidx.test.ext:junit:1.2.1")
  androidTestImplementation("androidx.test.espresso:espresso-core:3.6.1")
  androidTestImplementation("androidx.compose.ui:ui-test-junit4")
  androidTestImplementation("com.google.truth:truth:1.4.4")
  debugImplementation("androidx.compose.ui:ui-test-manifest")

  // (Optional) screenshots on failure (uses androidx.test.runner.screenshot API)
  androidTestImplementation("androidx.test:runner:1.6.2")
}

