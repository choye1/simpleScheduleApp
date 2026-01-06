package com.example.scheduleapp.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.LinearLayout
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.scheduleapp.data.DaySchedule
import com.example.scheduleapp.databinding.ItemDayBinding

class DayViewHolder(
    val binding: ItemDayBinding
) : RecyclerView.ViewHolder(binding.root)

class DayAdapter(
    private val days: List<DaySchedule>
) : RecyclerView.Adapter<DayViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DayViewHolder {
        val binding = ItemDayBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )

        return DayViewHolder(binding)
    }

    override fun onBindViewHolder(holder: DayViewHolder, position: Int) {
        val day = days[position]

        holder.binding.dayTitle.text = day.dayName

        holder.binding.lessonsRecycler.apply {
            layoutManager = LinearLayoutManager(context)
            adapter = LessonAdapter(day.lessons)
        }
    }

    override fun getItemCount(): Int {
        return days.size
    }
}