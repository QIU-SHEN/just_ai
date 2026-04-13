package com.just.app.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.just.app.feature.outline.OutlineScreen
import com.just.app.feature.settings.SettingsScreen
import com.just.app.feature.timetable.TimetableScreen

@Composable
fun JustNavHost(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = Destination.Outline.route,
        modifier = modifier
    ) {
        composable(Destination.Outline.route) {
            OutlineScreen()
        }
        composable(Destination.Timetable.route) {
            TimetableScreen()
        }
        composable(Destination.Settings.route) {
            SettingsScreen()
        }
    }
}
