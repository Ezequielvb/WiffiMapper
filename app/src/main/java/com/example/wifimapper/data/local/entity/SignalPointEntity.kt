package com.example.wifimapper.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "signal_points",
    foreignKeys = [
        ForeignKey(
            entity = PlanoEntity::class,
            parentColumns = ["id"],
            childColumns = ["planoId"],
            onDelete = ForeignKey.CASCADE,
        )
    ],
    indices = [Index("planoId")]
)
data class SignalPointEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val planoId: Long,
    val x: Float,
    val y: Float,
    val signalDbm: Int,
    val timestamp: Long,
    val ssid: String?
)