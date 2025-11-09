package com.example.moviesearchapp

import com.example.moviesearchapp.api.RetrofitInstance

class MovieRepository {
    private val apiKey = "YOUR_API_KEY" // Replace with your OMDb key

    suspend fun searchMovies(query: String) =
        RetrofitInstance.api.searchMovies(query, apiKey)

    suspend fun getMovieDetails(imdbId: String) =
        RetrofitInstance.api.getMovieDetails(imdbId, apiKey)
}
