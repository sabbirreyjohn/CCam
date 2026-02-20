package com.ccam.core.domain.usecase

import com.ccam.core.domain.model.Camera
import com.ccam.core.domain.repository.FavoritesRepository
import kotlinx.coroutines.flow.Flow

class GetFavoritesUseCase(
    private val favoritesRepository: FavoritesRepository
) {
    operator fun invoke(): Flow<List<Camera>> = favoritesRepository.getFavorites()
}
