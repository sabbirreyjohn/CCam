package com.ccam.feature.map.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.BorderStroke
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.AsyncImage
import com.ccam.core.domain.model.Camera
import com.ccam.core.ui.components.ErrorScreen
import com.ccam.core.ui.components.LoadingScreen
import com.ccam.core.ui.util.locationNameFor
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
                Column(
                    modifier = Modifier
                        .padding(paddingValues)
                        .fillMaxSize()
                ) {
                    // Map — takes all remaining vertical space
                    CameraMap(
                        cameras = state.cameras,
                        onMarkerSelect = viewModel::selectCamera,
                        modifier = Modifier.weight(1f)
                    )

                    // Carousel header
                    Text(
                        text = "Traffic Cameras",
                        style = MaterialTheme.typography.titleSmall,
                        modifier = Modifier.padding(start = 16.dp, top = 12.dp, bottom = 6.dp)
                    )

                    // Horizontal camera carousel
                    val listState = rememberLazyListState()
                    val selectedIndex = state.cameras.indexOfFirst { it.cameraId == state.selectedCameraId }
                    LaunchedEffect(state.selectedCameraId) {
                        if (selectedIndex >= 0) listState.animateScrollToItem(selectedIndex)
                    }

                    LazyRow(
                        state = listState,
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        modifier = Modifier.height(120.dp)
                    ) {
                        items(state.cameras, key = { it.cameraId }) { camera ->
                            CameraCarouselCard(
                                camera = camera,
                                isSelected = camera.cameraId == state.selectedCameraId,
                                onClick = { onCameraClick(camera.cameraId) }
                            )
                        }
                    }
                    Spacer(Modifier.height(8.dp))
                }
            }
        }
    }
}

@Composable
private fun CameraMap(
    cameras: List<Camera>,
    onMarkerSelect: (String) -> Unit,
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
                title = locationNameFor(camera.cameraId),
                snippet = "Tap to view details",
                onClick = {
                    onMarkerSelect(camera.cameraId)
                    false
                }
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun CameraCarouselCard(
    camera: Camera,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    val borderColor = if (isSelected) MaterialTheme.colorScheme.primary else Color.Transparent
    Card(
        onClick = onClick,
        modifier = Modifier
            .width(160.dp)
            .fillMaxHeight(),
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(2.dp, borderColor),
        elevation = CardDefaults.cardElevation(if (isSelected) 6.dp else 2.dp)
    ) {
        Box {
            AsyncImage(
                model = camera.imageUrl,
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            0.4f to Color.Transparent,
                            1f to Color.Black.copy(alpha = 0.7f)
                        )
                    )
            )
            Text(
                text = locationNameFor(camera.cameraId),
                style = MaterialTheme.typography.labelSmall,
                color = Color.White,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(8.dp)
            )
        }
    }
}
