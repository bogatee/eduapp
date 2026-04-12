// EduApp - Educational Maths Quiz for primary school students
// Created for CP5307 Assignment 3
@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.eduapp

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import androidx.room.Room
import com.example.eduapp.database.AppDatabase
import com.example.eduapp.screen.GameScreen
import com.example.eduapp.screen.LandingScreen
import com.example.eduapp.screen.ScoreScreen
import com.example.eduapp.screen.SettingScreen
import com.example.eduapp.screen.TestDBScreen
import com.example.eduapp.ui.theme.EduAppTheme
import com.example.eduapp.viewmodel.AppViewModel
import com.example.eduapp.viewmodel.AppViewModelFactory
import java.net.URLDecoder
import java.nio.charset.StandardCharsets

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val currentContext = applicationContext
        setContent {
            EduAppTheme {
                AppNav(currentContext)
            }
        }
    }
}

@Composable
fun AppNav(currentContext: Context) {
    // obtain navController
    val navController = rememberNavController()

    // DATABASE setup
    val db = Room.databaseBuilder(
        currentContext,
        AppDatabase::class.java,
        "app_db"
    )
        .fallbackToDestructiveMigration()
        .build()

    // VIEWMODEL with factory
    val viewModel: AppViewModel = viewModel(
        factory = AppViewModelFactory(db.appDao())
    )

    // set navHost and the routes
    NavHost(navController, startDestination = "landing") {

        // define the home route (landing)
        composable("landing") {
            LandingScreen(navController)
        }

        // define the game route with parameters
        composable(
            route = "game/{level}/{username}",
            arguments = listOf(
                navArgument("level") { type = NavType.StringType },
                navArgument("username") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val level = backStackEntry.arguments?.getString("level") ?: "1"
            val rawUsername = backStackEntry.arguments?.getString("username") ?: "Player"
            val username = URLDecoder.decode(rawUsername, StandardCharsets.UTF_8.toString())

            GameScreen(
                currentContext = currentContext,
                navController = navController,
                viewModel = viewModel,
                level = level,
                username = username
            )
        }

        // define the setting route
        composable("setting") {
            SettingScreen(
                navController = navController,
                viewModel = viewModel
            )
        }

        // define the score route
        composable("score") {
            ScoreScreen(
                currentContext = currentContext,
                navController = navController,
                viewModel = viewModel
            )
        }

        // define the testDB route (for debugging)
        composable("testDB") {
            TestDBScreen(currentContext)
        }
    }
}