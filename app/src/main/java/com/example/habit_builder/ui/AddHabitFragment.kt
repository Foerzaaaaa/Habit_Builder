package com.example.habit_builder.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.example.habit_builder.R
import com.example.habit_builder.data.Habit
import com.example.habit_builder.viewmodel.HabitViewModel

class AddHabitFragment : Fragment() {

    private val habitViewModel: HabitViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_add_habit, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val nameField = view.findViewById<EditText>(R.id.et_habit_name)
        val descField = view.findViewById<EditText>(R.id.et_habit_desc)
        val addButton = view.findViewById<Button>(R.id.btn_add_habit)

        addButton.setOnClickListener {
            val name = nameField.text.toString().trim()
            val desc = descField.text.toString().trim()
            if (name.isNotEmpty()) {
                val habit = Habit(
                    id = (0..1_000_000).random(),
                    name = name,
                    description = desc,
                    isCompleted = false,
                    points = 10
                )
                habitViewModel.addHabit(habit)
                findNavController().navigate(R.id.action_addHabitFragment_to_homeFragment)
            } else {
                nameField.error = getString(R.string.habit_name_hint)
            }
        }
    }
}
