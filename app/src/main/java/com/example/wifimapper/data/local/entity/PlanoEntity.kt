package com.example.wifimapper.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity( tableName = "planos",
    foreignKeys = [
        ForeignKey(
            entity = ProjectEntity::class,
            parentColumns = ["id"],
            childColumns = ["projectId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("projectId")]
    )
data class PlanoEntity(
    @PrimaryKey(autoGenerate = true)
    val id:Long = 0,
    val projectId: Long,
    val name: String,
    val imagePath: String,
    val createdAt: Long

)