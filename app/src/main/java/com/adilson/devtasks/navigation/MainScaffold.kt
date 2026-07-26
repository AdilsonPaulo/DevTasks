package com.adilson.devtasks.navigation

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController

private val bottomBarRoutes = setOf(
    Routes.Home::class,
    Routes.Dashboard::class,
    Routes.Profile::class
)

@SuppressLint("RestrictedApi")
@Composable
fun MainScaffold(){
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination

    val showBottomBar = bottomBarRoutes.any { currentRoute?.hasRoute(it) == true }

    Scaffold(
        bottomBar = {
            if (showBottomBar){
                AppBottomBar(navController = navController)
            }
        }
    ) { padding ->
        Box(
            modifier = Modifier.padding(padding)
        ) {
            AppNavigation(navController = navController)
        }
    }
}