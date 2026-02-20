package com.ccam.feature.cameras.ui

import com.ccam.core.domain.model.ApiStatus
import com.ccam.core.domain.model.Camera
import com.ccam.core.ui.util.CameraCategory

sealed interface CameraGridUiState {
    data object Loading : CameraGridUiState
    data class Success(
        val cameras: List<Camera>,
        val filteredCameras: List<Camera>,
        val searchQuery: String,
        val isRefreshing: Boolean,
        val apiStatus: ApiStatus,
        val lastUpdatedAt: String? = null,
        val activeCategory: CameraCategory = CameraCategory.ALL
    ) : CameraGridUiState
    data class Error(val message: String) : CameraGridUiState
}
