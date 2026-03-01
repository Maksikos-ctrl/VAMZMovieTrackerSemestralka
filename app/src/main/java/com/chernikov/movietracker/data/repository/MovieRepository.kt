package com.chernikov.movietracker.data.repository

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.chernikov.movietracker.data.api.TmdbApiService
import com.chernikov.movietracker.data.db.AppDatabase
import com.chernikov.movietracker.data.paging.ContentType
import com.chernikov.movietracker.data.paging.MoviePagingSource
import com.chernikov.movietracker.db.entity.toDomain
import com.chernikov.movietracker.db.entity.toEntity
import com.chernikov.movietracker.domain.model.Movie
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class MovieRepository(private val database: AppDatabase) {

    private val api = TmdbApiService.api
    private val dao = database.movieDao()

    fun getPopularMovies(): Flow<PagingData<Movie>> = Pager(
        config = PagingConfig(pageSize = 20, enablePlaceholders = false),
        pagingSourceFactory = { MoviePagingSource(api, ContentType.POPULAR_MOVIES) }
    ).flow

    fun getPopularTvShows(): Flow<PagingData<Movie>> = Pager(
        config = PagingConfig(pageSize = 20, enablePlaceholders = false),
        pagingSourceFactory = { MoviePagingSource(api, ContentType.POPULAR_TV) }
    ).flow

    fun getTopRatedMovies(): Flow<PagingData<Movie>> = Pager(
        config = PagingConfig(pageSize = 20, enablePlaceholders = false),
        pagingSourceFactory = { MoviePagingSource(api, ContentType.TOP_RATED) }
    ).flow

    fun searchMovies(query: String): Flow<PagingData<Movie>> = Pager(
        config = PagingConfig(pageSize = 20, enablePlaceholders = false),
        pagingSourceFactory = { MoviePagingSource(api, ContentType.SEARCH, query) }
    ).flow

    fun getWatchlistMovies(): Flow<List<Movie>> =
        dao.getWatchlistMovies().map { list -> list.map { it.toDomain() } }

    fun getWatchedMovies(): Flow<List<Movie>> =
        dao.getWatchedMovies().map { list -> list.map { it.toDomain() } }

    suspend fun addToWatchlist(movie: Movie) {
        val existing = dao.getMovieById(movie.id)
        if (existing != null) {
            dao.updateWatchlist(movie.id, true)
        } else {
            dao.insertMovie(movie.toEntity(isWatchlist = true))
        }
    }

    suspend fun markAsWatched(movie: Movie) {
        val existing = dao.getMovieById(movie.id)
        if (existing != null) {
            dao.updateWatched(movie.id, true)
            dao.updateWatchlist(movie.id, false)
        } else {
            dao.insertMovie(movie.toEntity(isWatched = true))
        }
    }

    suspend fun removeFromList(movie: Movie) {
        val existing = dao.getMovieById(movie.id)
        existing?.let { dao.deleteMovie(it) }
    }

    suspend fun getMovieStatus(movieId: Int): Pair<Boolean, Boolean> {
        val entity = dao.getMovieById(movieId)
        return Pair(entity?.isWatchlist ?: false, entity?.isWatched ?: false)
    }
}