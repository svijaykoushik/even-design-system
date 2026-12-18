package com.even.designsystem

import com.even.designsystem.theme.CharcoalInk
import com.even.designsystem.theme.CharcoalSurface
import com.even.designsystem.theme.DarkEvenColors
import com.even.designsystem.theme.EvenDarkColorScheme
import com.even.designsystem.theme.EvenLightColorScheme
import com.even.designsystem.theme.EvenTypography
import com.even.designsystem.theme.LightEvenColors
import com.even.designsystem.theme.PaperInk
import com.even.designsystem.theme.PaperSurface
import com.even.designsystem.theme.SageDark
import com.even.designsystem.theme.SageLight
import com.even.designsystem.theme.TabularFeature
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
