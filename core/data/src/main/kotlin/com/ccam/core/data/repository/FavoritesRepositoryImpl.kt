package com.ccam.core.data.repository

import com.ccam.core.data.local.dao.FavoriteDao
import com.ccam.core.data.local.entity.FavoriteEntity
import com.ccam.core.data.mapper.toDomain
import com.ccam.core.domain.model.Camera
import com.ccam.core.domain.repository.FavoritesRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class FavoritesRepositoryImpl @Inject constructor(
    private val favoriteDao: FavoriteDao
) : FavoritesRepository {

    override fun getFavorites(): Flow<List<Camera>> =
        favoriteDao.getFavoriteCameras().map { entities ->
            entities.map { it.toDomain(isFavorite = true) }
        }

    override fun isFavorite(cameraId: String): Flow<Boolean> =
        favoriteDao.isFavorite(cameraId)

    override suspend fun addFavorite(cameraId: String) {
        favoriteDao.insert(FavoriteEntity(cameraId = cameraId, addedAt = System.currentTimeMillis()))
    }

    override suspend fun removeFavorite(cameraId: String) {
        favoriteDao.delete(cameraId)
    }

    override suspend fun toggleFavorite(cameraId: String) {
        val isCurrentlyFavorite = favoriteDao.isFavorite(cameraId).first()
        if (isCurrentlyFavorite) {
            removeFavorite(cameraId)
        } else {
            addFavorite(cameraId)
        }
    }
}
