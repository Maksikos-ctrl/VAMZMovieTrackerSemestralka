package com.chernikov.movietracker

import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.Context
import android.widget.RemoteViews
import com.chernikov.movietracker.data.db.AppDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class MovieWidget : AppWidgetProvider() {

    override fun onUpdate(
        context: Context,
        appWidgetManager: AppWidgetManager,
        appWidgetIds: IntArray
    ) {
        appWidgetIds.forEach { appWidgetId ->
            updateWidget(context, appWidgetManager, appWidgetId)
        }
    }

    private fun updateWidget(
        context: Context,
        appWidgetManager: AppWidgetManager,
        appWidgetId: Int
    ) {
        val views = RemoteViews(context.packageName, R.layout.movie_widget_layout)

        CoroutineScope(Dispatchers.IO).launch {
            val db = AppDatabase.getDatabase(context)
            val movies = db.movieDao().getWatchlistMovies().first()

            views.setTextViewText(
                R.id.widget_movie1,
                if (movies.isEmpty()) "No movies in watchlist"
                else "• ${movies[0].title}"
            )
            views.setTextViewText(
                R.id.widget_movie2,
                if (movies.size > 1) "• ${movies[1].title}" else ""
            )
            views.setTextViewText(
                R.id.widget_movie3,
                if (movies.size > 2) "• ${movies[2].title}" else ""
            )

            appWidgetManager.updateAppWidget(appWidgetId, views)
        }
    }
}