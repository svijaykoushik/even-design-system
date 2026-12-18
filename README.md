# even-design-system

Shared Material You design tokens, Jetpack Compose theme, tabular-numeral typography, and Glance widget tokens for Even apps.

- **Maven coordinates:** `com.even:even-design-system:<version>`
- **Package:** `com.even.designsystem`

## Consuming via GitHub Packages

Add the GitHub Packages Maven repository to your consuming app's `settings.gradle.kts`:

```kotlin
dependencyResolutionManagement {
    repositories {
        google()
        mavenCentral()
        maven {
            url = uri("https://maven.pkg.github.com/svijaykoushik/even-design-system")
            credentials {
                username = providers.gradleProperty("gpr.user").orNull
                    ?: System.getenv("GITHUB_ACTOR")
                password = providers.gradleProperty("gpr.key").orNull
                    ?: System.getenv("GITHUB_TOKEN")
            }
        }
    }
}
```

Then add the dependency in `app/build.gradle.kts`:

```kotlin
dependencies {
    implementation("com.even:even-design-system:1.0.0")
}
```

Provide `gpr.user` (your GitHub username) and `gpr.key` (a GitHub PAT with `read:packages`) in `~/.gradle/gradle.properties`.

## Usage

```kotlin
import com.even.designsystem.theme.EvenTheme

EvenTheme {
    val colors = EvenTheme.colors
    // MaterialTheme.colorScheme and MaterialTheme.typography are configured
}
```

For home-screen widgets using Jetpack Glance:

```kotlin
import com.even.designsystem.widget.WidgetThemeTokens
```

## Publishing a Release

Push a semver tag (e.g., `git tag v1.0.0 && git push origin v1.0.0`) or trigger the **Test & Publish to GitHub Packages** workflow manually in GitHub Actions.
