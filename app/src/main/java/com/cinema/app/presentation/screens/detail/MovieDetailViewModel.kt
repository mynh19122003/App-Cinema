package com.cinema.app.presentation.screens.detail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cinema.app.data.model.Movie
import com.cinema.app.data.model.ShowTime
import com.cinema.app.data.repository.BookingStore
import com.cinema.app.domain.usecase.GetMovieDetailUseCase
import com.cinema.app.domain.usecase.GetShowTimesUseCase
import com.cinema.app.presentation.navigation.Screen
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class MovieDetailUiState(
    val isLoading: Boolean        = true,
    val movie: Movie?             = null,
    val showTimes: List<ShowTime> = emptyList(),
    val selectedShowTime: ShowTime? = null,
    val error: String?            = null
)

@HiltViewModel
class MovieDetailViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val getMovieDetail: GetMovieDetailUseCase,
    private val getShowTimes: GetShowTimesUseCase,
    private val bookingStore: BookingStore
) : ViewModel() {

    private val movieId: String =
        savedStateHandle.get<String>(Screen.MovieDetail.ARG_MOVIE_ID) ?: "1"

    private val _uiState = MutableStateFlow(MovieDetailUiState())
    val uiState: StateFlow<MovieDetailUiState> = _uiState.asStateFlow()

    init {
        loadDetail()
    }

    private fun loadDetail() {
        viewModelScope.launch {
            combine(
                getMovieDetail(movieId),
                getShowTimes(movieId)
            ) { movie, showTimes ->
                MovieDetailUiState(
                    isLoading  = false,
                    movie      = movie,
                    showTimes  = showTimes
                )
            }.catch { e ->
                emit(MovieDetailUiState(isLoading = false, error = e.message))
            }.collect { state ->
                _uiState.value = state
            }
        }
    }

    fun onShowTimeSelected(showTime: ShowTime) {
        _uiState.update { it.copy(selectedShowTime = showTime) }
    }

    /** Called just before navigating to SeatSelection. Stores showTime in BookingStore. */
    fun prepareBooking(): String? {
        val showTime = _uiState.value.selectedShowTime ?: return null
        bookingStore.currentShowTime = showTime
        return showTime.id
    }

    val currentMovieId: String get() = movieId
}
