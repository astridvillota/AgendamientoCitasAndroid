package com.example.agendacitas.ui

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.agendacitas.databinding.ActivityMainBinding
import com.example.agendacitas.ui.list.ListAppointmentsActivity
import com.example.agendacitas.ui.new.NewAppointmentActivity

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnAgendar.setOnClickListener {
            startActivity(Intent(this, NewAppointmentActivity::class.java))
        }
        binding.btnVerCitas.setOnClickListener {
            startActivity(Intent(this, ListAppointmentsActivity::class.java))
        }
    }
}