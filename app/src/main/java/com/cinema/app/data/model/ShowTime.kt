package com.cinema.app.data.model

/**
 * Represents a single screening slot for a movie.
 */
data class ShowTime(
    val id: String,
    val movieId: String,
    val cinemaName: String,
    val hall: String,
    val date: String,
    val time: String,
    val price: Double,
    val availableSeats: Int,
    val totalSeats: Int
) {
    /** Format price as "90.000đ" */
    val priceFormatted: String
        get() = "${price.toLong().toString().chunked(3).joinToString(".")}\u0111"

    val isSoldOut: Boolean get() = availableSeats == 0

    val occupancyPercent: Float get() = 1f - (availableSeats.toFloat() / totalSeats)
}
