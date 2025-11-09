package com.example.moviesearchapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.moviesearchapp.ui.MovieDetailScreen
import com.example.moviesearchapp.ui.MovieListScreen
import com.example.moviesearchapp.viewmodel.MovieViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val navController = rememberNavController()
            val movieViewModel: MovieViewModel = viewModel()

            MaterialTheme {
                NavHost(navController = navController, startDestination = "list") {

                    composable("list") {
                        MovieListScreen(navController = navController, viewModel = movieViewModel)
                    }

                    composable("detail") {
                        MovieDetailScreen(viewModel = movieViewModel)
                    }
                }
            }
        }
    }
}
