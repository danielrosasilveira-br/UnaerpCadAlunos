plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.example.unaerpcadalunos"
    compileSdk = 37 // Atualizado para atender à exigência das dependências do AndroidX

    defaultConfig {
        applicationId = "com.example.unaerpcadalunos"
        minSdk = 24
        targetSdk = 37 // Atualizado para alinhar com o compileSdk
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
}

dependencies {
    implementation(libs.androidx.activity.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.androidx.constraintlayout)
    implementation(libs.androidx.core.ktx)
    implementation(libs.material)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)

    // Retrofit para chamadas HTTP
    implementation("com.squareup.retrofit2:retrofit:2.9.0")
    implementation("com.squareup.retrofit2:converter-gson:2.9.0")

    // Coroutines para operações assíncronas (buscar CEP sem travar a tela)
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.3")
}