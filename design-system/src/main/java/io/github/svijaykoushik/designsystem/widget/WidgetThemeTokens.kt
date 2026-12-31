package io.github.svijaykoushik.designsystem.widget

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.glance.color.ColorProvider

/**
 * Design tokens for Even's home screen widgets with automatic light/dark system theme support.
 */
object WidgetThemeTokens {
    val PaperSurface = ColorProvider(
        day = Color(0xFFFBF9F5),
        night = Color(0xFF1E1C1A)
    )
    val CardBorder = ColorProvider(
        day = Color(0xFFE9E2D8),
        night = Color(0xFF34302B)
    )
    val Charcoal = ColorProvider(
        day = Color(0xFF23201C),
        night = Color(0xFFF4EFE8)
    )
    val MutedInk = ColorProvider(
        day = Color(0xFF6F675E),
        night = Color(0xFFB3AAA0)
    )
    val Terracotta = ColorProvider(
        day = Color(0xFFD16A54),
        night = Color(0xFFE58671)
    )
    val TerracottaSoft = ColorProvider(
        day = Color(0xFFF6E6E1),
        night = Color(0xFF3B2622)
    )
    val Sage = ColorProvider(
        day = Color(0xFF4F8A6B),
        night = Color(0xFF72B591)
    )
    val SageSoft = ColorProvider(
        day = Color(0xFFE3EFE8),
        night = Color(0xFF21342A)
    )
    val NeutralTrack = ColorProvider(
        day = Color(0xFFEDE7DE),
        night = Color(0xFF2E2A26)
    )
    val NeutralMood = ColorProvider(
        day = Color(0xFFB5ACA0),
        night = Color(0xFF7D756C)
    )

    val OuterMargin = 6.dp
    val CardPadding = 12.dp
    val CardCornerRadius = 20.dp
    val ButtonCornerRadius = 14.dp
    val SplitBarHeight = 6.dp
    val MoodDotSize = 8.dp

    val PeriodLabelSize = 12.sp
    val MetricLabelSize = 11.sp
    val MetricValueSize = 16.sp
    val CaptureSymbolSize = 22.sp
}
