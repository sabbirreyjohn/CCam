package com.ccam.core.domain.repository

import com.ccam.core.domain.model.ThemeMode
import com.ccam.core.domain.model.UserPreferences
import kotlinx.coroutines.flow.Flow

interface UserPreferencesRepository {
    fun getUserPreferences(): Flow<UserPreferences>
    suspend fun setThemeMode(themeMode: ThemeMode)
}
