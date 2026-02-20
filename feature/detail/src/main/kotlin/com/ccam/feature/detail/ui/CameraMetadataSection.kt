package com.ccam.feature.detail.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.AspectRatio
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.ccam.core.domain.model.Camera
import com.ccam.core.ui.util.formatTimestamp
import com.ccam.core.ui.util.locationNameFor

@Composable
fun CameraMetadataSection(
    camera: Camera,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Text(
            text = locationNameFor(camera.cameraId),
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier.padding(bottom = 12.dp)
        )

        MetadataRow(
            icon = { Icon(Icons.Filled.LocationOn, contentDescription = null) },
            label = "Location",
            value = "%.5f, %.5f".format(camera.latitude, camera.longitude)
        )
        Spacer(modifier = Modifier.height(8.dp))

        MetadataRow(
            icon = { Icon(Icons.Filled.AspectRatio, contentDescription = null) },
            label = "Resolution",
            value = "${camera.imageWidth} × ${camera.imageHeight}"
        )
        Spacer(modifier = Modifier.height(8.dp))

        MetadataRow(
            icon = { Icon(Icons.Filled.Schedule, contentDescription = null) },
            label = "Last updated",
            value = formatTimestamp(camera.timestamp)
        )
    }
}

@Composable
private fun MetadataRow(
    icon: @Composable () -> Unit,
    label: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        icon()
        Column(modifier = Modifier.padding(start = 12.dp)) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                text = value,
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}
