package com.ccam.feature.map.ui

import com.ccam.core.domain.model.Camera

sealed interface MapUiState {
    data object Loading : MapUiState
    data class Success(
        val cameras: List<Camera>,
        val selectedCameraId: String? = null
    ) : MapUiState
    data class Error(val message: String) : MapUiState
}
