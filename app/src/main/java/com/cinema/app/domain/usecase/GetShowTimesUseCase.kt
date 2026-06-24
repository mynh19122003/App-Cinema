package com.cinema.app.domain.usecase

import com.cinema.app.data.model.Seat
import com.cinema.app.data.model.ShowTime
import com.cinema.app.domain.repository.MovieRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

/** Returns available show times for a given movie. */
class GetShowTimesUseCase @Inject constructor(
    private val repository: MovieRepository
) {
    operator fun invoke(movieId: String): Flow<List<ShowTime>> = repository.getShowTimes(movieId)
}

/** Returns the seat layout (grid) for a specific show time. */
class GetSeatLayoutUseCase @Inject constructor(
    private val repository: MovieRepository
) {
    operator fun invoke(showTimeId: String): Flow<List<Seat>> = repository.getSeatLayout(showTimeId)
}
