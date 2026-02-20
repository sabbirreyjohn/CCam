package com.ccam.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.ccam.feature.cameras.navigation.CameraGridKey
import com.ccam.feature.cameras.navigation.cameraGridEntry
import com.ccam.feature.detail.navigation.CameraDetailKey
import com.ccam.feature.detail.navigation.cameraDetailEntry
import com.ccam.feature.favorites.navigation.FavoritesKey
import com.ccam.feature.favorites.navigation.favoritesEntry
import com.ccam.feature.map.navigation.MapKey
import com.ccam.feature.map.navigation.mapEntry

@Composable
fun CcamNavHost() {
    val camerasBackStack = rememberNavBackStack(CameraGridKey)
    val mapBackStack = rememberNavBackStack(MapKey)
    val favoritesBackStack = rememberNavBackStack(FavoritesKey)

    var selectedTab by remember { mutableIntStateOf(0) }

    val activeBackStack = when (selectedTab) {
        0 -> camerasBackStack
        1 -> mapBackStack
        2 -> favoritesBackStack
        else -> camerasBackStack
    }

    Scaffold(
        bottomBar = {
            CcamBottomBar(
                selectedTab = selectedTab,
                onTabSelected = { selectedTab = it }
            )
        }
    ) { paddingValues ->
        NavDisplay(
            backStack = activeBackStack,
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            onBack = { activeBackStack.removeLastOrNull() },
            entryProvider = entryProvider {
                cameraGridEntry(
                    onCameraClick = { cameraId ->
                        camerasBackStack.add(CameraDetailKey(cameraId))
                    }
                )
                cameraDetailEntry(
                    onBack = { activeBackStack.removeLastOrNull() }
                )
                mapEntry(
                    onCameraClick = { cameraId ->
                        mapBackStack.add(CameraDetailKey(cameraId))
                    }
                )
                favoritesEntry(
                    onCameraClick = { cameraId ->
                        favoritesBackStack.add(CameraDetailKey(cameraId))
                    }
                )
            }
        )
    }
}
