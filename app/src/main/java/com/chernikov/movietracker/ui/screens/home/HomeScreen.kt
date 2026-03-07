package com.chernikov.movietracker.ui.screens.home

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorManager
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.paging.compose.collectAsLazyPagingItems
import coil.compose.AsyncImage
import com.chernikov.movietracker.ShakeDetector
import com.chernikov.movietracker.data.api.TmdbApiService
import com.chernikov.movietracker.data.repository.MovieRepository
import com.chernikov.movietracker.domain.model.Movie
import com.chernikov.movietracker.ui.navigation.Screen
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    navController: NavController,
    repository: MovieRepository
) {
    val viewModel: HomeViewModel = viewModel(
        factory = object : ViewModelProvider.Factory {
            override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
                @Suppress("UNCHECKED_CAST")
                return HomeViewModel(repository) as T
            }
        }
    )

    val popularMovies = viewModel.popularMovies.collectAsLazyPagingItems()
    val popularTvShows = viewModel.popularTvShows.collectAsLazyPagingItems()
    val topRated = viewModel.topRatedMovies.collectAsLazyPagingItems()

    val context = LocalContext.current
    val sensorManager = remember {
        context.getSystemService(Context.SENSOR_SERVICE) as SensorManager
    }
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    // Filter state
    var selectedFilter by remember { mutableStateOf("All") }
    val filters = listOf("All", "7+", "8+", "9+")

    val shakeDetector = remember {
        ShakeDetector {
            val randomMovie = (0 until popularMovies.itemCount).randomOrNull()
                ?.let { popularMovies[it] }
            if (randomMovie != null) {
                scope.launch {
                    snackbarHostState.showSnackbar("🎬 Watch tonight: ${randomMovie.title}")
                }
            }
        }
    }

    DisposableEffect(Unit) {
        val sensor = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER)
        sensorManager.registerListener(shakeDetector, sensor, SensorManager.SENSOR_DELAY_UI)
        onDispose {
            sensorManager.unregisterListener(shakeDetector)
        }
    }

    // Filter function
    fun filterByRating(itemCount: Int, getItem: (Int) -> Movie?): List<Movie> {
        val minRating = when (selectedFilter) {
            "7+" -> 7.0
            "8+" -> 8.0
            "9+" -> 9.0
            else -> 0.0
        }
        return (0 until itemCount)
            .mapNotNull { getItem(it) }
            .filter { it.voteAverage >= minRating }
    }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            TopAppBar(
                title = { Text("MovieTracker", fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
        ) {
            // Filter chips
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(filters.size) { index ->
                    val filter = filters[index]
                    FilterChip(
                        selected = selectedFilter == filter,
                        onClick = { selectedFilter = filter },
                        label = { Text("⭐ $filter") }
                    )
                }
            }

            SectionTitle("Popular Movies")
            val filteredMovies = filterByRating(popularMovies.itemCount) { popularMovies[it] }
            if (filteredMovies.isEmpty()) {
                Text(
                    "No movies match this filter",
                    modifier = Modifier.padding(16.dp),
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            } else {
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(filteredMovies.size) { index ->
                        MovieCard(movie = filteredMovies[index], onClick = {
                            navController.navigate(
                                Screen.Details.createRoute(filteredMovies[index].id, filteredMovies[index].mediaType)
                            )
                        })
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
            SectionTitle("Popular TV Shows")
            val filteredTv = filterByRating(popularTvShows.itemCount) { popularTvShows[it] }
            if (filteredTv.isEmpty()) {
                Text(
                    "No TV shows match this filter",
                    modifier = Modifier.padding(16.dp),
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            } else {
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(filteredTv.size) { index ->
                        MovieCard(movie = filteredTv[index], onClick = {
                            navController.navigate(
                                Screen.Details.createRoute(filteredTv[index].id, filteredTv[index].mediaType)
                            )
                        })
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
            SectionTitle("Top Rated")
            val filteredTopRated = filterByRating(topRated.itemCount) { topRated[it] }
            if (filteredTopRated.isEmpty()) {
                Text(
                    "No movies match this filter",
                    modifier = Modifier.padding(16.dp),
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            } else {
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(filteredTopRated.size) { index ->
                        MovieCard(movie = filteredTopRated[index], onClick = {
                            navController.navigate(
                                Screen.Details.createRoute(filteredTopRated[index].id, filteredTopRated[index].mediaType)
                            )
                        })
                    }
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
fun SectionTitle(title: String) {
    Text(
        text = title,
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.Bold,
        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
    )
}

@Composable
fun MovieCard(movie: Movie, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .width(130.dp)
            .clickable { onClick() },
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column {
            AsyncImage(
                model = movie.posterPath?.let { "${TmdbApiService.IMAGE_BASE_URL}$it" },
                contentDescription = movie.title,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
            )
            Text(
                text = movie.title,
                style = MaterialTheme.typography.bodySmall,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.padding(8.dp)
            )
            Text(
                text = "⭐ ${"%.1f".format(movie.voteAverage)}",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(start = 8.dp, bottom = 8.dp)
            )
        }
    }
}