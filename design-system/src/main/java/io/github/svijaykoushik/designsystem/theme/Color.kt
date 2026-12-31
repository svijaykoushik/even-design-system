package io.github.svijaykoushik.designsystem.theme

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

// Warm Paper Light Surface Tokens (never harsh #FFFFFF)
val PaperSurface = Color(0xFFFAF7F2)
val PaperSurfaceElevated = Color(0xFFF3EDE3)
val PaperCard = Color(0xFFFFFFFF).copy(alpha = 0.72f)
val PaperInk = Color(0xFF231F1C)
val PaperInkMuted = Color(0xFF6E655E)
val PaperOutline = Color(0xFFE3DACF)

// Warm Charcoal Dark Surface Tokens (never harsh #000000)
val CharcoalSurface = Color(0xFF1A1816)
val CharcoalSurfaceElevated = Color(0xFF25211E)
val CharcoalCard = Color(0xFF2E2925)
val CharcoalInk = Color(0xFFF3EDE5)
val CharcoalInkMuted = Color(0xFFA99F96)
val CharcoalOutline = Color(0xFF3A342F)

// Semantic Mood & Flow Accents
val SageLight = Color(0xFF3E7A5A)
val SageSoftLight = Color(0xFFDDECE2)
val SageDark = Color(0xFF79BC95)
val SageSoftDark = Color(0xFF243B2E)

val AmberLight = Color(0xFFC27D2C)
val AmberSoftLight = Color(0xFFF6E7D2)
val AmberDark = Color(0xFFE4A758)
val AmberSoftDark = Color(0xFF3F311E)

val TerracottaLight = Color(0xFFC45B47)
val TerracottaSoftLight = Color(0xFFF8DFDA)
val TerracottaDark = Color(0xFFE58673)
val TerracottaSoftDark = Color(0xFF422621)

val NeutralAdjustmentLight = Color(0xFF7D746D)
val NeutralAdjustmentDark = Color(0xFFA39990)

@Immutable
data class EvenColors(
    val surface: Color,
    val surfaceElevated: Color,
    val card: Color,
    val ink: Color,
    val inkMuted: Color,
    val outline: Color,
    val sage: Color,
    val sageSoft: Color,
    val amber: Color,
    val amberSoft: Color,
    val terracotta: Color,
    val terracottaSoft: Color,
    val adjustment: Color
)

val LightEvenColors = EvenColors(
    surface = PaperSurface,
    surfaceElevated = PaperSurfaceElevated,
    card = Color(0xFFFFFDF9),
    ink = PaperInk,
    inkMuted = PaperInkMuted,
    outline = PaperOutline,
    sage = SageLight,
    sageSoft = SageSoftLight,
    amber = AmberLight,
    amberSoft = AmberSoftLight,
    terracotta = TerracottaLight,
    terracottaSoft = TerracottaSoftLight,
    adjustment = NeutralAdjustmentLight
)

val DarkEvenColors = EvenColors(
    surface = CharcoalSurface,
    surfaceElevated = CharcoalSurfaceElevated,
    card = CharcoalCard,
    ink = CharcoalInk,
    inkMuted = CharcoalInkMuted,
    outline = CharcoalOutline,
    sage = SageDark,
    sageSoft = SageSoftDark,
    amber = AmberDark,
    amberSoft = AmberSoftDark,
    terracotta = TerracottaDark,
    terracottaSoft = TerracottaSoftDark,
    adjustment = NeutralAdjustmentDark
)

val LocalEvenColors = staticCompositionLocalOf { LightEvenColors }
