package com.cinema.app.domain.repository

import com.cinema.app.data.model.Booking
import com.cinema.app.data.model.Movie
import com.cinema.app.data.model.Seat
import com.cinema.app.data.model.ShowTime
import kotlinx.coroutines.flow.Flow

/**
 * Contract for movie data access. Implemented by MovieRepositoryImpl.
 * Using Flow for reactive data streams.
 */
interface MovieRepository {
    fun getNowPlayingMovies(): Flow<List<Movie>>
    fun getUpcomingMovies(): Flow<List<Movie>>
    fun getMovieById(id: String): Flow<Movie?>
    fun getShowTimes(movieId: String): Flow<List<ShowTime>>
    fun getSeatLayout(showTimeId: String): Flow<List<Seat>>
    suspend fun bookTicket(booking: Booking): Result<Booking>
}
