package com.cinema.app.presentation.screens.confirmation

import androidx.lifecycle.ViewModel
import com.cinema.app.data.repository.BookingStore
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

/**
 * Thin ViewModel for BookingConfirmationScreen.
 * Exposes [BookingStore] so the screen can read the confirmed booking
 * without passing the entire Booking object through NavArgs.
 */
@HiltViewModel
class BookingConfirmationViewModel @Inject constructor(
    val bookingStore: BookingStore
) : ViewModel()
