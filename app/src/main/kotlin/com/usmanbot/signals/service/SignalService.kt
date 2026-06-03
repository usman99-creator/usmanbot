package com.usmanbot.signals.service

import android.app.Service
import android.content.Intent
import android.os.IBinder
import androidx.core.app.NotificationCompat
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.usmanbot.signals.R
import com.usmanbot.signals.data.network.RetrofitClient
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class SignalService : Service() {
    override fun onBind(intent: Intent?): IBinder? = null

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        startForeground(1, createNotification())
        return START_STICKY
    }

    private fun createNotification() =
        NotificationCompat.Builder(this, "signal_channel")
            .setContentTitle("Bot Signaux Binaires")
            .setContentText("En cours d'exécution...")
            .setSmallIcon(android.R.drawable.ic_notification_clear_all)
            .build()
}

class SignalWorker(context: android.content.Context, params: WorkerParameters) :
    CoroutineWorker(context, params) {

    override suspend fun doWork(): Result = withContext(Dispatchers.IO) {
        return@withContext try {
            val signals = RetrofitClient.apiService.getSignals()
            Result.success()
        } catch (e: Exception) {
            Result.retry()
        }
    }
}