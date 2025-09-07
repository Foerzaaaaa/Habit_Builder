package com.example.habit_builder.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.habit_builder.R
import com.example.habit_builder.adapter.HabitAdapter
import com.example.habit_builder.viewmodel.HabitViewModel
import com.google.android.material.floatingactionbutton.FloatingActionButton

class HomeFragment : Fragment() {

    private val habitViewModel: HabitViewModel by activityViewModels()
    private lateinit var habitAdapter: HabitAdapter
    private lateinit var recyclerView: RecyclerView
    private lateinit var fabAddHabit: FloatingActionButton

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_home, container, false)

        recyclerView = view.findViewById(R.id.rv_habit_list)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        fabAddHabit = view.findViewById(R.id.fab_add_habit)

        habitAdapter = HabitAdapter(listOf()) { habit ->
            val bundle = Bundle().apply {
                putInt("habitId", habit.id)               // wajib: kirim id
                putString("habitName", habit.name)
                putString("habitDescription", habit.description)
            }
            findNavController().navigate(R.id.action_homeFragment_to_habitDetailFragment, bundle)
        }

        recyclerView.adapter = habitAdapter

        fabAddHabit.setOnClickListener {
            findNavController().navigate(R.id.action_homeFragment_to_addHabitFragment)
        }

        return view
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        habitViewModel.habits.observe(viewLifecycleOwner) { habitList ->
            habitAdapter.updateData(habitList)
        }
    }
}
