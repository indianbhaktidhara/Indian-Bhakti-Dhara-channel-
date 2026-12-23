package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val DarkColorScheme = darkColorScheme(
    primary = DarkDiyaAmber,
    onPrimary = DarkOnDiyaAmber,
    primaryContainer = DarkDiyaContainer,
    onPrimaryContainer = DarkOnDiyaContainer,
    secondary = DarkMaroon,
    onSecondary = DarkOnMaroon,
    secondaryContainer = DarkMaroonContainer,
    onSecondaryContainer = DarkOnMaroonContainer,
    tertiary = DarkAntiqueGold,
    onTertiary = DarkOnAntiqueGold,
    tertiaryContainer = DarkGoldContainer,
    onTertiaryContainer = DarkOnGoldContainer,
    background = DarkSanctumBg,
    onBackground = DarkIvoryText,
    surface = DarkSanctumSurface,
    onSurface = DarkIvoryText,
    surfaceVariant = DarkCardContainer,
    onSurfaceVariant = DarkMutedText,
    surfaceContainerLow = DarkSanctumSurface,
    surfaceContainer = DarkCardContainer,
    surfaceContainerHigh = DarkCardHigh,
    outline = DarkWarmOutline,
    outlineVariant = DarkOutlineVariant
)

private val LightColorScheme = lightColorScheme(
    primary = SaffronPrimary,
    onPrimary = OnSaffronPrimary,
    primaryContainer = SaffronContainer,
    onPrimaryContainer = OnSaffronContainer,
    secondary = TempleMaroon,
    onSecondary = OnTempleMaroon,
    secondaryContainer = MaroonContainer,
    onSecondaryContainer = OnMaroonContainer,
    tertiary = SacredGold,
    onTertiary = OnSacredGold,
    tertiaryContainer = GoldContainer,
    onTertiaryContainer = OnGoldContainer,
    background = WarmParchment,
    onBackground = DeepUmberText,
    surface = WarmSandSurface,
    onSurface = DeepUmberText,
    surfaceVariant = WarmCardContainer,
    onSurfaceVariant = MutedUmberText,
    surfaceContainerLow = WarmSandSurface,
    surfaceContainer = WarmCardContainer,
    surfaceContainerHigh = WarmCardHigh,
    outline = WarmOutline,
    outlineVariant = WarmOutlineVariant
)

val BhaktiShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun BhaktiDharaTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        shapes = BhaktiShapes,
        content = content
    )
}
