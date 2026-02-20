package com.ccam.feature.cameras.navigation

import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey
import com.ccam.feature.cameras.ui.CameraGridScreen
import kotlinx.serialization.Serializable

@Serializable
data object CameraGridKey : NavKey

fun EntryProviderScope<NavKey>.cameraGridEntry(
    onCameraClick: (String) -> Unit
) {
    entry<CameraGridKey> {
        CameraGridScreen(onCameraClick = onCameraClick)
    }
}
