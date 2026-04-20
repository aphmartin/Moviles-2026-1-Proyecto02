package com.ues.proyectobase.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "estudiantes")
data class EstudianteEntity(
    @PrimaryKey val expediente: String,
    val nombres: String,
    val apellido1: String,
    val apellido2: String,
    val correo: String,
    val celular: String
)

@Entity(tableName = "tutores")
data class TutorEntity(
    @PrimaryKey val rfc: String,
    val nombres: String,
    val apellido1: String,
    val apellido2: String,
    val correo: String,
    val anio: Int,
    val periodo: Int // 1: Ene-May, 2: Ago-Dic, 3: Verano
)

@Entity(tableName = "reuniones")
data class ReunionEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val titulo: String,
    val fecha: String,
    val hora: String,
    val tutorRfc: String
)

@Entity(tableName = "avisos")
data class AvisoEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val mensaje: String,
    val fecha: String,
    val tutorRfc: String
)
