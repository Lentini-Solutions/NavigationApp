package com.example.jcnavigationapp.navigation.drawer

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarColors
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.navigation.NavOptionsBuilder
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.jcnavigationapp.R
import com.example.jcnavigationapp.navigation.Destination
import com.example.jcnavigationapp.navigation.bottom_nav.AppNavHost
import com.example.jcnavigationapp.ui.theme.Green100
import com.example.jcnavigationapp.ui.theme.Pink100
import com.example.jcnavigationapp.ui.theme.Typography
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DrawerView(
    modifier: Modifier = Modifier,
    drawerValue: DrawerValue = DrawerValue.Closed
){

    val scope = rememberCoroutineScope()
    val drawerState = rememberDrawerState(initialValue = drawerValue)
    val navController = rememberNavController()
    val defaultRoute = Destination.HOME
    val navStackEntry by navController.currentBackStackEntryAsState()

    val navOptionsBuilder: NavOptionsBuilder.() -> Unit = {
        popUpTo(navController.graph.id){
            inclusive = true
            saveState = true //save old state to not rebuilder
        }
        launchSingleTop = true // prevent destination repeat -replace route and restore old route
        restoreState = true // restore de state
    }

    ModalNavigationDrawer(
        drawerContent = {
            ModalDrawerSheet() {
                Column(modifier = modifier
                    .padding(dimensionResource(R.dimen.common_padding_default))
                    .verticalScroll(rememberScrollState())
                ) {
                    Text(
                        text = "Mauro Lentini",
                        style = Typography.titleLarge,
                        modifier = Modifier
                            .padding(horizontal = dimensionResource(R.dimen.common_padding_default))
                    )
                    Text(
                        text = "courses@ant.com",
                        style = Typography.bodyLarge,
                        modifier = Modifier
                            .padding(horizontal = dimensionResource(R.dimen.common_padding_default))
                    )
                    Spacer(Modifier
                        .height(dimensionResource(R.dimen.common_padding_default)))
                    HorizontalDivider()
                    Text(
                        text = stringResource(R.string.app_name),
                        modifier = Modifier
                            .padding(dimensionResource(R.dimen.common_padding_default)),
                        style = Typography.titleMedium
                    )
                    NavigationDrawerItem(
                        label = {
                            Text(text = stringResource(R.string.nav_home))
                        },
                        selected = navStackEntry?.destination?.route == Destination.HOME.route,
                        onClick = {
                            navController.navigate(
                                route = Destination.HOME.route,
                                navOptionsBuilder
                            )
                            scope.launch {
                                drawerState.close()
                            }
                        },
                        icon = {
                            Icon(
                                Destination.HOME.icon,
                                Destination.HOME.contentDescription)
                        }
                    )
                    NavigationDrawerItem(
                        label = {
                            Text(text = stringResource(R.string.nav_account))
                        },
                        selected = navStackEntry?.destination?.route == Destination.ACCOUNT.route,
                        onClick = {
                            navController.navigate(
                                route = Destination.ACCOUNT.route,
                                navOptionsBuilder
                            )
                            scope.launch {
                                drawerState.close()
                            }
                        },
                        icon = {
                            Icon(
                                Destination.ACCOUNT.icon,
                                Destination.ACCOUNT.contentDescription)
                        }
                    )
                    NavigationDrawerItem(
                        label = {
                            Text(text = stringResource(R.string.explore_home))
                        },
                        selected = navStackEntry?.destination?.route == Destination.EXPLORE.route,
                        onClick = {
                            navController.navigate(
                                route = Destination.EXPLORE.route,
                                navOptionsBuilder
                            )
                            scope.launch {
                                drawerState.close()
                            }
                        },
                        icon = {
                            Icon(
                                Destination.EXPLORE.icon,
                                Destination.EXPLORE.contentDescription)
                        }
                    )
                }
            }
        },
        drawerState = drawerState,
        //gesturesEnabled = false -> allowed or not slide show ModalDrawer Gesture
    ) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = {
                        Text(
                            text =  stringResource(R.string.app_name),
                            modifier = Modifier.fillMaxWidth(),
                            textAlign = TextAlign.Center
                        )
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = Color.Cyan,
                        titleContentColor = Color.Black
                    ),
                    navigationIcon = {
                        IconButton(onClick = {
                            scope.launch {
                                if(drawerState.isOpen){
                                    drawerState.close()
                                }else{
                                    drawerState.open()
                                }
                            }
                        }) {
                            Icon(Icons.Default.Menu, contentDescription = null)
                        }
                    }
                )
            }
        ) { innerPading ->
            AppNavHost(
                modifier = modifier.padding(innerPading),
                navController = navController,
                destination = defaultRoute
            )
        }
    }
}