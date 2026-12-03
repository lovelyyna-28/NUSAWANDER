package id.nusawander.app.core.designsystem

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val NusaColorScheme = lightColorScheme(
    primary = NusaColors.Ocean,
    onPrimary = Color.White,
    primaryContainer = NusaColors.OceanDeep,
    onPrimaryContainer = NusaColors.OnOceanContainer,
    secondary = NusaColors.Teal,
    onSecondary = Color.White,
    secondaryContainer = NusaColors.Mint,
    onSecondaryContainer = Color(0xFF007169),
    tertiary = NusaColors.Forest,
    onTertiary = Color.White,
    tertiaryContainer = NusaColors.ForestContainer,
    onTertiaryContainer = NusaColors.OnForestContainer,
    background = NusaColors.Surface,
    onBackground = NusaColors.OnSurface,
    surface = NusaColors.Card,
    onSurface = NusaColors.OnSurface,
    surfaceVariant = NusaColors.SurfaceContainer,
    onSurfaceVariant = NusaColors.OnSurfaceVariant,
    surfaceTint = NusaColors.OceanDeep,
    error = NusaColors.Error,
    onError = Color.White,
    errorContainer = NusaColors.ErrorContainer,
    outline = NusaColors.Outline,
    outlineVariant = NusaColors.OutlineVariant
)

@Composable
fun NusaWanderTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    // Desain Stitch terang; dark theme belum disediakan, selalu pakai skema terang.
    MaterialTheme(
        colorScheme = NusaColorScheme,
        typography = NusaTypography,
        content = content
    )
}
