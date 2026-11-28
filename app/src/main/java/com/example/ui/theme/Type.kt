package com.example.ui.theme

import androidx.annotation.FontRes
import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.R

val SpaceGroteskFamily = FontFamily(Font(R.font.space_grotesk, FontWeight.Normal))
val PlusJakartaSansFamily = FontFamily(Font(R.font.plus_jakarta_sans, FontWeight.Normal))
val PlayfairDisplayFamily = FontFamily(Font(R.font.playfair_display, FontWeight.Normal))
val PacificoFamily = FontFamily(Font(R.font.pacifico, FontWeight.Normal))
val MontserratFamily = FontFamily(Font(R.font.montserrat, FontWeight.Normal))
val JetBrainsMonoFamily = FontFamily(Font(R.font.jetbrains_mono, FontWeight.Normal))
val OswaldFamily = FontFamily(Font(R.font.oswald, FontWeight.Normal))
val LoraFamily = FontFamily(Font(R.font.lora, FontWeight.Normal))

enum class LogoFontOption(
    val displayName: String,
    val vibeLabel: String,
    val fontFamily: FontFamily,
    @param:FontRes val fontResId: Int,
    val isDisplayAllCapsFriendly: Boolean = false
) {
    SPACE_GROTESK("Space Grotesk", "Geometric", SpaceGroteskFamily, R.font.space_grotesk),
    PLUS_JAKARTA("Jakarta Sans", "Modern", PlusJakartaSansFamily, R.font.plus_jakarta_sans),
    MONTSERRAT("Montserrat", "Bold Sans", MontserratFamily, R.font.montserrat, true),
    PLAYFAIR("Playfair", "Editorial", PlayfairDisplayFamily, R.font.playfair_display),
    LORA("Lora", "Classic Serif", LoraFamily, R.font.lora),
    OSWALD("Oswald", "Condensed", OswaldFamily, R.font.oswald, true),
    JETBRAINS_MONO("JetBrains Mono", "Tech Mono", JetBrainsMonoFamily, R.font.jetbrains_mono),
    PACIFICO("Pacifico", "Script", PacificoFamily, R.font.pacifico);

    companion object {
        fun fromName(name: String): LogoFontOption =
            entries.firstOrNull { it.name == name } ?: SPACE_GROTESK
    }
}

val LogoCraftTypography = Typography(
    displayLarge = TextStyle(
        fontFamily = SpaceGroteskFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 36.sp,
        lineHeight = 42.sp,
        letterSpacing = (-0.5).sp
    ),
    headlineLarge = TextStyle(
        fontFamily = SpaceGroteskFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 26.sp,
        lineHeight = 32.sp,
        letterSpacing = (-0.3).sp
    ),
    headlineMedium = TextStyle(
        fontFamily = SpaceGroteskFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 22.sp,
        lineHeight = 28.sp
    ),
    titleLarge = TextStyle(
        fontFamily = SpaceGroteskFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 18.sp,
        lineHeight = 24.sp
    ),
    titleMedium = TextStyle(
        fontFamily = PlusJakartaSansFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 16.sp,
        lineHeight = 22.sp
    ),
    bodyLarge = TextStyle(
        fontFamily = PlusJakartaSansFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 15.sp,
        lineHeight = 22.sp
    ),
    bodyMedium = TextStyle(
        fontFamily = PlusJakartaSansFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 13.sp,
        lineHeight = 19.sp
    ),
    labelLarge = TextStyle(
        fontFamily = PlusJakartaSansFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 13.sp,
        lineHeight = 18.sp
    ),
    labelMedium = TextStyle(
        fontFamily = PlusJakartaSansFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 11.sp,
        lineHeight = 16.sp,
        letterSpacing = 0.3.sp
    )
)
