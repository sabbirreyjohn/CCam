package com.ccam.core.domain.repository

import com.ccam.core.domain.model.Camera
import kotlinx.coroutines.flow.Flow

interface FavoritesRepository {
    fun getFavorites(): Flow<List<Camera>>
    fun isFavorite(cameraId: String): Flow<Boolean>
    suspend fun addFavorite(cameraId: String)
    suspend fun removeFavorite(cameraId: String)
    suspend fun toggleFavorite(cameraId: String)
}
