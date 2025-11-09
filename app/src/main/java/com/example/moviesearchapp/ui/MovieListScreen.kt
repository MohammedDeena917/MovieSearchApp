package com.example.moviesearchapp.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.moviesearchapp.model.Movie
import com.example.moviesearchapp.viewmodel.MovieViewModel

@Composable
fun MovieListScreen(navController: NavController, viewModel: MovieViewModel) {

    var searchText by remember { mutableStateOf("") }
    val movies = viewModel.movies
    val isLoading by viewModel.isLoading
    val errorMessage by viewModel.errorMessage

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {

        OutlinedTextField(
            value = searchText,
            onValueChange = { searchText = it },
            label = { Text("Search Movie") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = {
                if (searchText.isNotBlank()) {
                    viewModel.searchMovies(searchText)
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Search")
        }

        Spacer(modifier = Modifier.height(8.dp))

        if (isLoading) {
            CircularProgressIndicator()
        } else if (errorMessage.isNotEmpty()) {
            Text(text = errorMessage)
        } else {
            LazyColumn {
                items(movies) { movie ->
                    MovieItem(movie = movie) {
                        movie.imdbID?.let { id ->
                            viewModel.fetchMovieDetails(id)
                            navController.navigate("detail")
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun MovieItem(movie: Movie, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(vertical = 8.dp)
    ) {
        AsyncImage(
            model = if (!movie.Poster.isNullOrEmpty() && movie.Poster != "N/A") movie.Poster else "https://via.placeholder.com/150",
            contentDescription = movie.Title ?: "Unknown",
            modifier = Modifier.size(80.dp)
        )
        Spacer(modifier = Modifier.width(8.dp))
        Column {
            Text(text = movie.Title ?: "Unknown", style = MaterialTheme.typography.titleMedium)
            Text(text = movie.Year ?: "Unknown", style = MaterialTheme.typography.bodyMedium)
        }
    }
}
