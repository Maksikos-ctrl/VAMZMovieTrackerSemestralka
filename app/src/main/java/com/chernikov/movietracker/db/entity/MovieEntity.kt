package com.chernikov.movietracker.db.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.chernikov.movietracker.domain.model.Movie

@Entity(tableName = "movies")
data class MovieEntity(
    @PrimaryKey val id: Int,
    val title: String,
    val overview: String,
    val posterPath: String?,
    val backdropPath: String?,
    val voteAverage: Double,
    val releaseDate: String?,
    val mediaType: String,
    val isWatchlist: Boolean = false,
    val isWatched: Boolean = false
)

fun MovieEntity.toDomain() = Movie(
    id = id,
    title = title,
    overview = overview,
    posterPath = posterPath,
    backdropPath = backdropPath,
    voteAverage = voteAverage,
    releaseDate = releaseDate,
    mediaType = mediaType
)

fun Movie.toEntity(isWatchlist: Boolean = false, isWatched: Boolean = false) = MovieEntity(
    id = id,
    title = title,
    overview = overview,
    posterPath = posterPath,
    backdropPath = backdropPath,
    voteAverage = voteAverage,
    releaseDate = releaseDate,
    mediaType = mediaType,
    isWatchlist = isWatchlist,
    isWatched = isWatched
)