package com.ccam.feature.map.navigation

import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey
import com.ccam.feature.map.ui.MapScreen
import kotlinx.serialization.Serializable

@Serializable
data object MapKey : NavKey

fun EntryProviderScope<NavKey>.mapEntry(
    onCameraClick: (String) -> Unit
) {
    entry<MapKey> {
        MapScreen(onCameraClick = onCameraClick)
    }
}
