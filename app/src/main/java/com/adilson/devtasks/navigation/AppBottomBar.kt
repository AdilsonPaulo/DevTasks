package com.adilson.devtasks.navigation

import android.annotation.SuppressLint
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavController
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState


enum class BottomNavItem(val route: Routes, val label: String, val icon: ImageVector){
    HOME(Routes.Home, "Home", Icons.Default.Home),
    DASHBOARD(Routes.Dashboard, "DashBoard", Icons.Default.BarChart),
    PROFILE(Routes.Profile, "Profile", Icons.Default.Person)
}

@SuppressLint("RestrictedApi")
@Composable
fun AppBottomBar(navController: NavHostController){
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = backStackEntry?.destination

    NavigationBar {
        for (item in BottomNavItem.entries) {
            NavigationBarItem(
                selected = currentDestination?.hasRoute(item.route::class) == true,
                onClick = {
                    navController.navigate(item.route) {
                        popUpTo(navController.graph.findStartDestination().id) {
                            saveState = true
                        }
                        launchSingleTop = true
                        restoreState = true
                    }
                },
                icon = {
                    Icon(item.icon,
                        contentDescription = item.label)
                       },
                label = {
                    Text(item.label,
                        style = MaterialTheme.typography.labelSmall)
                        },
            )
        }
    }
}