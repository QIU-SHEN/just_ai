package com.just.app.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.Settings
import androidx.compose.ui.graphics.vector.ImageVector

sealed class Destination(
    val route: String,
    val label: String,
    val icon: ImageVector
) {
    data object Outline : Destination("outline", "Outline", Icons.AutoMirrored.Filled.List)
    data object Timetable : Destination("timetable", "TimeTable", Icons.Default.AccessTime)
    data object Settings : Destination("settings", "Settings", Icons.Default.Settings)
}

val bottomNavDestinations = listOf(
    Destination.Outline,
    Destination.Timetable,
    Destination.Settings
)
