package com.cinema.app.presentation.screens.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cinema.app.data.model.Movie
import com.cinema.app.domain.usecase.GetNowPlayingMoviesUseCase
import com.cinema.app.domain.usecase.GetUpcomingMoviesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class HomeUiState(
    val isLoading: Boolean       = true,
    val nowPlayingMovies: List<Movie> = emptyList(),
    val upcomingMovies: List<Movie>   = emptyList(),
    val error: String?           = null
)

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val getNowPlayingMovies: GetNowPlayingMoviesUseCase,
    private val getUpcomingMovies: GetUpcomingMoviesUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        loadMovies()
    }

    private fun loadMovies() {
        viewModelScope.launch {
            combine(
                getNowPlayingMovies(),
                getUpcomingMovies()
            ) { nowPlaying, upcoming ->
                HomeUiState(
                    isLoading        = false,
                    nowPlayingMovies = nowPlaying,
                    upcomingMovies   = upcoming
                )
            }.catch { e ->
                emit(HomeUiState(isLoading = false, error = e.message))
            }.collect { state ->
                _uiState.value = state
            }
        }
    }
}
