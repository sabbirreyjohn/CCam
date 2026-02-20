package com.ccam.feature.detail.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ccam.core.domain.repository.FavoritesRepository
import com.ccam.core.domain.usecase.GetCameraByIdUseCase
import com.ccam.core.domain.usecase.RefreshCamerasUseCase
import com.ccam.core.domain.usecase.ToggleFavoriteUseCase
import dagger.assisted.Assisted
import dagger.assisted.AssistedFactory
import dagger.assisted.AssistedInject
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

@HiltViewModel(assistedFactory = CameraDetailViewModel.Factory::class)
class CameraDetailViewModel @AssistedInject constructor(
    @Assisted private val cameraId: String,
    private val getCameraByIdUseCase: GetCameraByIdUseCase,
    private val toggleFavoriteUseCase: ToggleFavoriteUseCase,
    private val refreshCamerasUseCase: RefreshCamerasUseCase,
    private val favoritesRepository: FavoritesRepository
) : ViewModel() {

    @AssistedFactory
    interface Factory {
        fun create(cameraId: String): CameraDetailViewModel
    }

    private val _camera = MutableStateFlow<com.ccam.core.domain.model.Camera?>(null)
    private val _isRefreshing = MutableStateFlow(false)
    private val _error = MutableStateFlow<String?>(null)

    val uiState: StateFlow<CameraDetailUiState> = combine(
        _camera,
        favoritesRepository.isFavorite(cameraId),
        _isRefreshing,
        _error
    ) { camera, isFavorite, isRefreshing, error ->
        when {
            error != null -> CameraDetailUiState.Error(error)
            camera != null -> CameraDetailUiState.Success(
                camera = camera,
                isFavorite = isFavorite,
                isRefreshing = isRefreshing
            )
            else -> CameraDetailUiState.Loading
        }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = CameraDetailUiState.Loading
    )

    init {
        loadCamera()
    }

    private fun loadCamera() {
        viewModelScope.launch {
            val camera = getCameraByIdUseCase(cameraId)
            if (camera != null) {
                _camera.value = camera
            } else {
                refreshCamerasUseCase()
                val refreshed = getCameraByIdUseCase(cameraId)
                if (refreshed != null) {
                    _camera.value = refreshed
                } else {
                    _error.value = "Camera not found"
                }
            }
        }
    }

    fun toggleFavorite() {
        viewModelScope.launch {
            toggleFavoriteUseCase(cameraId)
        }
    }

    fun refresh() {
        viewModelScope.launch {
            _isRefreshing.value = true
            refreshCamerasUseCase()
            _camera.value = getCameraByIdUseCase(cameraId)
            _isRefreshing.value = false
        }
    }
}
