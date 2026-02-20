package com.example.wifimapper.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey(autoGenerate = true)
    val id:Long = 0,
    val name:String,
    val createdAt: Int,
    val email:String,
    val password:String,
)