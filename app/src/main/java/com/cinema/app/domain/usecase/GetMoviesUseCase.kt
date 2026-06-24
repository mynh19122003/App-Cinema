package com.cinema.app.domain.usecase

import com.cinema.app.data.model.Movie
import com.cinema.app.domain.repository.MovieRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

/** Returns a reactive stream of movies currently in theaters. */
class GetNowPlayingMoviesUseCase @Inject constructor(
    private val repository: MovieRepository
) {
    operator fun invoke(): Flow<List<Movie>> = repository.getNowPlayingMovies()
}

/** Returns a reactive stream of upcoming movies. */
class GetUpcomingMoviesUseCase @Inject constructor(
    private val repository: MovieRepository
) {
    operator fun invoke(): Flow<List<Movie>> = repository.getUpcomingMovies()
}
