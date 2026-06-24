package com.cinema.app.data.repository

import com.cinema.app.data.model.Booking
import com.cinema.app.data.model.Movie
import com.cinema.app.data.model.Seat
import com.cinema.app.data.model.ShowTime
import com.cinema.app.data.remote.FilmApiService
import com.cinema.app.data.remote.toMovie
import com.cinema.app.domain.repository.MovieRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Concrete implementation of [MovieRepository].
 * Fetches movies from the remote API and caches them.
 * Uses [FakeMovieDataSource] as fallback and for showtimes/seats logic not provided by the API.
 */
@Singleton
class MovieRepositoryImpl @Inject constructor(
    private val apiService: FilmApiService
) : MovieRepository {

    // Simple cache to avoid repeated network calls
    private var cachedMovies: List<Movie>? = null

    private suspend fun fetchMoviesIfNeed(): List<Movie> {
        android.util.Log.d("CinemaApp", "fetchMoviesIfNeed called")
        return cachedMovies ?: try {
            android.util.Log.d("CinemaApp", "calling apiService.getFilms()")
            val films = apiService.getFilms().map { it.toMovie() }
            android.util.Log.d("CinemaApp", "apiService returned ${films.size} films")
            cachedMovies = films
            films
        } catch (e: Exception) {
            android.util.Log.e("CinemaApp", "Error fetching", e)
            // Fallback to fake data if API fails
            cachedMovies ?: FakeMovieDataSource.movies
        }
    }

    override fun getNowPlayingMovies(): Flow<List<Movie>> = flow {
        android.util.Log.d("CinemaApp", "getNowPlayingMovies flow started")
        val movies = fetchMoviesIfNeed()
        android.util.Log.d("CinemaApp", "getNowPlayingMovies fetch complete")
        emit(movies.filter { it.isNowPlaying })
    }

    override fun getUpcomingMovies(): Flow<List<Movie>> = flow {
        android.util.Log.d("CinemaApp", "getUpcomingMovies flow started")
        val movies = fetchMoviesIfNeed()
        android.util.Log.d("CinemaApp", "getUpcomingMovies fetch complete")
        emit(movies.filter { !it.isNowPlaying })
    }

    override fun getMovieById(id: String): Flow<Movie?> = flow {
        val movies = fetchMoviesIfNeed()
        emit(movies.find { it.id == id })
    }

    override fun getShowTimes(movieId: String): Flow<List<ShowTime>> = flow {
        delay(400)
        emit(FakeMovieDataSource.getShowTimes(movieId))
    }

    override fun getSeatLayout(showTimeId: String): Flow<List<Seat>> = flow {
        delay(400)
        emit(FakeMovieDataSource.getSeatLayout(showTimeId))
    }

    override suspend fun bookTicket(booking: Booking): Result<Booking> {
        delay(1200) // Simulate server response
        return Result.success(booking)
    }
}
