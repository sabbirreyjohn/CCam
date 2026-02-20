package com.ccam.feature.map.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.ccam.core.domain.model.Camera
import com.ccam.core.ui.components.ErrorScreen
import com.ccam.core.ui.components.LoadingScreen
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.Marker
import com.google.maps.android.compose.MarkerState
import com.google.maps.android.compose.rememberCameraPositionState

// Singapore center
private val SINGAPORE_CENTER = LatLng(1.3521, 103.8198)
private const val DEFAULT_ZOOM = 11f

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MapScreen(
    onCameraClick: (String) -> Unit,
    viewModel: MapViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Traffic Map") })
        }
    ) { paddingValues ->
        when (val state = uiState) {
            is MapUiState.Loading -> LoadingScreen(modifier = Modifier.padding(paddingValues))
            is MapUiState.Error -> ErrorScreen(
                message = state.message,
                onRetry = viewModel::refresh,
                modifier = Modifier.padding(paddingValues)
            )
            is MapUiState.Success -> {
                Box(modifier = Modifier.padding(paddingValues)) {
                    CameraMap(
                        cameras = state.cameras,
                        onCameraClick = onCameraClick,
                        modifier = Modifier.fillMaxSize()
                    )
                }
            }
        }
    }
}

@Composable
private fun CameraMap(
    cameras: List<Camera>,
    onCameraClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val cameraPositionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(SINGAPORE_CENTER, DEFAULT_ZOOM)
    }

    GoogleMap(
        modifier = modifier,
        cameraPositionState = cameraPositionState
    ) {
        cameras.forEach { camera ->
            Marker(
                state = MarkerState(
                    position = LatLng(camera.latitude, camera.longitude)
                ),
                title = "Camera ${camera.cameraId}",
                snippet = "Tap to view",
                onClick = {
                    onCameraClick(camera.cameraId)
                    false
                }
            )
        }
    }
}
