package com.example.habit_builder.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.example.habit_builder.R
import com.example.habit_builder.viewmodel.HabitViewModel

class HabitDetailFragment : Fragment() {

    private val habitViewModel: HabitViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_habit_detail, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val tv = view.findViewById<TextView>(R.id.tv_habit_detail)
        val btn = view.findViewById<Button>(R.id.btn_mark_done)

        val habitId = arguments?.getInt("habitId") ?: -1
        val habit = habitViewModel.getHabitById(habitId)
        if (habit != null) {
            tv.text = "${habit.name}\n${habit.description}"
        } else {
            tv.text = getString(R.string.habit_detail_placeholder)
        }

        btn.setOnClickListener {
            val success = habitViewModel.markHabitCompleted(habitId)
            if (success) {
                Toast.makeText(requireContext(), "Habit ditandai selesai", Toast.LENGTH_SHORT).show()
                findNavController().navigateUp()
            } else {
                Toast.makeText(requireContext(), "Gagal: habit tidak ditemukan", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
