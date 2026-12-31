plugins {
    alias(libs.plugins.android.library)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.vanniktech.maven.publish)
}

val libraryVersion = findProperty("releaseVersion")?.toString()
    ?.takeIf { it.isNotBlank() }
    ?: "1.0.0"

android {
    namespace = "io.github.svijaykoushik.designsystem"
    compileSdk {
        version = release(36) {
            minorApiLevel = 1
        }
    }

    defaultConfig {
        minSdk = 26
        consumerProguardFiles("consumer-rules.pro")
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    buildFeatures {
        compose = true
    }
}

kotlin {
    jvmToolchain(17)
}

dependencies {
    api(platform(libs.androidx.compose.bom))
    api(libs.androidx.compose.ui)
    api(libs.androidx.compose.ui.graphics)
    api(libs.androidx.compose.material3)
    api(libs.androidx.glance.appwidget)

    testImplementation(libs.junit)
}

mavenPublishing {
    publishToMavenCentral(automaticRelease = true)
    val hasSigningKey = findProperty("signingInMemoryKey") != null ||
        findProperty("signing.keyId") != null ||
        !System.getenv("ORG_GRADLE_PROJECT_signingInMemoryKey").isNullOrBlank()
    if (hasSigningKey) {
        signAllPublications()
    }

    coordinates("io.github.svijaykoushik", "even-design-system", libraryVersion)

    pom {
        name.set("Even Design System")
        description.set("Shared Material You design tokens, Compose theme, typography, and Glance widget tokens for Even apps.")
        inceptionYear.set("2026")
        url.set("https://github.com/svijaykoushik/even-design-system")
        licenses {
            license {
                name.set("The Apache License, Version 2.0")
                url.set("https://www.apache.org/licenses/LICENSE-2.0.txt")
                distribution.set("https://www.apache.org/licenses/LICENSE-2.0.txt")
            }
        }
        developers {
            developer {
                id.set("svijaykoushik")
                name.set("Vijay Koushik")
                url.set("https://github.com/svijaykoushik")
            }
        }
        scm {
            url.set("https://github.com/svijaykoushik/even-design-system")
            connection.set("scm:git:git://github.com/svijaykoushik/even-design-system.git")
            developerConnection.set("scm:git:ssh://git@github.com/svijaykoushik/even-design-system.git")
        }
    }
}
