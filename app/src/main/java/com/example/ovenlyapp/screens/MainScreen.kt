package com.example.ovenlyapp.screens

import androidx.annotation.DrawableRes
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.ovenlyapp.R
import com.example.ovenlyapp.Route
import com.example.ovenlyapp.components.FloatingBottomBar


@Composable
fun MainScreen() {

    val navController = rememberNavController()

    val navItems = listOf(
        Route.Home,
        "Explore",
        "Cart",
        "Favorites",
        Route.Settings
    )

    // Track the current destination
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route

    val selectedIndex = navItems.indexOf(currentRoute).coerceAtLeast(0)

    Scaffold(
        bottomBar = {
            FloatingBottomBar(
                selectedIndex = selectedIndex,
                onItemSelected = { index ->

                    val destination = navItems[index]

                    navController.navigate(destination) {
                        popUpTo(navController.graph.startDestinationId) {
                            saveState = true
                        }

                        launchSingleTop = true
                        restoreState = true
                    }
                }
            )
        }
    ) { innerPadding ->

        NavHost(
            navController = navController,
            startDestination = Route.Home,
            modifier = Modifier.padding(innerPadding)
        ) {

            composable(Route.Home) {
                HomeScreen(navController)
            }

            composable(Route.Login) {
                LoginScreen(navController = navController)
            }

            composable("Explore") {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = "Soon",
                            color = Color.Black,
                            fontSize = 24.sp,
                            fontFamily = FontFamily(
                                Font(R.font.poppins_bold)
                            )
                        )

                        Spacer(Modifier.width(8.dp))
                        PizzaLoadingAnimation()
                    }
                }
            }

            composable("Cart") {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = "Soon",
                            color = Color.Black,
                            fontSize = 24.sp,
                            fontFamily = FontFamily(
                                Font(R.font.poppins_bold)
                            )
                        )

                        Spacer(Modifier.width(8.dp))
                        PizzaLoadingAnimation()
                    }
                }
            }

            composable("Favorites") {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = "Soon",
                            color = Color.Black,
                            fontSize = 24.sp,
                            fontFamily = FontFamily(
                                Font(R.font.poppins_bold)
                            )
                        )

                        Spacer(Modifier.width(8.dp))
                        PizzaLoadingAnimation()
                    }
                }
            }

            composable(Route.Settings) {
                SettingsScreen(navController)
            }
        }
    }
}


sealed class BottomNavItem {
    data class VectorIcon(val icon: ImageVector) : BottomNavItem()
    data class DrawableIcon(@param:DrawableRes val resId: Int) : BottomNavItem()
}

@Composable
fun PizzaLoadingAnimation() {
    val infiniteTransition = rememberInfiniteTransition(label = "rotation")

    val rotation by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(1200, easing = LinearEasing)
        ),
        label = "rotationAnim"
    )

    // Keep it compact, not full screen
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ) {
        for (i in 0 until 3) {
            Image(
                painter = painterResource(id = R.drawable.pepperoni_pizza),
                contentDescription = "Pizza Slice",
                modifier = Modifier
                    .size(28.dp)
                    .graphicsLayer {
                        rotationZ = rotation + (i * 120) // Stagger slices
                    }
                    .padding(4.dp)
            )
        }
    }
}


