package com.example.brujuladigital

import androidx.room.*

@Dao

interface LugarDao{
    @Insert
    fun insertar(lugar: lugar): Long
    @Query("SELECT * FROM lugares ORBER BY fecha DESC")
    fun obtenerTodos(): List<Lugar>

    @Query("SELECT * FROM lugares WHERE id=")
    fun obtenerPorId(id:Long): Lugar?



}