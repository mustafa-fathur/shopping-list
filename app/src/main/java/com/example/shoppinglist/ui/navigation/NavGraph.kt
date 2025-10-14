package com.example.shoppinglist.ui.navigation

import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.shoppinglist.ui.screens.ProfileScreen
import com.example.shoppinglist.ui.screens.SettingScreen
import com.example.shoppinglist.ui.screens.ShoppingListScreen
import com.example.shoppinglist.ui.screens.SplashScreen

@Composable
fun NavGraph() {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = "splash-screen"
    ) {
        val animationSpec = tween<Float>(durationMillis = 400)
        composable("splash-screen") {
            SplashScreen(navController = navController)
        }

        composable(
            "shopping-list",
            enterTransition = { fadeIn(animationSpec = animationSpec) },
            exitTransition = { fadeOut(animationSpec = animationSpec) },
            popEnterTransition = { fadeIn(animationSpec = animationSpec) },
            popExitTransition = { fadeOut(animationSpec = animationSpec) }
        ) {
            ShoppingListScreen(navController = navController)
        }

        composable(
            "settings",
            enterTransition = { fadeIn(animationSpec = animationSpec) },
            exitTransition = { fadeOut(animationSpec = animationSpec) },
            popEnterTransition = { fadeIn(animationSpec = animationSpec) },
            popExitTransition = { fadeOut(animationSpec = animationSpec) }
        ) {
            SettingScreen(navController = navController)
        }

        composable(
            "profile",
            enterTransition = { fadeIn(animationSpec = animationSpec) },
            exitTransition = { fadeOut(animationSpec = animationSpec) },
            popEnterTransition = { fadeIn(animationSpec = animationSpec) },
            popExitTransition = { fadeOut(animationSpec = animationSpec) }
        ) {
            ProfileScreen(navController = navController)
        }
    }
}