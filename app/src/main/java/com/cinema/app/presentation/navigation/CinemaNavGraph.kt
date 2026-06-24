package com.cinema.app.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.cinema.app.presentation.screens.booking.SeatSelectionScreen
import com.cinema.app.presentation.screens.confirmation.BookingConfirmationScreen
import com.cinema.app.presentation.screens.detail.MovieDetailScreen
import com.cinema.app.presentation.screens.home.HomeScreen

/**
 * Root navigation graph for the Cinema app.
 * Single NavController manages all screen transitions.
 */
@Composable
fun CinemaNavGraph() {
    val navController = rememberNavController()

    NavHost(
        navController    = navController,
        startDestination = Screen.Home.route
    ) {
        // ── Home ────────────────────────────────────────────────
        composable(Screen.Home.route) {
            HomeScreen(
                onMovieClick = { movieId ->
                    navController.navigate(Screen.MovieDetail.createRoute(movieId))
                }
            )
        }

        // ── Movie Detail ─────────────────────────────────────────
        composable(
            route = Screen.MovieDetail.route,
            arguments = listOf(
                navArgument(Screen.MovieDetail.ARG_MOVIE_ID) {
                    type = NavType.StringType
                }
            )
        ) {
            MovieDetailScreen(
                onNavigateBack = { navController.popBackStack() },
                onBookTicket   = { movieId, showTimeId ->
                    navController.navigate(
                        Screen.SeatSelection.createRoute(movieId, showTimeId)
                    )
                }
            )
        }

        // ── Seat Selection ───────────────────────────────────────
        composable(
            route = Screen.SeatSelection.route,
            arguments = listOf(
                navArgument(Screen.SeatSelection.ARG_MOVIE_ID) {
                    type = NavType.StringType
                },
                navArgument(Screen.SeatSelection.ARG_SHOWTIME_ID) {
                    type = NavType.StringType
                }
            )
        ) {
            SeatSelectionScreen(
                onNavigateBack = { navController.popBackStack() },
                onConfirmBooking = {
                    navController.navigate(Screen.BookingConfirmation.route) {
                        // Clear seat selection from back stack after confirming
                        popUpTo(Screen.Home.route)
                    }
                }
            )
        }

        // ── Booking Confirmation ─────────────────────────────────
        composable(Screen.BookingConfirmation.route) {
            BookingConfirmationScreen(
                onGoHome = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Home.route) { inclusive = true }
                    }
                }
            )
        }
    }
}
