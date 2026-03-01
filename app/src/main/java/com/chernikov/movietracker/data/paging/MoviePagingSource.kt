package com.chernikov.movietracker.data.paging

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.chernikov.movietracker.data.api.TmdbApi
import com.chernikov.movietracker.data.api.dto.toDomain
import com.chernikov.movietracker.domain.model.Movie

enum class ContentType { POPULAR_MOVIES, POPULAR_TV, TOP_RATED, SEARCH }

class MoviePagingSource(
    private val api: TmdbApi,
    private val contentType: ContentType,
    private val query: String = ""
) : PagingSource<Int, Movie>() {

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Movie> {
        val page = params.key ?: 1
        return try {
            val response = when (contentType) {
                ContentType.POPULAR_MOVIES -> api.getPopularMovies(page)
                ContentType.POPULAR_TV -> api.getPopularTvShows(page)
                ContentType.TOP_RATED -> api.getTopRatedMovies(page)
                ContentType.SEARCH -> api.searchMulti(query, page)
            }
            val mediaType = when (contentType) {
                ContentType.POPULAR_TV -> "tv"
                else -> "movie"
            }
            LoadResult.Page(
                data = response.results.map { it.toDomain(mediaType) },
                prevKey = if (page == 1) null else page - 1,
                nextKey = if (page >= response.totalPages) null else page + 1
            )
        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }

    override fun getRefreshKey(state: PagingState<Int, Movie>): Int? {
        return state.anchorPosition?.let { anchor ->
            state.closestPageToPosition(anchor)?.prevKey?.plus(1)
                ?: state.closestPageToPosition(anchor)?.nextKey?.minus(1)
        }
    }
}