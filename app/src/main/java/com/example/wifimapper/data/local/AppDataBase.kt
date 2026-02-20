package com.example.wifimapper.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.wifimapper.data.local.dao.PlanoDao
import com.example.wifimapper.data.local.dao.ProjectDao
import com.example.wifimapper.data.local.dao.SignalPointDao
import com.example.wifimapper.data.local.dao.UserDao
import com.example.wifimapper.data.local.entity.PlanoEntity
import com.example.wifimapper.data.local.entity.ProjectEntity
import com.example.wifimapper.data.local.entity.SignalPointEntity
import com.example.wifimapper.data.local.entity.UserEntity


@Database(
    entities = [
        UserEntity::class,
        ProjectEntity::class,
        PlanoEntity::class,
        SignalPointEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase: RoomDatabase(){
    abstract val userDao: UserDao
    abstract val projectDao: ProjectDao
    abstract val planoDao: PlanoDao
    abstract val signalPointDao: SignalPointDao
}
