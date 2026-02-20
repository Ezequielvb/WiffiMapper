package com.example.wifimapper.data.local.relation

import androidx.room.Embedded
import androidx.room.Relation
import com.example.wifimapper.data.local.entity.PlanoEntity
import com.example.wifimapper.data.local.entity.ProjectEntity

data class ProjectWithPlans(
    @Embedded val project: ProjectEntity,
    @Relation(
        parentColumn = "id",
        entityColumn = "projectId"
    )
    val plans: List<PlanoEntity>
)