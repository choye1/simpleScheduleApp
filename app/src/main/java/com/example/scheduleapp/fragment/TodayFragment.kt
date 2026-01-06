package com.example.scheduleapp.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.scheduleapp.adapter.DayAdapter
import com.example.scheduleapp.data.generateTodaySchedule
import com.example.scheduleapp.data.generateWeekSchedule
import com.example.scheduleapp.databinding.FragmentTodayBinding

class TodayFragment : Fragment() {
    private var binding: FragmentTodayBinding? = null

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentTodayBinding.inflate(inflater, container, false)
        return binding!!.root
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding?.dayRecycler.apply {
            this?.layoutManager = LinearLayoutManager(requireContext())
            this?.adapter = DayAdapter(generateTodaySchedule())
        }
    }
}