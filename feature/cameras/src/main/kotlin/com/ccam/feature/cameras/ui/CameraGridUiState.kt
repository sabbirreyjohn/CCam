package com.ccam.feature.cameras.ui

import com.ccam.core.domain.model.ApiStatus
import com.ccam.core.domain.model.Camera

sealed interface CameraGridUiState {
    data object Loading : CameraGridUiState
    data class Success(
        val cameras: List<Camera>,
        val filteredCameras: List<Camera>,
        val searchQuery: String,
        val isRefreshing: Boolean,
        val apiStatus: ApiStatus,
        val lastUpdatedAt: String? = null
    ) : CameraGridUiState
    data class Error(val message: String) : CameraGridUiState
}
