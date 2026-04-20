package com.ues.proyectobase.data.repository

import com.ues.proyectobase.data.local.*
import kotlinx.coroutines.flow.Flow

class MainRepository(
    private val estudianteDao: EstudianteDao,
    private val tutorDao: TutorDao,
    private val reunionDao: ReunionDao,
    private val avisoDao: AvisoDao
) {
    // Estudiantes
    val allEstudiantes: Flow<List<EstudianteEntity>> = estudianteDao.getAll()
    suspend fun insertEstudiante(estudiante: EstudianteEntity) = estudianteDao.insert(estudiante)

    // Tutor
    suspend fun getTutor(rfc: String) = tutorDao.getTutorByRfc(rfc)
    suspend fun insertTutor(tutor: TutorEntity) = tutorDao.insert(tutor)

    // Reuniones
    val allReuniones: Flow<List<ReunionEntity>> = reunionDao.getAll()
    suspend fun insertReunion(reunion: ReunionEntity) = reunionDao.insert(reunion)

    // Avisos
    val allAvisos: Flow<List<AvisoEntity>> = avisoDao.getAll()
    suspend fun insertAviso(aviso: AvisoEntity) = avisoDao.insert(aviso)
}
