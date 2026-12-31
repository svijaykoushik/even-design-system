package io.github.svijaykoushik.designsystem.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable

val EvenLightColorScheme = lightColorScheme(
    primary = SageLight,
    onPrimary = PaperSurface,
    primaryContainer = SageSoftLight,
    onPrimaryContainer = PaperInk,
    secondary = AmberLight,
    onSecondary = PaperSurface,
    secondaryContainer = AmberSoftLight,
    onSecondaryContainer = PaperInk,
    tertiary = TerracottaLight,
    onTertiary = PaperSurface,
    tertiaryContainer = TerracottaSoftLight,
    onTertiaryContainer = PaperInk,
    background = PaperSurface,
    onBackground = PaperInk,
    surface = PaperSurface,
    onSurface = PaperInk,
    surfaceVariant = PaperSurfaceElevated,
    onSurfaceVariant = PaperInkMuted,
    outline = PaperOutline
)

val EvenDarkColorScheme = darkColorScheme(
    primary = SageDark,
    onPrimary = CharcoalSurface,
    primaryContainer = SageSoftDark,
    onPrimaryContainer = CharcoalInk,
    secondary = AmberDark,
    onSecondary = CharcoalSurface,
    secondaryContainer = AmberSoftDark,
    onSecondaryContainer = CharcoalInk,
    tertiary = TerracottaDark,
    onTertiary = CharcoalSurface,
    tertiaryContainer = TerracottaSoftDark,
    onTertiaryContainer = CharcoalInk,
    background = CharcoalSurface,
    onBackground = CharcoalInk,
    surface = CharcoalSurface,
    onSurface = CharcoalInk,
    surfaceVariant = CharcoalSurfaceElevated,
    onSurfaceVariant = CharcoalInkMuted,
    outline = CharcoalOutline
)

object EvenTheme {
    val colors: EvenColors
        @Composable
        @ReadOnlyComposable
        get() = LocalEvenColors.current
}

@Composable
fun EvenTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val evenColors = if (darkTheme) DarkEvenColors else LightEvenColors
    val colorScheme = if (darkTheme) EvenDarkColorScheme else EvenLightColorScheme

    CompositionLocalProvider(LocalEvenColors provides evenColors) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = EvenTypography,
            content = content
        )
    }
}
