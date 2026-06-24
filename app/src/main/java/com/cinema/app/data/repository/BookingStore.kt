package com.cinema.app.data.repository

import com.cinema.app.data.model.Booking
import com.cinema.app.data.model.ShowTime
import javax.inject.Inject
import javax.inject.Singleton

/**
 * In-memory store to pass transient booking state between screens
 * without requiring Parcelable serialization through the NavArgs.
 * Cleared after the booking flow completes.
 */
@Singleton
class BookingStore @Inject constructor() {
    /** The show time selected on the MovieDetail screen */
    var currentShowTime: ShowTime? = null

    /** Populated by SeatSelectionViewModel after confirming the booking */
    var currentBooking: Booking? = null

    val mockBookings: List<Booking> = listOf(
        Booking(
            id = "B001",
            movie = com.cinema.app.data.model.Movie(
                id = "m1",
                title = "Mật Mã Tương Lai",
                genres = listOf("Viễn Tưởng", "Hành Động"),
                durationMinutes = 120,
                rating = 8.5f,
                description = "",
                posterColorTop = 0xFF880000.toLong(),
                posterColorBottom = 0xFF220000.toLong(),
                isNowPlaying = true,
                releaseDate = "2023-10-01",
                director = "",
                cast = emptyList(),
                posterUrl = "" // No url, use gradient fallback
            ),
            showTime = ShowTime(
                id = "s1",
                movieId = "m1",
                cinemaName = "CinePremiere Diamond Plaza",
                hall = "Screen 1",
                date = "24 Th10, 2023",
                time = "19:30",
                price = 120000.0,
                availableSeats = 10,
                totalSeats = 100
            ),
            selectedSeats = listOf(
                com.cinema.app.data.model.Seat("s1", 'H', 12, com.cinema.app.data.model.SeatType.REGULAR, com.cinema.app.data.model.SeatStatus.SELECTED),
                com.cinema.app.data.model.Seat("s2", 'H', 13, com.cinema.app.data.model.SeatType.REGULAR, com.cinema.app.data.model.SeatStatus.SELECTED)
            ),
            totalPrice = 240000.0,
            bookingCode = "A8B9C"
        ),
        Booking(
            id = "B002",
            movie = com.cinema.app.data.model.Movie(
                id = "m2",
                title = "Ám Ảnh Cuối Cùng",
                genres = listOf("Kinh Dị", "Tâm Lý"),
                durationMinutes = 105,
                rating = 7.8f,
                description = "",
                posterColorTop = 0xFF111111.toLong(),
                posterColorBottom = 0xFF000000.toLong(),
                isNowPlaying = false,
                releaseDate = "2023-10-15",
                director = "",
                cast = emptyList()
            ),
            showTime = ShowTime(
                id = "s2",
                movieId = "m2",
                cinemaName = "CinePremiere Landmark 81",
                hall = "Screen 3",
                date = "28 Th10, 2023",
                time = "21:45",
                price = 150000.0,
                availableSeats = 5,
                totalSeats = 100
            ),
            selectedSeats = listOf(
                com.cinema.app.data.model.Seat("s3", 'F', 5, com.cinema.app.data.model.SeatType.VIP, com.cinema.app.data.model.SeatStatus.SELECTED)
            ),
            totalPrice = 150000.0,
            bookingCode = "X7Y8Z"
        )
    )

    fun clear() {
        currentShowTime = null
        currentBooking = null
    }
}
