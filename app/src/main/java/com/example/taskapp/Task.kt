package com.example.taskapp

import androidx.room.Entity
import androidx.room.PrimaryKey

// Esta clase representa una fila en la tabla "tasks" de la base de datos
@Entity(tableName = "tasks")
data class Task(
    @PrimaryKey(autoGenerate = true) // el id se genera solo
    val title: String,         // título de la tarea
    val completed: Boolean = false // por defecto la tarea no está completada
)