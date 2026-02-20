package com.ccam.core.domain.usecase

import com.ccam.core.domain.repository.FavoritesRepository

class ToggleFavoriteUseCase(
    private val favoritesRepository: FavoritesRepository
) {
    suspend operator fun invoke(cameraId: String) {
        favoritesRepository.toggleFavorite(cameraId)
    }
}
