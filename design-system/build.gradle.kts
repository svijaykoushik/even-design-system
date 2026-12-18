plugins {
    alias(libs.plugins.android.library)
    alias(libs.plugins.kotlin.compose)
    `maven-publish`
}

val libraryVersion = findProperty("releaseVersion")?.toString()
    ?.takeIf { it.isNotBlank() }
    ?: "1.0.0"

android {
    namespace = "com.even.designsystem"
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

    publishing {
        singleVariant("release") {
            withSourcesJar()
        }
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

afterEvaluate {
    publishing {
        publications {
            create<MavenPublication>("release") {
                from(components["release"])
                groupId = "com.even"
                artifactId = "even-design-system"
                version = libraryVersion

                pom {
                    name.set("Even Design System")
                    description.set("Shared Material You design tokens, Compose theme, typography, and Glance widget tokens for Even apps.")
                    url.set("https://github.com/svijaykoushik/even-design-system")
                }
            }
        }

        repositories {
            maven {
                name = "GitHubPackages"
                url = uri("https://maven.pkg.github.com/svijaykoushik/even-design-system")
                credentials {
                    username = findProperty("gpr.user")?.toString()
                        ?: System.getenv("GITHUB_ACTOR")
                    password = findProperty("gpr.key")?.toString()
                        ?: System.getenv("GITHUB_TOKEN")
                }
            }
        }
    }
}
