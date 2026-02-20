package com.ccam.core.network.api

import com.ccam.core.network.model.TrafficImagesResponse
import retrofit2.http.GET

interface TrafficCameraApiService {
    @GET("v1/transport/traffic-images")
    suspend fun getTrafficImages(): TrafficImagesResponse
}
