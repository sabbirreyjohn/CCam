package com.ccam.core.data.mapper

import com.ccam.core.data.local.entity.CameraEntity
import com.ccam.core.domain.model.Camera
import com.ccam.core.network.model.CameraDto

fun CameraDto.toEntity(cachedAt: Long = System.currentTimeMillis()): CameraEntity =
    CameraEntity(
        cameraId = cameraId,
        imageUrl = image,
        latitude = location.latitude,
        longitude = location.longitude,
        timestamp = timestamp,
        imageWidth = imageMetadata.width,
        imageHeight = imageMetadata.height,
        md5 = imageMetadata.md5,
        cachedAt = cachedAt
    )

fun CameraEntity.toDomain(isFavorite: Boolean = false): Camera =
    Camera(
        cameraId = cameraId,
        imageUrl = imageUrl,
        latitude = latitude,
        longitude = longitude,
        timestamp = timestamp,
        imageWidth = imageWidth,
        imageHeight = imageHeight,
        md5 = md5,
        isFavorite = isFavorite
    )
