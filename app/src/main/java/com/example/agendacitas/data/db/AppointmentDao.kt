package com.example.agendacitas.data.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Delete

@Dao
interface AppointmentDao {
    @Query("SELECT * FROM appointments ORDER BY id DESC")
    suspend fun getAll(): List<Appointment>

    @Insert
    suspend fun insert(a: Appointment)

    @Delete
    suspend fun delete(a: Appointment)

    @Query("DELETE FROM appointments")
    suspend fun clear()
}