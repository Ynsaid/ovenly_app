package com.example.ovenlyapp

import com.example.ovenlyapp.screens.ConfirmNumberScreen
import com.example.ovenlyapp.screens.DetailsScreen
import com.example.ovenlyapp.screens.LoginScreen
import com.example.ovenlyapp.screens.MainScreen
import com.example.ovenlyapp.screens.SettingsScreen
import com.example.ovenlyapp.screens.SignUpScreen
import com.example.ovenlyapp.screens.SplashScreen
import com.example.ovenlyapp.screens.StartScreen
import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.ovenlyapp.ui.theme.OvenlyAppTheme

class MainActivity : ComponentActivity() {
    @SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val navController = rememberNavController()
            OvenlyAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()
                ) {

                    NavHost(navController = navController, startDestination = Route.Splash){
                        composable(Route.Splash){ SplashScreen(navController) }
                        composable(Route.Start){ StartScreen(navController) }
                        composable(Route.Login){ LoginScreen(navController) }

                        composable(Route.Signup){ SignUpScreen(navController) }
                        composable(Route.ConfirmNumber){ ConfirmNumberScreen(navController) }
                        composable(Route.Main){ MainScreen(navController) }
                        composable(Route.Details){ DetailsScreen() }
                        composable(Route.Settings){ SettingsScreen(navController) }
                    }

                }
            }
        }
    }
}

