package com.cinema.app.data.remote

import com.google.gson.annotations.SerializedName

/**
 * DTO (Data Transfer Object) matching the JSON structure from:
 * https://69a91d2e32e2d46caf453be0.mockapi.io/apifilm
 */
data class ApiFilm(
    @SerializedName("id")           val id: String,
    @SerializedName("movie_name")   val movieName: String,
    @SerializedName("duration")     val duration: Int,
    @SerializedName("release_date") val releaseDate: String,
    @SerializedName("posterUrl")    val posterUrl: String,
    @SerializedName("genre")        val genre: String,
    @SerializedName("description")  val description: String
)
