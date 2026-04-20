package com.ues.proyectobase.data.local

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface EstudianteDao {
    @Query("SELECT * FROM estudiantes")
    fun getAll(): Flow<List<EstudianteEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(estudiante: EstudianteEntity)
}

@Dao
interface TutorDao {
    @Query("SELECT * FROM tutores WHERE rfc = :rfc")
    suspend fun getTutorByRfc(rfc: String): TutorEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(tutor: TutorEntity)
}

@Dao
interface ReunionDao {
    @Query("SELECT * FROM reuniones")
    fun getAll(): Flow<List<ReunionEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(reunion: ReunionEntity)
}

@Dao
interface AvisoDao {
    @Query("SELECT * FROM avisos")
    fun getAll(): Flow<List<AvisoEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(aviso: AvisoEntity)
}
