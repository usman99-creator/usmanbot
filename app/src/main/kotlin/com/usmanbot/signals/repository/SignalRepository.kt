package com.usmanbot.signals.repository

import com.usmanbot.signals.data.database.Signal
import com.usmanbot.signals.data.database.SignalDao
import com.usmanbot.signals.data.network.ApiService
import kotlinx.coroutines.flow.Flow

class SignalRepository(
    private val signalDao: SignalDao,
    private val apiService: ApiService
) {
    fun getRecentSignals(): Flow<List<Signal>> = signalDao.getRecentSignals()

    fun getWinCount(): Flow<Int> = signalDao.getWinCount()

    fun getLossCount(): Flow<Int> = signalDao.getLossCount()

    suspend fun fetchSignalsFromApi() {
        try {
            val signals = apiService.getSignals()
            signals.forEach { signal ->
                signalDao.insertSignal(signal)
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    suspend fun insertSignal(signal: Signal) {
        signalDao.insertSignal(signal)
    }
}