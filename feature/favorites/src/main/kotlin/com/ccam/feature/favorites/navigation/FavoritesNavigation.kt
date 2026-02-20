package com.ccam.feature.favorites.navigation

import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey
import com.ccam.feature.favorites.ui.FavoritesScreen
import kotlinx.serialization.Serializable

@Serializable
data object FavoritesKey : NavKey

fun EntryProviderScope<NavKey>.favoritesEntry(
    onCameraClick: (String) -> Unit
) {
    entry<FavoritesKey> {
        FavoritesScreen(onCameraClick = onCameraClick)
    }
}
