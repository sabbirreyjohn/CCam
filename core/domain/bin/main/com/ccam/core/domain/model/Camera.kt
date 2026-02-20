package com.ccam.core.domain.model

data class Camera(
    val cameraId: String,
    val imageUrl: String,
    val latitude: Double,
    val longitude: Double,
    val timestamp: String,
    val imageWidth: Int,
    val imageHeight: Int,
    val md5: String,
    val isFavorite: Boolean = false
)
