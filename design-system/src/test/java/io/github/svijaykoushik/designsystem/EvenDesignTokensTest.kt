package io.github.svijaykoushik.designsystem

import io.github.svijaykoushik.designsystem.theme.CharcoalInk
import io.github.svijaykoushik.designsystem.theme.CharcoalSurface
import io.github.svijaykoushik.designsystem.theme.DarkEvenColors
import io.github.svijaykoushik.designsystem.theme.EvenDarkColorScheme
import io.github.svijaykoushik.designsystem.theme.EvenLightColorScheme
import io.github.svijaykoushik.designsystem.theme.EvenTypography
import io.github.svijaykoushik.designsystem.theme.LightEvenColors
import io.github.svijaykoushik.designsystem.theme.PaperInk
import io.github.svijaykoushik.designsystem.theme.PaperSurface
import io.github.svijaykoushik.designsystem.theme.SageDark
import io.github.svijaykoushik.designsystem.theme.SageLight
import io.github.svijaykoushik.designsystem.theme.TabularFeature
import org.junit.Assert.assertEquals
import org.junit.Test

class EvenDesignTokensTest {

    @Test
    fun lightColorSchemeMatchesEvenTokens() {
        assertEquals(SageLight, EvenLightColorScheme.primary)
        assertEquals(PaperSurface, EvenLightColorScheme.background)
        assertEquals(PaperInk, EvenLightColorScheme.onBackground)
        assertEquals(PaperSurface, LightEvenColors.surface)
        assertEquals(PaperInk, LightEvenColors.ink)
    }

    @Test
    fun darkColorSchemeMatchesEvenTokens() {
        assertEquals(SageDark, EvenDarkColorScheme.primary)
        assertEquals(CharcoalSurface, EvenDarkColorScheme.background)
        assertEquals(CharcoalInk, EvenDarkColorScheme.onBackground)
        assertEquals(CharcoalSurface, DarkEvenColors.surface)
        assertEquals(CharcoalInk, DarkEvenColors.ink)
    }

    @Test
    fun typographyUsesTabularNumerals() {
        val styles = listOf(
            EvenTypography.displayLarge,
            EvenTypography.headlineMedium,
            EvenTypography.titleLarge,
            EvenTypography.titleMedium,
            EvenTypography.bodyLarge,
            EvenTypography.bodyMedium,
            EvenTypography.labelLarge,
            EvenTypography.labelMedium
        )
        styles.forEach { style ->
            assertEquals(TabularFeature, style.fontFeatureSettings)
        }
    }
}
