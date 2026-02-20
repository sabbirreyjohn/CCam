package com.ccam.core.ui.util

import java.time.OffsetDateTime
import java.time.format.DateTimeFormatter
import java.util.Locale

private val displayFormatter = DateTimeFormatter.ofPattern("d MMM yyyy, HH:mm:ss", Locale.ENGLISH)

fun formatTimestamp(raw: String): String = try {
    OffsetDateTime.parse(raw).format(displayFormatter)
} catch (_: Exception) {
    raw
}
