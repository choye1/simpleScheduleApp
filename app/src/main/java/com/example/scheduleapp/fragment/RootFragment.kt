package com.example.scheduleapp.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.scheduleapp.R
import com.example.scheduleapp.databinding.FragmentRootBinding

class RootFragment : Fragment() {

    private var binding: FragmentRootBinding? = null

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View? {
        binding = FragmentRootBinding.inflate(inflater, container, false)
        return binding!!.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        binding!!.bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_today -> {
                    childFragmentManager.beginTransaction()
                        .replace(R.id.childContainer, TodayFragment())
                        .commit()
                    true
                }
                R.id.nav_week -> {
                    childFragmentManager.beginTransaction()
                        .replace(R.id.childContainer, WeekFragment())
                        .commit()
                    true
                }
                else -> false
            }
        }

        if (savedInstanceState == null) {
            binding!!.bottomNav.selectedItemId = R.id.nav_today
        }
    }
}