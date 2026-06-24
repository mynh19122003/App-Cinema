package com.cinema.app.domain.usecase

import com.cinema.app.data.model.Movie
import com.cinema.app.domain.repository.MovieRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

/** Fetches a single movie by ID for the detail screen. */
class GetMovieDetailUseCase @Inject constructor(
    private val repository: MovieRepository
) {
    operator fun invoke(movieId: String): Flow<Movie?> = repository.getMovieById(movieId)
}
