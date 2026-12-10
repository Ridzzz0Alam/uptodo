package com.uptodo.app.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.compositeOver
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.uptodo.app.R

/**
 * Colours that change between the light theme (the task-management kit,
 * task-management-ui/task-ui/tokens) and its dark counterpart.
 */
@Immutable
data class UpPalette(
    val isDark: Boolean,
    val bg: Color,
    val surface: Color,
    val surface2: Color,
    val text: Color,
    val textStrong: Color,
    val textMuted: Color,
    val textFaint: Color,
    val border: Color,
    val scrim: Color,
    val chartBar: Color,
    val cardShadow: Color,
    /** Opacity of the blurred colour blobs behind every screen. */
    val glow: Float,
)

val LightPalette = UpPalette(
    isDark = false,
    bg = Color(0xFFFFFFFF),
    surface = Color(0xFFFFFFFF),
    surface2 = Color(0xFFF3F6FB),
    text = Color(0xFF1F2430),
    textStrong = Color(0xFF1F2430),
    textMuted = Color(0xFF687083),
    textFaint = Color(0xFFA3AAB9),
    border = Color(0xFFE4E9F1),
    scrim = Color(0x73000000),
    chartBar = Color(0xFFD6E2FB),
    cardShadow = Color(0x14000000),
    glow = 0.8f,
)

val DarkPalette = UpPalette(
    isDark = true,
    bg = Color(0xFF0F141E),
    surface = Color(0xFF19202D),
    surface2 = Color(0xFF222A39),
    text = Color(0xFFF1F4F9),
    textStrong = Color(0xFFFFFFFF),
    textMuted = Color(0xFFA2AABA),
    textFaint = Color(0xFF687083),
    border = Color(0xFF2B3445),
    scrim = Color(0xBD000000),
    chartBar = Color(0xFF2C3A55),
    cardShadow = Color(0x33000000),
    glow = 0.28f,
)

private val LocalPalette = staticCompositionLocalOf { LightPalette }
private val LocalPrimary = staticCompositionLocalOf { UpColors.DefaultPrimary }

/** Colour tokens. Fixed ones are plain values; themed ones read the current palette. */
object UpColors {
    val DefaultPrimary = Color(0xFF2563EB)
    val Error = Color(0xFFFF4E4E)
    val White = Color(0xFFFFFFFF)

    // Status pills (task-management kit): fg on a light tint of the same colour.
    val Done: Color @Composable @ReadOnlyComposable get() = LocalPrimary.current
    val InProgress = Color(0xFFFF7D53)
    val Todo = Color(0xFF0087FF)
    /** Task times and the clock icon on task cards: a lighter shade of the app colour. */
    val TimeAccent: Color @Composable @ReadOnlyComposable
        get() = lerp(LocalPrimary.current, if (p.isDark) Color.White else p.surface, if (p.isDark) 0.35f else 0.3f)
    /** Very light tint of the app colour, used on the solid hero card. */
    val PrimaryPale: Color @Composable @ReadOnlyComposable get() = lerp(LocalPrimary.current, Color.White, 0.9f)

    private val p: UpPalette @Composable @ReadOnlyComposable get() = LocalPalette.current
    val IsDark: Boolean @Composable @ReadOnlyComposable get() = p.isDark
    val Bg: Color @Composable @ReadOnlyComposable get() = p.bg
    val Surface: Color @Composable @ReadOnlyComposable get() = p.surface
    val Surface2: Color @Composable @ReadOnlyComposable get() = p.surface2
    val Surface3: Color @Composable @ReadOnlyComposable get() = p.surface
    val Input: Color @Composable @ReadOnlyComposable get() = p.surface
    val Text: Color @Composable @ReadOnlyComposable get() = p.text
    val TextStrong: Color @Composable @ReadOnlyComposable get() = p.textStrong
    val TextMuted: Color @Composable @ReadOnlyComposable get() = p.textMuted
    val TextFaint: Color @Composable @ReadOnlyComposable get() = p.textFaint
    val TextDim: Color @Composable @ReadOnlyComposable get() = p.textMuted
    val Border: Color @Composable @ReadOnlyComposable get() = p.border
    val Scrim: Color @Composable @ReadOnlyComposable get() = p.scrim
    val ChartBar: Color @Composable @ReadOnlyComposable get() = p.chartBar
    val CardShadow: Color @Composable @ReadOnlyComposable get() = p.cardShadow
    val Glow: Float @Composable @ReadOnlyComposable get() = p.glow

