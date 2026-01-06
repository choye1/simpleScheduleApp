package com.example.scheduleapp.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.scheduleapp.data.Lesson
import com.example.scheduleapp.databinding.ItemLessonBinding

class LessonViewHolder (
    val binding: ItemLessonBinding
) : RecyclerView.ViewHolder(binding.root)

class LessonAdapter (
    private val lessons : List<Lesson>
) : RecyclerView.Adapter<LessonViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): LessonViewHolder {
        val binding = ItemLessonBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return LessonViewHolder(binding)
    }

    override fun onBindViewHolder(holder: LessonViewHolder, position: Int) {
        val lesson = lessons[position]

        holder.binding.apply {
            lessonTitle.text = lesson.title
            time.text = "${lesson.timeStart} – ${lesson.timeEnd}"
            teacher.text = lesson.teacher
            room.text = lesson.room
        }
    }

    override fun getItemCount(): Int {
        return lessons.size
    }
}