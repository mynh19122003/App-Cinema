package com.cinema.app.domain.usecase

import com.cinema.app.data.model.Booking
import com.cinema.app.domain.repository.MovieRepository
import javax.inject.Inject

/** Submits a booking request and returns the confirmed booking on success. */
class BookTicketUseCase @Inject constructor(
    private val repository: MovieRepository
) {
    suspend operator fun invoke(booking: Booking): Result<Booking> =
        repository.bookTicket(booking)
}
