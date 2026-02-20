package com.ccam.core.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val LightColorScheme = lightColorScheme(
    primary = Blue600,
    onPrimary = androidx.compose.ui.graphics.Color.White,
    primaryContainer = BlueContainer,
    onPrimaryContainer = Navy700,
    surface = Surface0,
    onSurface = OnSurface,
    background = Surface0,
    onBackground = OnSurface,
)

private val DarkColorScheme = darkColorScheme(
    primary = ElectricBlue,
    onPrimary = Dark0,
    primaryContainer = ElectricBlueContainer,
    onPrimaryContainer = ElectricBlue,
    background = Dark0,
    surface = Dark1,
    surfaceVariant = Dark2,
    onSurface = OnDark,
    onBackground = OnDark,
)

@Composable
fun CcamTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = CcamTypography,
        shapes = Shapes(
            small = RoundedCornerShape(8.dp),
            medium = RoundedCornerShape(16.dp),
            large = RoundedCornerShape(24.dp),
            extraLarge = RoundedCornerShape(28.dp)
        ),
        content = content
    )
}
