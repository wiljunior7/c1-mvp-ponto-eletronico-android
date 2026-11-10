plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.spotless)
    alias(libs.plugins.ksp)
}

android {
    namespace = "br.com.irede.pontoeletronico"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "br.com.irede.pontoeletronico"
        minSdk = 24
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"

        // Endereco da API Java. 10.0.2.2 e o "localhost" do computador visto pelo emulador;
        // 8080 e a porta padrao do Spring Boot. Para a EC2, troque pelo endereco do servidor.
        buildConfigField("String", "API_BASE_URL", "\"http://10.0.2.2:8080/\"")
    }

    buildTypes {
        release {
            optimization {
                enable = false
            }
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
        // Permite usar a API java.time (LocalDate/LocalTime/LocalDateTime) mantendo o minSdk 24.
        isCoreLibraryDesugaringEnabled = true
    }
    buildFeatures {
        compose = true
        buildConfig = true // gera BuildConfig.API_BASE_URL
    }
}

dependencies {
    coreLibraryDesugaring(libs.desugar.jdk.libs) // suporte a java.time no minSdk 24
    implementation(libs.androidx.room.runtime) // Room: persistencia local (inclui suporte a coroutines/Flow desde 2.7)
    ksp(libs.androidx.room.compiler) // gerador de codigo do Room (KSP)
    implementation(libs.androidx.datastore.preferences) // DataStore: sessao
    implementation(libs.retrofit) // cliente HTTP da API Java
    implementation(libs.retrofit.converter.gson) // JSON <-> DTOs
    implementation(libs.okhttp) // interceptor do token (Authorization: Bearer)
    implementation("androidx.compose.material:material-icons-extended") // dependencia dos icones
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.navigation.compose)
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.navigation.compose)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.lifecycle.viewmodel.compose)
    testImplementation(libs.junit)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
    debugImplementation(libs.androidx.compose.ui.tooling)
}

spotless {
    kotlin {
        target("**/*.kt")
        targetExclude("**/build/**/*.kt")
        ktlint(libs.versions.ktlint.get())
            .editorConfigOverride(
                // Composables usam PascalCase de proposito; a regra padrao brigaria com isso.
                mapOf("ktlint_standard_function-naming" to "disabled"),
            )
        trimTrailingWhitespace()
        endWithNewline()
    }
    kotlinGradle {
        target("*.gradle.kts")
        ktlint(libs.versions.ktlint.get())
    }
}