    /** Light tint of the app colour (#eee9ff in the kit): chips, pills, bottom bar, secondary buttons. */
    val PrimarySoft: Color @Composable @ReadOnlyComposable
        get() = LocalPrimary.current.copy(alpha = if (p.isDark) 0.22f else 0.11f).compositeOver(p.surface)
    val Chip: Color @Composable @ReadOnlyComposable get() = PrimarySoft
    val TimerTrack: Color @Composable @ReadOnlyComposable get() = PrimarySoft

    /** Background tint for a status/accent colour (#ffe9e1 for #ff7d53 …). */
    @Composable @ReadOnlyComposable
    fun tint(accent: Color): Color = accent.copy(alpha = if (p.isDark) 0.2f else 0.14f).compositeOver(p.surface)

    /** An accent colour for text/icons drawn on its own tint: lightened in the dark theme so it stays readable. */
    @Composable @ReadOnlyComposable
    fun onTint(accent: Color): Color = if (p.isDark) lerp(accent, Color.White, 0.45f) else accent

    /** The app colour for text and icons on [PrimarySoft]. */
    val OnPrimarySoft: Color @Composable @ReadOnlyComposable get() = onTint(LocalPrimary.current)

    /** Swatches offered on "Create new category". */
    val CategorySwatches = listOf(
        Color(0xFFFFE4F2), Color(0xFFEDE4FF), Color(0xFFFFE6D4), Color(0xFFFFF6D4),
        Color(0xFFE7F3FF), Color(0xFFDDF7E6), Color(0xFFC9CC41), Color(0xFF66CC41),
        Color(0xFF41CCA7), Color(0xFF4181CC), Color(0xFFCC8441), Color(0xFFCC4173),
    )

    /** Choices for Settings > Change app color. */
    val PrimaryChoices = listOf(
        DefaultPrimary, Color(0xFF0087FF), Color(0xFF41A2CC), Color(0xFF5F33E1),
        Color(0xFF1FAF8A), Color(0xFFFF7D53), Color(0xFFF478B8), Color(0xFF9741CC),
    )
}

object UpDimens {
    /** Screen margin: content is 331 wide on the kit's 375 frame. */
    val ScreenX = 22.dp
    val ButtonHeight = 52.dp
    val Radius = 15.dp
    val ChipRadius = 7.dp
    val TileRadius = 9.dp
    val SheetRadius = 24.dp
}

enum class ThemeMode(val label: String) { Light("Light"), Dark("Dark"), System("Same as phone") }

enum class AppFont(val label: String) {
    Lexend("Lexend Deca (default)"), Lato("Lato"), Sans("System sans-serif"), Serif("Serif"), Mono("Monospace");

    val family: FontFamily
        get() = when (this) {
            Lexend -> LexendFamily
            Lato -> LatoFamily
            Sans -> FontFamily.SansSerif
            Serif -> FontFamily.Serif
            Mono -> FontFamily.Monospace
        }
}

val LexendFamily = FontFamily(
    Font(R.font.lexend_deca_regular, FontWeight.Normal),
    Font(R.font.lexend_deca_regular, FontWeight.Medium),
    Font(R.font.lexend_deca_semibold, FontWeight.SemiBold),
    Font(R.font.lexend_deca_semibold, FontWeight.Bold),
)

val LatoFamily = FontFamily(
    Font(R.font.lato_regular, FontWeight.Normal),
    Font(R.font.lato_regular, FontWeight.Medium),
    Font(R.font.lato_bold, FontWeight.SemiBold),
    Font(R.font.lato_bold, FontWeight.Bold),
)

private val LocalFontFamily = staticCompositionLocalOf<FontFamily> { LexendFamily }

