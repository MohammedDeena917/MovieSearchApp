package com.example.moviesearchapp.network

import com.example.moviesearchapp.model.Movie
import com.example.moviesearchapp.model.MovieDetail
import retrofit2.http.GET
import retrofit2.http.Query

data class MovieResponse(
    val Search: List<Movie>?,
    val totalResults: String?,
    val Response: String?
)

interface ApiService {

    @GET("/")
    suspend fun searchMovies(
        @Query("s") query: String,
        @Query("apikey") apiKey: String = "21c1341d"
    ): MovieResponse

    @GET("/")
    suspend fun getMovieDetails(
        @Query("i") imdbID: String,
        @Query("apikey") apiKey: String = "21c1341d"
    ): MovieDetail
}
