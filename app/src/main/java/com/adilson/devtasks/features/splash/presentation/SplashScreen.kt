package com.adilson.devtasks.features.splash.presentation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel

@Composable
fun SplashScreen(
    viewModel: SplashViewModel = hiltViewModel(),
    onNavigateToLogin: () -> Unit,
    onNavigateToHome: () -> Unit
){
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center,
    ){
        Text(
            text = "Splash",
            style = MaterialTheme.typography.headlineMedium
        )
        Button(
            onClick = onNavigateToHome
        ) {
            Text(
                text = "Home"
            )
        }

        Button(
            onClick = onNavigateToHome
        ) {
            Text(
                text = "Login"
            )
        }
    }
}