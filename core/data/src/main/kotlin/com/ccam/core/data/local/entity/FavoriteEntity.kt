package com.ccam.core.data.local.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity(
    tableName = "favorites",
    foreignKeys = [
        ForeignKey(
            entity = CameraEntity::class,
            parentColumns = ["camera_id"],
            childColumns = ["camera_id"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class FavoriteEntity(
    @PrimaryKey
    @ColumnInfo(name = "camera_id")
    val cameraId: String,

    @ColumnInfo(name = "added_at")
    val addedAt: Long
)
