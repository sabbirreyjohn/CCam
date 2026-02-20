package com.ccam.feature.detail.ui

import com.ccam.core.domain.model.Camera

sealed interface CameraDetailUiState {
    data object Loading : CameraDetailUiState
    data class Success(
        val camera: Camera,
        val isFavorite: Boolean,
        val isRefreshing: Boolean
    ) : CameraDetailUiState
    data class Error(val message: String) : CameraDetailUiState
}
