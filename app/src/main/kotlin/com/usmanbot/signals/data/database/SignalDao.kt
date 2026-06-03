package com.usmanbot.signals.data.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface SignalDao {
    @Insert
    suspend fun insertSignal(signal: Signal)

    @Query("SELECT * FROM signals ORDER BY timestamp DESC LIMIT 20")
    fun getRecentSignals(): Flow<List<Signal>>

    @Query("SELECT * FROM signals WHERE status = :status")
    fun getSignalsByStatus(status: String): Flow<List<Signal>>

    @Query("SELECT COUNT(*) FROM signals WHERE status = 'WIN'")
    fun getWinCount(): Flow<Int>

    @Query("SELECT COUNT(*) FROM signals WHERE status = 'LOSS'")
    fun getLossCount(): Flow<Int>

    @Query("DELETE FROM signals WHERE timestamp < :timeInMillis")
    suspend fun deleteOldSignals(timeInMillis: Long)
}