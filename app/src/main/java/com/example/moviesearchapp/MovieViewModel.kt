package com.example.moviesearchapp.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.moviesearchapp.model.Movie
import com.example.moviesearchapp.model.MovieDetail
import com.example.moviesearchapp.network.ApiService
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class MovieViewModel : ViewModel() {

    val movies = mutableStateListOf<Movie>()
    val isLoading = mutableStateOf(false)
    val errorMessage = mutableStateOf("")
    val selectedMovie = mutableStateOf<MovieDetail?>(null)

    private val api: ApiService = Retrofit.Builder()
        .baseUrl("https://www.omdbapi.com")
        .addConverterFactory(GsonConverterFactory.create())
        .build()
        .create(ApiService::class.java)

    fun searchMovies(query: String) {
        if (query.isBlank()) return
        isLoading.value = true
        errorMessage.value = ""
        viewModelScope.launch {
            try {
                val response = api.searchMovies(query)
                movies.clear()
                response.Search?.let { movies.addAll(it) }
                if (response.Search.isNullOrEmpty()) {
                    errorMessage.value = "No results found"
                }
            } catch (e: Exception) {
                errorMessage.value = "Error: ${e.localizedMessage ?: "Unknown"}"
            } finally {
                isLoading.value = false
            }
        }
    }

    fun fetchMovieDetails(imdbID: String) {
        viewModelScope.launch {
            try {
                val details = api.getMovieDetails(imdbID)
                selectedMovie.value = details
            } catch (e: Exception) {
                errorMessage.value = "Failed to load details"
            }
        }
    }
}
