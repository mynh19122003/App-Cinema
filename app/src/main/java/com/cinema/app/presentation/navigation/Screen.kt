package com.cinema.app.presentation.navigation

/**
 * Sealed class defining all navigation destinations in the Cinema app.
 * Each object holds the route template; use createRoute() for parameterized navigation.
 */
sealed class Screen(val route: String) {

    /** Main movie listing screen */
    object Home : Screen("home")

    /** Movie detail with description, cast, and show time selection */
    object MovieDetail : Screen("movie_detail/{movieId}") {
        fun createRoute(movieId: String) = "movie_detail/$movieId"
        const val ARG_MOVIE_ID = "movieId"
    }

    /** Seat selection screen for a chosen show time */
    object SeatSelection : Screen("seat_selection/{movieId}/{showTimeId}") {
        fun createRoute(movieId: String, showTimeId: String) =
            "seat_selection/$movieId/$showTimeId"
        const val ARG_MOVIE_ID    = "movieId"
        const val ARG_SHOWTIME_ID = "showTimeId"
    }

    /** Final confirmation + booking code screen */
    object BookingConfirmation : Screen("booking_confirmation")
}
