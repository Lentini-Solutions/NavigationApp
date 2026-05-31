package com.example.jcnavigationapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.jcnavigationapp.navigation.bottom_sheets.BottomSheetView
import com.example.jcnavigationapp.navigation.drawer.DrawerView
import com.example.jcnavigationapp.navigationbar.NavigationBarView
import com.example.jcnavigationapp.screens.HomeView
import com.example.jcnavigationapp.ui.theme.JCNavigationAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            JCNavigationAppTheme {
                //NavigationBarView()
                //DrawerView()
                BottomSheetView()
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    JCNavigationAppTheme {

    }
}