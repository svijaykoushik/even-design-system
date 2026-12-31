# even-design-system

Shared Material You design tokens, Jetpack Compose theme, tabular-numeral typography, and Glance widget tokens for Even apps.

- **Maven coordinates:** `io.github.svijaykoushik:even-design-system:<version>`
- **Package:** `io.github.svijaykoushik.designsystem`
- **License:** Apache License 2.0

## Consuming via Maven Central

Ensure `mavenCentral()` is enabled in your consuming app's `settings.gradle.kts` (default in Android projects), then add the dependency in `app/build.gradle.kts`:

```kotlin
dependencies {
    implementation("io.github.svijaykoushik:even-design-system:1.0.0")
}
```

## Usage

```kotlin
import io.github.svijaykoushik.designsystem.theme.EvenTheme

EvenTheme {
    val colors = EvenTheme.colors
    // MaterialTheme.colorScheme and MaterialTheme.typography are configured
}
```

For home-screen widgets using Jetpack Glance:

```kotlin
import io.github.svijaykoushik.designsystem.widget.WidgetThemeTokens
```

## Publishing a Release

Push a semver tag (e.g., `git tag v1.0.0 && git push origin v1.0.0`) or trigger the **Test & Publish to Maven Central** workflow manually in GitHub Actions.
