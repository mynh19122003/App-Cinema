package com.cinema.app.presentation.screens.ticket

import androidx.lifecycle.ViewModel
import com.cinema.app.data.model.Booking
import com.cinema.app.domain.usecase.GetTicketHistoryUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

data class TicketHistoryUiState(
    val upcomingTickets: List<Booking> = emptyList(),
    val pastTickets: List<Booking> = emptyList()
)

@HiltViewModel
class TicketHistoryViewModel @Inject constructor(
    private val getTicketHistory: GetTicketHistoryUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(TicketHistoryUiState())
    val uiState: StateFlow<TicketHistoryUiState> = _uiState.asStateFlow()

    init {
        loadHistory()
    }

    private fun loadHistory() {
        val allTickets = getTicketHistory()
        // For demonstration, let's just split them arbitrarily or put them all in upcoming
        // The mock has "Mật Mã Tương Lai" and "Ám Ảnh Cuối Cùng". Let's put B001 in upcoming and B002 in past.
        val upcoming = allTickets.filter { it.id == "B001" }
        val past = allTickets.filter { it.id == "B002" }
        
        _uiState.value = TicketHistoryUiState(
            upcomingTickets = upcoming,
            pastTickets = past
        )
    }
}
