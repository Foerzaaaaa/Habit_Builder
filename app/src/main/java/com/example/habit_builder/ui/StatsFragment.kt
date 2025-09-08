package com.example.habit_builder.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import com.example.habit_builder.R
import com.example.habit_builder.viewmodel.HabitViewModel

class StatsFragment : Fragment() {

    private val habitViewModel: HabitViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_stats, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val tvPoints = view.findViewById<TextView>(R.id.tv_points)
        val tvLevel = view.findViewById<TextView>(R.id.tv_level)

        habitViewModel.totalPoints.observe(viewLifecycleOwner) { points ->
            tvPoints.text = "Total Points: $points"
        }

        habitViewModel.level.observe(viewLifecycleOwner) { lvl ->
            tvLevel.text = "Level: $lvl"
        }
    }
}
