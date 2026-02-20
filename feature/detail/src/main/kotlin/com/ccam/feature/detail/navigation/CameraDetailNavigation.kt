package com.ccam.feature.detail.navigation

import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey
import com.ccam.feature.detail.ui.CameraDetailScreen
import kotlinx.serialization.Serializable

@Serializable
data class CameraDetailKey(val cameraId: String) : NavKey

fun EntryProviderScope<NavKey>.cameraDetailEntry(
    onBack: () -> Unit
) {
    entry<CameraDetailKey> { key ->
        CameraDetailScreen(
            cameraId = key.cameraId,
            onBack = onBack
        )
    }
}
