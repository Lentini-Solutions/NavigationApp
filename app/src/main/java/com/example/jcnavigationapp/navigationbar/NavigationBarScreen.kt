package com.example.jcnavigationapp.navigationbar

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarDefaults
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.rememberNavController
import com.example.jcnavigationapp.navigation.bottom_nav.AppNavHost
import com.example.jcnavigationapp.navigation.Destination

@Preview(showSystemUi = true)
@Composable
fun PreviewNav(){
    NavigationBarView(Modifier.padding(top = 24.dp))
}

@Composable
fun NavigationBarView(modifier: Modifier = Modifier){

    val navController = rememberNavController()
    val defaultRoute = Destination.HOME
    var selectedDestination by rememberSaveable { mutableIntStateOf(defaultRoute.ordinal) }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        bottomBar = {
            NavigationBar(windowInsets = NavigationBarDefaults.windowInsets) {
                Destination.entries.forEachIndexed { index, destination ->
                    NavigationBarItem(
                        selected = selectedDestination == index,
                        onClick = {
                            navController.navigate(route = destination.route)
                            selectedDestination = index
                        },
                        icon = {
                            Icon(destination.icon, destination.contentDescription)
                        },
                        label = {
                            Text(text = destination.label)
                        }
                    )
                }
            }
        }
    ) { innerPading ->
        AppNavHost(
            modifier = Modifier.padding(innerPading),
            navController = navController,
            destination = defaultRoute
        )
    }


}