package com.example.ecoagent

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import com.example.ecoagent.data.AppRoute
import com.example.ecoagent.navigation.AppNavigator
import com.example.ecoagent.ui.screens.BottomTabIcon
import com.example.ecoagent.ui.screens.CommunityScreen
import com.example.ecoagent.ui.screens.ContactScreen
import com.example.ecoagent.ui.screens.EcoScreen
import com.example.ecoagent.ui.screens.EventsScreen
import com.example.ecoagent.ui.screens.GreenLifeScreen
import com.example.ecoagent.ui.screens.HomeScreen
import com.example.ecoagent.ui.screens.MyPageScreen
import com.example.ecoagent.ui.screens.NewsScreen
import com.example.ecoagent.ui.screens.ReportScreen
import com.example.ecoagent.ui.theme.EcoAgentTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            EcoAgentTheme {
                EcoAgentApp()
            }
        }
    }
}

@Composable
fun EcoAgentApp() {
    val navigator = remember { AppNavigator() }
    val bottomTabs = listOf(
        AppRoute.HOME,
        AppRoute.NEWS,
        AppRoute.ECO,
        AppRoute.COMMUNITY,
        AppRoute.MY_PAGE
    )

    Scaffold(
        bottomBar = {
            NavigationBar {
                bottomTabs.forEach { route ->
                    NavigationBarItem(
                        selected = navigator.currentRoute == route,
                        onClick = { navigator.navigate(route) },
                        icon = { BottomTabIcon(route) },
                        label = { Text(route.title) }
                    )
                }
            }
        }
    ) { innerPadding ->
        androidx.compose.foundation.layout.Box(Modifier.padding(innerPadding)) {
            when (navigator.currentRoute) {
                AppRoute.HOME -> HomeScreen(navigator::navigate)
                AppRoute.NEWS -> NewsScreen()
                AppRoute.ECO -> EcoScreen(navigator::navigate)
                AppRoute.GREEN_LIFE -> GreenLifeScreen()
                AppRoute.COMMUNITY -> CommunityScreen()
                AppRoute.EVENTS -> EventsScreen()
                AppRoute.CONTACT -> ContactScreen()
                AppRoute.REPORT -> ReportScreen()
                AppRoute.MY_PAGE -> MyPageScreen()
            }
        }
    }
}
