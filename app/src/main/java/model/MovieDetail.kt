package com.example.moviesearchapp.model

import com.google.gson.annotations.SerializedName

data class MovieDetail(
    @SerializedName("Title") val Title: String?,
    @SerializedName("Year") val Year: String?,
    @SerializedName("Rated") val Rated: String?,
    @SerializedName("Released") val Released: String?,
    @SerializedName("Runtime") val Runtime: String?,
    @SerializedName("Genre") val Genre: String?,
    @SerializedName("Director") val Director: String?,
    @SerializedName("Writer") val Writer: String?,
    @SerializedName("Actors") val Actors: String?,
    @SerializedName("Plot") val Plot: String?,
    @SerializedName("Language") val Language: String?,
    @SerializedName("Country") val Country: String?,
    @SerializedName("Awards") val Awards: String?,
    @SerializedName("Poster") val Poster: String?,
    @SerializedName("imdbRating") val imdbRating: String?,
    @SerializedName("imdbID") val imdbID: String?,
    @SerializedName("BoxOffice") val BoxOffice: String?,
    @SerializedName("Type") val Type: String?
)
