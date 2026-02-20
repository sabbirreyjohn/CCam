package com.ccam.feature.favorites.ui

import com.ccam.core.domain.model.Camera

sealed interface FavoritesUiState {
    data object Loading : FavoritesUiState
    data class Success(val favorites: List<Camera>) : FavoritesUiState
    data class Error(val message: String) : FavoritesUiState
}
