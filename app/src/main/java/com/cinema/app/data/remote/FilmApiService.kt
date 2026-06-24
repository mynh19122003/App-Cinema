package com.cinema.app.data.remote

import retrofit2.http.GET

/**
 * Retrofit service interface for the CinePremiere film API.
 */
interface FilmApiService {
    @GET("apifilm")
    suspend fun getFilms(): List<ApiFilm>
}
