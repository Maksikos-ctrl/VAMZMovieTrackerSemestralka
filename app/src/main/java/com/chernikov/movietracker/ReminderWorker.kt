package com.chernikov.movietracker

import android.content.Context
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters

class ReminderWorker(
    context: Context,
    params: WorkerParameters
) : CoroutineWorker(context, params) {

    @RequiresApi(Build.VERSION_CODES.O)
    override suspend fun doWork(): Result {
        NotificationHelper.createNotificationChannel(applicationContext)
        NotificationHelper.sendWatchReminder(
            applicationContext,
            "Check your watchlist!",
            System.currentTimeMillis().toInt()
        )
        return Result.success()
    }
}