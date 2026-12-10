package com.uptodo.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.LocalTextStyle
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.uptodo.app.R

/** Colour tokens from design/uptodo-ui/tokens/tokens.json. Primary is user-configurable, see [UpTodoTheme]. */
object UpColors {
    val DefaultPrimary = Color(0xFF8687E7)
    val Error = Color(0xFFFF4949)
    val Bg = Color(0xFF121212)
    val Surface = Color(0xFF363636)
    val Surface2 = Color(0xFF272727)
    val Surface3 = Color(0xFF4C4C4C)
    val Input = Color(0xFF1D1D1D)
    val Chip = Color(0x36FFFFFF)
    val Scrim = Color(0xBD000000)
    val Text = Color(0xDEFFFFFF)
    val TextStrong = Color(0xFFFFFFFF)
    val TextMuted = Color(0xFFAFAFAF)
    val TextFaint = Color(0xFF535353)
    val TextDim = Color(0x70FFFFFF)
    val Border = Color(0xFF979797)
    val ChartBar = Color(0xFFA5A5A5)
    val TimerTrack = Color(0xFF555555)

    /** Swatches offered on "Create new category". */
    val CategorySwatches = listOf(
        Color(0xFFC9CC41), Color(0xFF66CC41), Color(0xFF41CCA7), Color(0xFF4181CC),
        Color(0xFF41A2CC), Color(0xFFCC8441), Color(0xFF9741CC), Color(0xFFCC4173),
    )

    /** Choices for Settings > Change app color. */
    val PrimaryChoices = listOf(
        DefaultPrimary, Color(0xFF8875FF), Color(0xFF41A2CC), Color(0xFF41CCA7),
        Color(0xFF66CC41), Color(0xFFCC8441), Color(0xFFCC4173), Color(0xFF9741CC),
    )
}

object UpDimens {
    val ScreenX = 24.dp
    val ButtonHeight = 48.dp
    val Radius = 4.dp
    val ChipRadius = 6.dp
    val SheetRadius = 16.dp
}

enum class AppFont(val label: String) {
    Lato("Lato (default)"), Sans("System sans-serif"), Serif("Serif"), Mono("Monospace");

    val family: FontFamily
        get() = when (this) {
            Lato -> LatoFamily
            Sans -> FontFamily.SansSerif
            Serif -> FontFamily.Serif
            Mono -> FontFamily.Monospace
        }
}

val LatoFamily = FontFamily(
    Font(R.font.lato_regular, FontWeight.Normal),
    Font(R.font.lato_regular, FontWeight.Medium),
    Font(R.font.lato_bold, FontWeight.SemiBold),
    Font(R.font.lato_bold, FontWeight.Bold),
)

private val LocalFontFamily = staticCompositionLocalOf<FontFamily> { LatoFamily }

/** Type scale from the design tokens. Every style uses the app font chosen in Settings. */
object UpType {
    private fun s(size: TextUnit, weight: FontWeight, family: FontFamily, lineHeight: TextUnit = TextUnit.Unspecified) =
        TextStyle(fontFamily = family, fontSize = size, fontWeight = weight, lineHeight = lineHeight, color = UpColors.Text)

    val family: FontFamily @Composable @ReadOnlyComposable get() = LocalFontFamily.current
    val logo @Composable @ReadOnlyComposable get() = s(40.sp, FontWeight.Bold, family)
    val display @Composable @ReadOnlyComposable get() = s(32.sp, FontWeight.Bold, family, 38.sp)
    val title @Composable @ReadOnlyComposable get() = s(20.sp, FontWeight.Bold, family)
    val header @Composable @ReadOnlyComposable get() = s(20.sp, FontWeight.Normal, family)
    val headerMedium @Composable @ReadOnlyComposable get() = s(20.sp, FontWeight.Medium, family)
    val subtitle @Composable @ReadOnlyComposable get() = s(16.sp, FontWeight.Bold, family, 20.sp)
    val bodyLg @Composable @ReadOnlyComposable get() = s(18.sp, FontWeight.Normal, family)
    val body @Composable @ReadOnlyComposable get() = s(16.sp, FontWeight.Normal, family)
    val bodySm @Composable @ReadOnlyComposable get() = s(14.sp, FontWeight.Normal, family)
    val label @Composable @ReadOnlyComposable get() = s(14.sp, FontWeight.Medium, family)
    val caption @Composable @ReadOnlyComposable get() = s(12.sp, FontWeight.Normal, family)
    val micro @Composable @ReadOnlyComposable get() = s(10.sp, FontWeight.Bold, family)
    val timer @Composable @ReadOnlyComposable get() = s(40.sp, FontWeight.Medium, family)
}

@Composable
fun UpTodoTheme(primary: Color = UpColors.DefaultPrimary, font: AppFont = AppFont.Lato, content: @Composable () -> Unit) {
    val scheme = darkColorScheme(
        primary = primary,
        onPrimary = Color.White,
        background = UpColors.Bg,
        onBackground = UpColors.Text,
        surface = UpColors.Surface,
        onSurface = UpColors.Text,
        surfaceVariant = UpColors.Surface2,
        onSurfaceVariant = UpColors.TextMuted,
        surfaceContainer = UpColors.Surface,
        surfaceContainerHigh = UpColors.Surface,
        surfaceContainerHighest = UpColors.Surface,
        error = UpColors.Error,
        outline = UpColors.Border,
    )
    CompositionLocalProvider(LocalFontFamily provides font.family) {
        MaterialTheme(colorScheme = scheme) {
            CompositionLocalProvider(LocalTextStyle provides UpType.body, content = content)
        }
    }
}
