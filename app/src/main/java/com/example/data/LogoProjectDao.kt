package com.example.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface LogoProjectDao {
    @Query("SELECT * FROM logo_projects ORDER BY updatedAt DESC")
    fun observeAllProjects(): Flow<List<LogoProjectEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertProject(entity: LogoProjectEntity): Long

    @Query("DELETE FROM logo_projects WHERE id = :id")
    suspend fun deleteById(id: Long)
}
