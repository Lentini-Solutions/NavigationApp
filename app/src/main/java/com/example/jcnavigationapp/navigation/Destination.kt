package com.example.jcnavigationapp.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.ui.graphics.vector.ImageVector

enum class Destination(
    val route: String,
    val label: String,
    val icon: ImageVector,
    val contentDescription: String? = null
) {
    HOME(route = "nav_home", label = "Inicio", icon = Icons.Default.Home, contentDescription = "Home View"),
    ACCOUNT(route = "nav_account", label = "Perfil", icon = Icons.Default.Person, contentDescription = "Account View"),
    EXPLORE(route = "nav_explore", label = "Explorar", icon = Icons.Default.Search, contentDescription = "Explore View"),
}