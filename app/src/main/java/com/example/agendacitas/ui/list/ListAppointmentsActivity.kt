package com.example.agendacitas.ui.list

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.agendacitas.data.db.AppDatabase
import com.example.agendacitas.databinding.ActivityListAppointmentsBinding
import kotlinx.coroutines.launch

class ListAppointmentsActivity : AppCompatActivity() {
    private lateinit var binding: ActivityListAppointmentsBinding
    private lateinit var adapter: AppointmentAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityListAppointmentsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        adapter = AppointmentAdapter(emptyList())
        binding.recycler.layoutManager = LinearLayoutManager(this)
        binding.recycler.adapter = adapter
    }

    override fun onResume() {
        super.onResume()
        val dao = AppDatabase.get(this).appointmentDao()
        lifecycleScope.launch {
            val data = dao.getAll()
            adapter.submit(data)
        }
    }
}