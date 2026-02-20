package com.ccam.feature.map.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ccam.core.domain.usecase.GetCamerasUseCase
import com.ccam.core.domain.usecase.RefreshCamerasUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MapViewModel @Inject constructor(
    getCamerasUseCase: GetCamerasUseCase,
    private val refreshCamerasUseCase: RefreshCamerasUseCase
) : ViewModel() {

    val uiState = getCamerasUseCase()
        .map { cameras -> MapUiState.Success(cameras) as MapUiState }
        .catch { e -> emit(MapUiState.Error(e.message ?: "Unknown error")) }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = MapUiState.Loading
        )

    init {
        refresh()
    }

    fun refresh() {
        viewModelScope.launch {
            refreshCamerasUseCase()
        }
    }
}
