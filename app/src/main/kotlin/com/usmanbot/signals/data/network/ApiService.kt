package com.usmanbot.signals.data.network

import com.usmanbot.signals.data.database.Signal
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {
    @GET("api/signals")
    suspend fun getSignals(): List<Signal>

    @GET("api/signals/latest")
    suspend fun getLatestSignal(): Signal

    @GET("api/status")
    suspend fun getBotStatus(): BotStatus
}

data class BotStatus(
    val isOnline: Boolean,
    val signalsToday: Int,
    val successRate: Double
)