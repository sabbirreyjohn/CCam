package com.ccam.core.network.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class TrafficImagesResponse(
    @SerialName("api_info") val apiInfo: ApiInfo,
    @SerialName("items") val items: List<TrafficItem>
)

@Serializable
data class ApiInfo(
    @SerialName("status") val status: String
)

@Serializable
data class TrafficItem(
    @SerialName("timestamp") val timestamp: String,
    @SerialName("cameras") val cameras: List<CameraDto>
)

@Serializable
data class CameraDto(
    @SerialName("camera_id") val cameraId: String,
    @SerialName("image") val image: String,
    @SerialName("location") val location: LocationDto,
    @SerialName("timestamp") val timestamp: String,
    @SerialName("image_metadata") val imageMetadata: ImageMetadataDto
)

@Serializable
data class LocationDto(
    @SerialName("latitude") val latitude: Double,
    @SerialName("longitude") val longitude: Double
)

@Serializable
data class ImageMetadataDto(
    @SerialName("height") val height: Int,
    @SerialName("width") val width: Int,
    @SerialName("md5") val md5: String
)
