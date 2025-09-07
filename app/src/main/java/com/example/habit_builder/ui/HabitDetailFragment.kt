package com.example.habit_builder.ui

import android.annotation.SuppressLint
import android.os.Bundle
import android.util.Log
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

    private var habitId: Int = -1
    private var habitName: String? = null
    private var habitDescription: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let { bundle ->
            habitId = bundle.getInt("habitId", -1)
            habitName = bundle.getString("habitName")
            habitDescription = bundle.getString("habitDescription")
        }
        Log.d("HabitDetailFragment", "onCreate: habitId=$habitId name=$habitName")
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_habit_detail, container, false)
    }

    @SuppressLint("SetTextI18n")
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val detailText = view.findViewById<TextView>(R.id.tv_habit_detail)
        val doneButton = view.findViewById<Button>(R.id.btn_mark_done)

        detailText.text = "Habit: ${habitName ?: "-"}\nDeskripsi: ${habitDescription ?: "-"}"

        doneButton.setOnClickListener {
            if (habitId == -1) {
                Toast.makeText(requireContext(), "Error: ID habit tidak tersedia", Toast.LENGTH_SHORT).show()
                Log.e("HabitDetailFragment", "Tombol selesai ditekan tapi habitId == -1")
                return@setOnClickListener
            }

            val success = habitViewModel.markHabitCompleted(habitId)
            if (success) {
                Toast.makeText(requireContext(), "Habit ditandai selesai", Toast.LENGTH_SHORT).show()
                Log.d("HabitDetailFragment", "Habit sukses ditandai selesai: id=$habitId")
                // kembali setelah sukses
                findNavController().navigateUp()
            } else {
                Toast.makeText(requireContext(), "Gagal: habit tidak ditemukan", Toast.LENGTH_SHORT).show()
                Log.e("HabitDetailFragment", "Gagal menandai selesai, id tidak ditemukan: id=$habitId")
            }
        }
    }
}
