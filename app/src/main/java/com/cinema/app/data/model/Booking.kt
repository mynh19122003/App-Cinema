package com.cinema.app.data.model

/**
 * Represents a confirmed cinema ticket booking.
 */
data class Booking(
    val id: String,
    val movie: Movie,
    val showTime: ShowTime,
    val selectedSeats: List<Seat>,
    val totalPrice: Double,
    val bookingCode: String,
    val customerName: String = "Khách hàng"
) {
    /** e.g. "A3, B5, B6" */
    val seatLabels: String get() = selectedSeats.joinToString(", ") { it.label }

    /** Formatted total price */
    val totalPriceFormatted: String
        get() = "${totalPrice.toLong().toString()
            .reversed().chunked(3).joinToString(".").reversed()}\u0111"
}
