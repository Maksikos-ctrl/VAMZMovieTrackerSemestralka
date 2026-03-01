package com.chernikov.movietracker.ui.screens.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.chernikov.movietracker.data.repository.MovieRepository
import com.chernikov.movietracker.domain.model.Movie
import kotlinx.coroutines.flow.Flow

class HomeViewModel(private val repository: MovieRepository) : ViewModel() {

    val popularMovies: Flow<PagingData<Movie>> =
        repository.getPopularMovies().cachedIn(viewModelScope)

    val popularTvShows: Flow<PagingData<Movie>> =
        repository.getPopularTvShows().cachedIn(viewModelScope)

    val topRatedMovies: Flow<PagingData<Movie>> =
        repository.getTopRatedMovies().cachedIn(viewModelScope)
}