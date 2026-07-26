package com.adilson.devtasks.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.adilson.devtasks.features.auth.presentation.LoginScreen
import com.adilson.devtasks.features.auth.presentation.RegisterScreen
import com.adilson.devtasks.features.dashboard.presentation.DashboardScreen
import com.adilson.devtasks.features.tasks.presentation.home.presentation.HomeScreen
import com.adilson.devtasks.features.profile.presentation.ProfileScreen
import com.adilson.devtasks.features.splash.presentation.SplashScreen
import com.adilson.devtasks.features.tasks.presentation.TaskDetailScreen
import com.adilson.devtasks.features.tasks.presentation.TaskRegisterScreen

@Composable
fun AppNavigation(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Routes.Splash
    ) {
        composable<Routes.Splash> {
            SplashScreen(
                onNavigateToLogin = {
                    navController.navigate(Routes.Login) {
                        popUpTo(Routes.Splash) {
                            inclusive = true
                        }
                    }
                },
                onNavigateToHome = {
                    navController.navigate(Routes.Home) {
                        popUpTo(Routes.Splash) {
                            inclusive = true
                        }
                    }
                }
            )
        }

        composable<Routes.Login> {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate(Routes.Home) {
                        popUpTo(Routes.Login) {
                            inclusive = true
                        }
                    }
                },
                onNavigateToRegister = {
                    navController.navigate(Routes.Register)
                }
            )
        }

        composable<Routes.Register> {
            RegisterScreen(
                onRegisterSuccess = {
                    navController.navigate(Routes.Home) {
                        popUpTo(Routes.Login) {
                            inclusive = true
                        }
                    }
                },
            )
        }

        composable<Routes.Home> {
            HomeScreen(
                onTaskClick = { taskId ->
                    navController.navigate(Routes.DetailTask(taskId))
                },
                onRegisterTask = {
                    navController.navigate(Routes.RegisterTask)
                }
            )
        }

        composable<Routes.Dashboard>{
            DashboardScreen()
        }

        composable<Routes.Profile> { ProfileScreen() }

        composable<Routes.RegisterTask>{
            TaskRegisterScreen(
                onSave = { navController.popBackStack()}
            )
        }

        composable<Routes.DetailTask>{ backStackEntry ->
            val args = backStackEntry.toRoute<Routes.DetailTask>()
            TaskDetailScreen(
                taskId = args.taskId
            )
        }
    }

}