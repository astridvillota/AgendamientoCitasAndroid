package com.example.agendacitas

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.agendacitas.data.db.AppDatabase
import com.example.agendacitas.data.db.Appointment
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class RoomInstrumentedTest {
    @Test
    fun insertAndQuery() = runBlocking {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val db = Room.inMemoryDatabaseBuilder(context, AppDatabase::class.java).build()
        val dao = db.appointmentDao()
        dao.insert(Appointment(title = "Cita 1", detail = "Detalle", date = "2025-06-01", time = "10:00"))
        val all = dao.getAll()
        assertTrue(all.isNotEmpty())
    }
}