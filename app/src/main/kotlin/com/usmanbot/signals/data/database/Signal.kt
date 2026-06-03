package com.usmanbot.signals.data.database

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date

@Entity(tableName = "signals")
data class Signal(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val pair: String,
    val signal: String, // "CALL" or "PUT"
    val price: Double,
    val timestamp: Long = System.currentTimeMillis(),
    val accuracy: Double = 0.0,
    val status: String = "PENDING" // PENDING, WIN, LOSS
)