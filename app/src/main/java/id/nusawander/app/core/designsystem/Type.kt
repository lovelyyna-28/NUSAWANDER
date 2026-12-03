package id.nusawander.app.core.designsystem

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

/**
 * Tipografi mengikuti pasangan Playfair Display (editorial) + Plus Jakarta Sans (UI).
 *
 * Secara default memakai font sistem Serif/SansSerif agar proyek langsung bisa di-build
 * tanpa aset font. Untuk hasil identik, unduh file .ttf Playfair Display dan
 * Plus Jakarta Sans lalu letakkan di `app/src/main/res/font/`, lalu ganti:
 *   val Editorial = FontFamily(Font(R.font.playfair_display_semibold))
 *   val Functional = FontFamily(Font(R.font.plus_jakarta_sans_regular))
 */
object NusaFonts {
    val Editorial: FontFamily = FontFamily.Serif
    val Functional: FontFamily = FontFamily.SansSerif
}

val NusaTypography = Typography(
    displayLarge = TextStyle(
        fontFamily = NusaFonts.Editorial,
        fontWeight = FontWeight.SemiBold,
        fontSize = 48.sp,
        lineHeight = 56.sp,
        letterSpacing = (-0.02).sp
    ),
    displayMedium = TextStyle(
        fontFamily = NusaFonts.Editorial,
        fontWeight = FontWeight.SemiBold,
        fontSize = 36.sp,
        lineHeight = 44.sp,
        letterSpacing = (-0.01).sp
    ),
    headlineLarge = TextStyle(
        fontFamily = NusaFonts.Editorial,
        fontWeight = FontWeight.SemiBold,
        fontSize = 32.sp,
        lineHeight = 40.sp
    ),
    headlineMedium = TextStyle(
        fontFamily = NusaFonts.Editorial,
        fontWeight = FontWeight.SemiBold,
        fontSize = 24.sp,
        lineHeight = 32.sp
    ),
    headlineSmall = TextStyle(
        fontFamily = NusaFonts.Editorial,
        fontWeight = FontWeight.Medium,
        fontSize = 20.sp,
        lineHeight = 28.sp
    ),
    titleLarge = TextStyle(
        fontFamily = NusaFonts.Functional,
        fontWeight = FontWeight.SemiBold,
        fontSize = 18.sp,
        lineHeight = 24.sp
    ),
    titleMedium = TextStyle(
        fontFamily = NusaFonts.Functional,
        fontWeight = FontWeight.SemiBold,
        fontSize = 16.sp,
        lineHeight = 22.sp
    ),
    bodyLarge = TextStyle(
        fontFamily = NusaFonts.Functional,
        fontSize = 16.sp,
        lineHeight = 26.sp
    ),
    bodyMedium = TextStyle(
        fontFamily = NusaFonts.Functional,
        fontSize = 14.sp,
        lineHeight = 22.sp
    ),
    bodySmall = TextStyle(
        fontFamily = NusaFonts.Functional,
        fontSize = 12.sp,
        lineHeight = 18.sp
    ),
    labelLarge = TextStyle(
        fontFamily = NusaFonts.Functional,
        fontWeight = FontWeight.SemiBold,
        fontSize = 14.sp,
        lineHeight = 18.sp
    ),
    labelMedium = TextStyle(
        fontFamily = NusaFonts.Functional,
        fontWeight = FontWeight.SemiBold,
        fontSize = 12.sp,
        lineHeight = 16.sp
    ),
    labelSmall = TextStyle(
        fontFamily = NusaFonts.Functional,
        fontWeight = FontWeight.Medium,
        fontSize = 11.sp,
        lineHeight = 14.sp
    )
)
