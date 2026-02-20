package com.example.wifimapper.data.local.relation

import androidx.room.Embedded
import androidx.room.Relation
import com.example.wifimapper.data.local.entity.PlanoEntity
import com.example.wifimapper.data.local.entity.SignalPointEntity

data class PlanWithPoints(
    @Embedded val plan: PlanoEntity,
    @Relation(
        parentColumn = "id",
        entityColumn = "planoId"
    )
    val points: List<SignalPointEntity>
)