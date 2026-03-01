package com.chernikov.movietracker.ui.screens.details

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.chernikov.movietracker.data.api.TmdbApiService
import com.chernikov.movietracker.data.api.dto.toDomain
import com.chernikov.movietracker.data.repository.MovieRepository
import com.chernikov.movietracker.domain.model.Movie
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class DetailsViewModel(private val repository: MovieRepository) : ViewModel() {

    private val _movie = MutableStateFlow<Movie?>(null)
    val movie: StateFlow<Movie?> = _movie

    private val _isWatchlist = MutableStateFlow(false)
    val isWatchlist: StateFlow<Boolean> = _isWatchlist

    private val _isWatched = MutableStateFlow(false)
    val isWatched: StateFlow<Boolean> = _isWatched

    fun loadMovie(movieId: Int, mediaType: String) {
        viewModelScope.launch {
            try {
                val dto = if (mediaType == "tv") {
                    TmdbApiService.api.getTvDetails(movieId)
                } else {
                    TmdbApiService.api.getMovieDetails(movieId)
                }
                _movie.value = dto.toDomain(mediaType)

                val (watchlist, watched) = repository.getMovieStatus(movieId)
                _isWatchlist.value = watchlist
                _isWatched.value = watched
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun addToWatchlist(movie: Movie) {
        viewModelScope.launch {
            repository.addToWatchlist(movie)
            _isWatchlist.value = true
            _isWatched.value = false
        }
    }

    fun markAsWatched(movie: Movie) {
        viewModelScope.launch {
            repository.markAsWatched(movie)
            _isWatched.value = true
            _isWatchlist.value = false
        }
    }
}