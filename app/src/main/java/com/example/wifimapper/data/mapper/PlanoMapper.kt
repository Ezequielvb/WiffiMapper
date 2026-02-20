package com.example.wifimapper.data.mapper

import com.example.wifimapper.data.local.entity.ProjectEntity
import com.example.wifimapper.data.local.entity.UserEntity
import com.example.wifimapper.domain.model.Project

fun UserEntity.toDomain(): UserEntity {
    return UserEntity(
        id = id,
        name = name,
        email = email,
        password = password,
        createdAt = createdAt
    )

}
