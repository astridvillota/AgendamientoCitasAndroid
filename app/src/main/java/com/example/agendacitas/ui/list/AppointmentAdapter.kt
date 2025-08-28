package com.example.agendacitas.ui.list

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.agendacitas.data.db.Appointment
import com.example.agendacitas.databinding.ItemAppointmentBinding

class AppointmentAdapter(
    private var items: List<Appointment>
) : RecyclerView.Adapter<AppointmentAdapter.VH>() {

    inner class VH(val b: ItemAppointmentBinding) : RecyclerView.ViewHolder(b.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val b = ItemAppointmentBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return VH(b)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val it = items[position]
        holder.b.tvTitulo.text = it.title
        holder.b.tvDetalle.text = "${it.date} ${it.time} • ${it.detail}"
    }

    override fun getItemCount(): Int = items.size

    fun submit(list: List<Appointment>) {
        items = list
        notifyDataSetChanged()
    }
}