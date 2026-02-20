package com.example.wifimapper.data.local.localDataSource


import com.example.wifimapper.data.local.dao.PlanoDao
import com.example.wifimapper.data.local.dao.ProjectDao
import com.example.wifimapper.data.local.dao.SignalPointDao
import com.example.wifimapper.data.local.dao.UserDao
import com.example.wifimapper.domain.model.Project
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class LocalDataSource @Inject constructor(
    private val projectDao: ProjectDao,
    private val planoDao: PlanoDao,
    private val signalPointDao: SignalPointDao,
    private val userDao: UserDao
){
    /*
    fun observeProjects(): Flow<List<Project>> =
        projectDao.getAllProjects().map { it.toDomain() }

    suspend fun saveProject(project: Project) =
        projectDao.insertProject(project.toEntity())

    // PLANOS
    fun observePlanos(projectId: Long): Flow<List<Plano>> =
        planoDao.getPlanosByProjectId(projectId).map { it.toDomain() }


*/

}