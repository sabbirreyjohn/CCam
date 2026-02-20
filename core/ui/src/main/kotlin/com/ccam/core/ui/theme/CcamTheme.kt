package com.ccam.core.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

private val LightColorScheme = lightColorScheme(
    primary = CcamBlue,
    onPrimary = androidx.compose.ui.graphics.Color.White,
    primaryContainer = CcamBlueContainer,
    onPrimaryContainer = CcamBlueDark,
    secondary = CcamOrange,
    onSecondary = androidx.compose.ui.graphics.Color.White,
    secondaryContainer = CcamOrangeContainer,
    onSecondaryContainer = CcamOrange,
    tertiary = CcamNeutral,
    onTertiary = androidx.compose.ui.graphics.Color.White,
    tertiaryContainer = CcamNeutralContainer,
    onTertiaryContainer = CcamNeutral,
    background = CcamBackground,
    onBackground = androidx.compose.ui.graphics.Color(0xFF1A1C1E),
    surface = CcamSurface,
    onSurface = androidx.compose.ui.graphics.Color(0xFF1A1C1E),
)

private val DarkColorScheme = darkColorScheme(
    primary = CcamBlueDarkTheme,
    onPrimary = CcamBlueDark,
    primaryContainer = CcamBlueDarkContainer,
    onPrimaryContainer = CcamBlueContainer,
    secondary = CcamOrangeDark,
    onSecondary = CcamOrangeDarkContainer,
    secondaryContainer = CcamOrangeDarkContainer,
    onSecondaryContainer = CcamOrangeContainer,
    tertiary = CcamNeutralDark,
    onTertiary = CcamNeutralDarkContainer,
    tertiaryContainer = CcamNeutralDarkContainer,
    onTertiaryContainer = CcamNeutralContainer,
    background = CcamDarkBackground,
    onBackground = androidx.compose.ui.graphics.Color(0xFFE2E2E6),
    surface = CcamDarkSurface,
    onSurface = androidx.compose.ui.graphics.Color(0xFFE2E2E6),
)

@Composable
fun CcamTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = CcamTypography,
        content = content
    )
}
