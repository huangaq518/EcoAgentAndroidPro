package com.example.ecoagent.navigation

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.example.ecoagent.data.AppRoute

class AppNavigator(initialRoute: AppRoute = AppRoute.HOME) {
    var currentRoute by mutableStateOf(initialRoute)
        private set

    fun navigate(route: AppRoute) {
        currentRoute = route
    }
}
