package com.ccam.feature.cameras.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ccam.core.domain.model.ApiStatus
import com.ccam.core.domain.model.Camera
import com.ccam.core.domain.usecase.GetCamerasUseCase
import com.ccam.core.domain.usecase.RefreshCamerasUseCase
import com.ccam.core.ui.util.CameraCategory
import com.ccam.core.ui.util.formatTimestamp
import com.ccam.core.ui.util.locationNameFor
import java.time.OffsetDateTime
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import javax.inject.Inject

private const val AUTO_REFRESH_INTERVAL_MS = 20_000L

@HiltViewModel
class CameraGridViewModel @Inject constructor(
    private val getCamerasUseCase: GetCamerasUseCase,
    private val refreshCamerasUseCase: RefreshCamerasUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<CameraGridUiState>(CameraGridUiState.Loading)
    val uiState: StateFlow<CameraGridUiState> = _uiState

    private val _cameras = MutableStateFlow<List<Camera>>(emptyList())
    private val _searchQuery = MutableStateFlow("")
    private val _isRefreshing = MutableStateFlow(false)
    private val _apiStatus = MutableStateFlow(ApiStatus.UNKNOWN)
    private val _lastUpdatedAt = MutableStateFlow<String?>(null)
    private val _activeCategory = MutableStateFlow(CameraCategory.ALL)

    private var autoRefreshJob: Job? = null

    init {
        observeCameras()
        refresh()
        startAutoRefresh()
    }

    private fun observeCameras() {
        getCamerasUseCase()
            .catch { e ->
                _uiState.value = CameraGridUiState.Error(e.message ?: "Unknown error")
            }
            .onEach { cameras ->
                _cameras.value = cameras
                updateSuccessState()
            }
            .launchIn(viewModelScope)

        _searchQuery.onEach { updateSuccessState() }.launchIn(viewModelScope)
        _lastUpdatedAt.onEach { updateSuccessState() }.launchIn(viewModelScope)
        _activeCategory.onEach { updateSuccessState() }.launchIn(viewModelScope)
    }

    private fun updateSuccessState() {
        val cameras = _cameras.value
        val query = _searchQuery.value
        val filtered = if (query.isBlank()) cameras
        else cameras.filter { camera ->
            camera.cameraId.contains(query, ignoreCase = true) ||
            locationNameFor(camera.cameraId).contains(query, ignoreCase = true)
        }

        val category = _activeCategory.value
        val categoryFiltered = if (category == CameraCategory.ALL) filtered
        else filtered.filter { category.matches(it.cameraId) }

        _uiState.value = CameraGridUiState.Success(
            cameras = cameras,
            filteredCameras = categoryFiltered,
            searchQuery = query,
            isRefreshing = _isRefreshing.value,
            apiStatus = _apiStatus.value,
            lastUpdatedAt = _lastUpdatedAt.value,
            activeCategory = category
        )
    }

    fun refresh() {
        viewModelScope.launch {
            _isRefreshing.value = true
            updateSuccessState()
            val result = refreshCamerasUseCase()
            _apiStatus.value = if (result.isSuccess) ApiStatus.HEALTHY else ApiStatus.OFFLINE
            if (result.isSuccess) {
                _lastUpdatedAt.value = formatTimestamp(OffsetDateTime.now().toString())
            }
            _isRefreshing.value = false
            updateSuccessState()
        }
    }

    fun onSearchQueryChange(query: String) {
        _searchQuery.value = query
    }

    fun onCategoryChanged(category: CameraCategory) {
        _activeCategory.value = category
    }

    private fun startAutoRefresh() {
        autoRefreshJob?.cancel()
        autoRefreshJob = viewModelScope.launch {
            while (isActive) {
                delay(AUTO_REFRESH_INTERVAL_MS)
                refreshCamerasUseCase()
            }
        }
    }

    override fun onCleared() {
        super.onCleared()
        autoRefreshJob?.cancel()
    }
}
