package com.ccam.core.data.repository

import com.ccam.core.data.local.datastore.UserPreferencesDataStore
import com.ccam.core.domain.model.ThemeMode
import com.ccam.core.domain.model.UserPreferences
import com.ccam.core.domain.repository.UserPreferencesRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class UserPreferencesRepositoryImpl @Inject constructor(
    private val dataStore: UserPreferencesDataStore
) : UserPreferencesRepository {

    override fun getUserPreferences(): Flow<UserPreferences> = dataStore.userPreferences

    override suspend fun setThemeMode(themeMode: ThemeMode) {
        dataStore.setThemeMode(themeMode)
    }
}