/**
 * Type scale from the kit: 24 onboarding title, 19 screen/section titles and buttons,
 * 14 body, 11 captions, 9 field labels and pills. Every style uses the font chosen in Settings.
 */
object UpType {
    @Composable @ReadOnlyComposable
    private fun s(size: TextUnit, weight: FontWeight, lineHeight: TextUnit = TextUnit.Unspecified) =
        TextStyle(fontFamily = LocalFontFamily.current, fontSize = size, fontWeight = weight, lineHeight = lineHeight, color = LocalPalette.current.text)

    val family: FontFamily @Composable @ReadOnlyComposable get() = LocalFontFamily.current
    val logo @Composable @ReadOnlyComposable get() = s(36.sp, FontWeight.SemiBold)
    val display @Composable @ReadOnlyComposable get() = s(24.sp, FontWeight.SemiBold, 30.sp)
    val title @Composable @ReadOnlyComposable get() = s(19.sp, FontWeight.SemiBold, 24.sp)
    val header @Composable @ReadOnlyComposable get() = s(19.sp, FontWeight.SemiBold, 24.sp)
    val headerMedium @Composable @ReadOnlyComposable get() = s(19.sp, FontWeight.SemiBold, 24.sp)
    val subtitle @Composable @ReadOnlyComposable get() = s(16.sp, FontWeight.SemiBold, 20.sp)
    val bodyLg @Composable @ReadOnlyComposable get() = s(16.sp, FontWeight.Normal, 22.sp)
    val body @Composable @ReadOnlyComposable get() = s(14.sp, FontWeight.Normal, 19.sp)
    val bodySm @Composable @ReadOnlyComposable get() = s(13.sp, FontWeight.Normal, 18.sp)
    val label @Composable @ReadOnlyComposable get() = s(14.sp, FontWeight.SemiBold, 18.sp)
    val caption @Composable @ReadOnlyComposable get() = s(11.sp, FontWeight.Normal, 14.sp)
    val micro @Composable @ReadOnlyComposable get() = s(11.sp, FontWeight.Medium, 14.sp)
    val button @Composable @ReadOnlyComposable get() = s(17.sp, FontWeight.SemiBold)
    val timer @Composable @ReadOnlyComposable get() = s(36.sp, FontWeight.SemiBold)
}

@Composable
fun isDarkMode(mode: ThemeMode): Boolean = when (mode) {
    ThemeMode.Light -> false
    ThemeMode.Dark -> true
    ThemeMode.System -> isSystemInDarkTheme()
}

@Composable
fun UpTodoTheme(
    primary: Color = UpColors.DefaultPrimary,
    font: AppFont = AppFont.Lexend,
    dark: Boolean = false,
    content: @Composable () -> Unit,
) {
    val palette = if (dark) DarkPalette else LightPalette
    val scheme = if (dark) {
        darkColorScheme(
            primary = primary, onPrimary = Color.White,
            background = palette.bg, onBackground = palette.text,
            surface = palette.surface, onSurface = palette.text,
            surfaceVariant = palette.surface2, onSurfaceVariant = palette.textMuted,
            surfaceContainer = palette.surface, surfaceContainerHigh = palette.surface, surfaceContainerHighest = palette.surface,
            surfaceContainerLow = palette.surface, surfaceContainerLowest = palette.surface,
            error = UpColors.Error, outline = palette.border,
        )
    } else {
        lightColorScheme(
            primary = primary, onPrimary = Color.White,
            background = palette.bg, onBackground = palette.text,
            surface = palette.surface, onSurface = palette.text,
            surfaceVariant = palette.surface2, onSurfaceVariant = palette.textMuted,
            surfaceContainer = palette.surface, surfaceContainerHigh = palette.surface, surfaceContainerHighest = palette.surface,
            surfaceContainerLow = palette.surface, surfaceContainerLowest = palette.surface,
            error = UpColors.Error, outline = palette.border,
        )
    }
    CompositionLocalProvider(LocalFontFamily provides font.family, LocalPalette provides palette, LocalPrimary provides primary) {
        MaterialTheme(colorScheme = scheme) {
            CompositionLocalProvider(LocalTextStyle provides UpType.body, content = content)
        }
    }
}
