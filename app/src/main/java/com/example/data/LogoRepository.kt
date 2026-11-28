package com.example.data

import com.example.model.LogoSpec
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class LogoRepository(private val dao: LogoProjectDao) {
    val savedProjects: Flow<List<LogoSpec>> = dao.observeAllProjects()
        .map { entities -> entities.map { it.toSpec() } }

    suspend fun saveProject(spec: LogoSpec): Long {
        val entity = LogoProjectEntity.fromSpec(spec)
        return dao.upsertProject(entity)
    }

    suspend fun duplicateProject(spec: LogoSpec): Long {
        val copy = spec.copy(
            id = 0L,
            brandName = if (spec.brandName.endsWith("Copy")) spec.brandName else "${spec.brandName} Copy",
            updatedAt = System.currentTimeMillis()
        )
        return dao.upsertProject(LogoProjectEntity.fromSpec(copy))
    }

    suspend fun deleteProject(id: Long) {
        dao.deleteById(id)
    }
}
