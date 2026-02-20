package com.example.wifimapper.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.wifimapper.data.local.entity.SignalPointEntity

@Dao
interface SignalPointDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSignalPoint(signalPoint: SignalPointEntity): Long

    @Query("SELECT * FROM signal_points WHERE id = :signalPointId")
    suspend fun getSignalPointById(signalPointId: Long): SignalPointEntity

    @Query("SELECT * FROM signal_points")
    suspend fun getAllSignalPoints(): List<SignalPointEntity>

    @Query("DELETE FROM signal_points WHERE id = :signalPointId")
    suspend fun deleteSignalPoint(signalPointId: Long)

    @Update
    suspend fun updateSignalPoint(signalPoint: SignalPointEntity)




}