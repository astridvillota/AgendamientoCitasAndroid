package com.example.agendacitas.ui.new

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.agendacitas.data.db.AppDatabase
import com.example.agendacitas.data.db.Appointment
import com.example.agendacitas.databinding.ActivityNewAppointmentBinding
import kotlinx.coroutines.launch

class NewAppointmentActivity : AppCompatActivity() {
    private lateinit var binding: ActivityNewAppointmentBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityNewAppointmentBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnGuardar.setOnClickListener {
            val t = binding.etTitulo.text.toString().trim()
            val d = binding.etDetalle.text.toString().trim()
            val f = binding.etFecha.text.toString().trim()
            val h = binding.etHora.text.toString().trim()

            if (t.isEmpty() || f.isEmpty() || h.isEmpty()) {
                Toast.makeText(this, "Completa título, fecha y hora", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val dao = AppDatabase.get(this).appointmentDao()
            lifecycleScope.launch {
                dao.insert(Appointment(title = t, detail = d, date = f, time = h))
                finish()
            }
        }
    }
}