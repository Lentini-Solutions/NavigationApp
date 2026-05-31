package com.example.jcnavigationapp.navigation.bottom_nav

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.jcnavigationapp.navigation.Destination
import com.example.jcnavigationapp.screens.AccountView
import com.example.jcnavigationapp.screens.ExploreView
import com.example.jcnavigationapp.screens.HomeView

@Composable
fun AppNavHost(
    modifier: Modifier = Modifier,
    navController: NavHostController,
    destination: Destination = Destination.HOME
){
    NavHost(navController = navController, startDestination = destination.route) {
        Destination.entries.forEach { destination ->
            composable(destination.route){
                when(destination){
                    Destination.HOME -> HomeView(modifier)
                    Destination.ACCOUNT -> AccountView(modifier)
                    Destination.EXPLORE -> ExploreView(modifier)
                }
            }
        }
    }
}