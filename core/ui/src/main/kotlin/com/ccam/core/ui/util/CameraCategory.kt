package com.ccam.core.ui.util

enum class CameraCategory(val label: String) {
    ALL("All"),
    ECP("ECP"),
    PIE("PIE"),
    CTE("CTE"),
    AYE("AYE"),
    BKE("Woodlands"),
    CHANGI("Changi"),
    TPE("TPE"),
    KPE("KPE"),
    YISHUN("Yishun");

    fun matches(cameraId: String): Boolean {
        val id = cameraId.toIntOrNull() ?: return false
        return when (this) {
            ALL     -> true
            ECP     -> id in listOf(3702, 3704, 3705, 3793, 3795, 4703, 4704, 4705, 4708, 4709)
            PIE     -> id in 6701..6716
            CTE     -> id in 7791..7798
            AYE     -> id in 2701..2708 || id in listOf(1705, 1706, 1707)
            BKE     -> id in 1001..1006
            CHANGI  -> id in listOf(4701, 4702, 4707, 4710, 4712, 4714, 4716)
            TPE     -> id in 5794..5799 || id in 8701..8706
            KPE     -> id in 9701..9706
            YISHUN  -> id in 1501..1505
        }
    }
}
