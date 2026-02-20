package com.ccam.core.domain.usecase

import com.ccam.core.domain.model.Camera
import com.ccam.core.domain.repository.CameraRepository
import com.ccam.core.domain.repository.FavoritesRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine

class GetCamerasUseCase(
    private val cameraRepository: CameraRepository,
    private val favoritesRepository: FavoritesRepository
) {
    operator fun invoke(): Flow<List<Camera>> =
        combine(
            cameraRepository.getCameras(),
            favoritesRepository.getFavorites()
        ) { cameras, favorites ->
            val favIds = favorites.map { it.cameraId }.toSet()
            cameras.map { it.copy(isFavorite = it.cameraId in favIds) }
        }
}
