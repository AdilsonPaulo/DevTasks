package com.adilson.devtasks.features.tasks.presentation.home.presentation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

@Composable
fun HomeScreen(
    onTaskClick: (taskId: String) -> Unit,
    onRegisterTask: () -> Unit
){
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ){
        Text(
            text = "Home",
            style = MaterialTheme.typography.headlineMedium
        )

        Button(
            onClick = onRegisterTask
        ) {
            Text(
                text = "Registrar Tarefa"
            )
        }
    }
}