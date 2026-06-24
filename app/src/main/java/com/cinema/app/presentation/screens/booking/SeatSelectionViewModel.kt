package com.cinema.app.presentation.screens.booking

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cinema.app.data.model.Booking
import com.cinema.app.data.model.Movie
import com.cinema.app.data.model.Seat
import com.cinema.app.data.model.SeatStatus
import com.cinema.app.data.model.ShowTime
import com.cinema.app.data.repository.BookingStore
import com.cinema.app.domain.usecase.BookTicketUseCase
import com.cinema.app.domain.usecase.GetMovieDetailUseCase
import com.cinema.app.domain.usecase.GetSeatLayoutUseCase
import com.cinema.app.presentation.navigation.Screen
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class SeatSelectionUiState(
    val isLoading: Boolean     = true,
    val isBooking: Boolean     = false,
    val movie: Movie?          = null,
    val showTime: ShowTime?    = null,
    val seats: List<Seat>      = emptyList(),
    val selectedSeatIds: Set<String> = emptySet(),
    val bookingSuccess: Boolean = false,
    val error: String?         = null
) {
    val selectedSeats: List<Seat>
        get() = seats.filter { it.id in selectedSeatIds }

    val totalPrice: Double
        get() = selectedSeats.size * (showTime?.price ?: 0.0)

    val totalPriceFormatted: String
        get() = "${totalPrice.toLong().toString()
            .reversed().chunked(3).joinToString(".").reversed()}đ"
}

@HiltViewModel
class SeatSelectionViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val getMovieDetail: GetMovieDetailUseCase,
    private val getSeatLayout: GetSeatLayoutUseCase,
    private val bookTicket: BookTicketUseCase,
    private val bookingStore: BookingStore
) : ViewModel() {

    private val movieId: String =
        checkNotNull(savedStateHandle[Screen.SeatSelection.ARG_MOVIE_ID])
    private val showTimeId: String =
        checkNotNull(savedStateHandle[Screen.SeatSelection.ARG_SHOWTIME_ID])

    private val _uiState = MutableStateFlow(SeatSelectionUiState())
    val uiState: StateFlow<SeatSelectionUiState> = _uiState.asStateFlow()

    init {
        // Restore showTime from BookingStore (set by MovieDetailViewModel)
        _uiState.update { it.copy(showTime = bookingStore.currentShowTime) }
        loadData()
    }

    private fun loadData() {
        viewModelScope.launch {
            combine(
                getMovieDetail(movieId),
                getSeatLayout(showTimeId)
            ) { movie, seats ->
                _uiState.value.copy(
                    isLoading = false,
                    movie     = movie,
                    seats     = seats
                )
            }.catch { e ->
                emit(_uiState.value.copy(isLoading = false, error = e.message))
            }.collect { state ->
                _uiState.value = state
            }
        }
    }

    fun toggleSeat(seat: Seat) {
        if (!seat.isSelectable) return
        val current = _uiState.value.selectedSeatIds.toMutableSet()
        if (seat.id in current) {
            current.remove(seat.id)
        } else {
            if (current.size < 8) current.add(seat.id) // Max 8 seats per booking
        }
        _uiState.update { it.copy(selectedSeatIds = current) }
    }

    fun confirmBooking() {
        val state    = _uiState.value
        val movie    = state.movie    ?: return
        val showTime = state.showTime ?: return
        if (state.selectedSeats.isEmpty()) return

        viewModelScope.launch {
            _uiState.update { it.copy(isBooking = true) }

            val bookingCode = "CIN${System.currentTimeMillis().toString().takeLast(8)}"
            val booking = Booking(
                id            = bookingCode,
                movie         = movie,
                showTime      = showTime,
                selectedSeats = state.selectedSeats.map { it.copy(status = SeatStatus.OCCUPIED) },
                totalPrice    = state.totalPrice,
                bookingCode   = bookingCode
            )

            bookTicket(booking).fold(
                onSuccess = { confirmed ->
                    bookingStore.currentBooking = confirmed
                    _uiState.update { it.copy(isBooking = false, bookingSuccess = true) }
                },
                onFailure = { e ->
                    _uiState.update { it.copy(isBooking = false, error = e.message) }
                }
            )
        }
    }
}
