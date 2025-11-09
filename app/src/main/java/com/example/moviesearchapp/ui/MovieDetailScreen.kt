package com.example.moviesearchapp.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.moviesearchapp.viewmodel.MovieViewModel

@Composable
fun MovieDetailScreen(viewModel: MovieViewModel) {
    val movie by viewModel.selectedMovie  // This is a mutableStateOf<MovieDetail?>

    // Show loading if movie details are not yet fetched
    if (movie == null) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator()
        }
        return
    }

    // Display movie details
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(text = movie?.Title ?: "Unknown", style = MaterialTheme.typography.titleLarge)
        Spacer(modifier = Modifier.height(8.dp))

        AsyncImage(
            model = if (!movie?.Poster.isNullOrEmpty() && movie?.Poster != "N/A") movie?.Poster else "https://via.placeholder.com/300",
            contentDescription = movie?.Title ?: "Unknown",
            modifier = Modifier
                .fillMaxWidth()
                .height(300.dp)
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(text = "Year: ${movie?.Year ?: "N/A"}")
        Text(text = "Rated: ${movie?.Rated ?: "N/A"}")
        Text(text = "Director: ${movie?.Director ?: "N/A"}")
        Text(text = "Actors: ${movie?.Actors ?: "N/A"}")
        Text(text = "IMDB Rating: ${movie?.imdbRating ?: "N/A"}")
        Text(text = "BoxOffice: ${movie?.BoxOffice ?: "N/A"}")

        Spacer(modifier = Modifier.height(8.dp))
        Text(text = "Plot: ${movie?.Plot ?: "N/A"}")
    }
}