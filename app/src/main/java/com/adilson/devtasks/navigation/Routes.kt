package com.adilson.devtasks.navigation

import kotlinx.serialization.Serializable

sealed interface Routes{

    @Serializable
    data object Splash : Routes

    @Serializable
    data object Login : Routes

    @Serializable
    data object Register : Routes

    @Serializable
    data object Home : Routes

    @Serializable
    data object Profile : Routes

    @Serializable
    data object Dashboard : Routes

    @Serializable
    data object RegisterTask : Routes

    @Serializable
    data class DetailTask(val taskId: String) : Routes
}