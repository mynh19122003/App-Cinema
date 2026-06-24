package com.cinema.app.domain.usecase

import com.cinema.app.data.model.Booking
import com.cinema.app.data.repository.BookingStore
import javax.inject.Inject

class GetTicketHistoryUseCase @Inject constructor(
    private val bookingStore: BookingStore
) {
    operator fun invoke(): List<Booking> {
        return bookingStore.mockBookings
    }
}
