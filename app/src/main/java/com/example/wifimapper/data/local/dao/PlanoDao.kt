package com.example.wifimapper.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Update
import com.example.wifimapper.data.local.entity.PlanoEntity
import kotlinx.coroutines.flow.Flow
import com.example.wifimapper.data.local.relation.PlanWithPoints



@Dao
interface PlanoDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPlano(plano: PlanoEntity): Long

    @Query("DELETE FROM planos WHERE id= :planoId")
    suspend fun deletePlano(planoId: Long)

    @Query("SELECT * FROM planos WHERE id = :planoId")
    suspend fun getPlanoId(planoId: Long): PlanoEntity

    @Query("SELECT * FROM planos")
    fun getAllPlanos(): Flow<List<PlanoEntity>>

    @Update
    suspend fun updatePlano(plano: PlanoEntity)

    @Transaction
    @Query("SELECT * FROM planos WHERE id = :planoId")
    suspend fun getPlanoWithPoints(planoId: Long): PlanWithPoints




}