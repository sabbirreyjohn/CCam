package com.ccam.core.domain.model

data class UserPreferences(
    val themeMode: ThemeMode = ThemeMode.SYSTEM
)

enum class ThemeMode {
    LIGHT,
    DARK,
    SYSTEM
}
