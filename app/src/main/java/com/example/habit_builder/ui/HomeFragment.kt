package com.example.habit_builder.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import android.widget.Button
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.habit_builder.R
import com.example.habit_builder.adapter.HabitAdapter
import com.example.habit_builder.data.Habit
import com.example.habit_builder.viewmodel.HabitViewModel
import com.google.android.material.floatingactionbutton.FloatingActionButton

class HomeFragment : Fragment() { 

    private val habitViewModel: HabitViewModel by activityViewModels()
    private lateinit var habitAdapter: HabitAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_home, container, false)

        val recyclerView = view.findViewById<RecyclerView>(R.id.rv_habit_list)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        habitAdapter = HabitAdapter(emptyList()) { habit: Habit ->
            val bundle = Bundle().apply { putInt("habitId", habit.id) }
            findNavController().navigate(R.id.action_homeFragment_to_habitDetailFragment, bundle)
        }
        recyclerView.adapter = habitAdapter

        val fab = view.findViewById<FloatingActionButton>(R.id.fab_add_habit)
        fab.setOnClickListener {
            findNavController().navigate(R.id.action_homeFragment_to_addHabitFragment)
        }

        val btnStats = view.findViewById<Button>(R.id.btn_view_stats)
        btnStats.setOnClickListener {
            findNavController().navigate(R.id.action_homeFragment_to_statsFragment)
        }

        return view
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        habitViewModel.habits.observe(viewLifecycleOwner) { habitList ->
            habitAdapter.updateData(habitList)
        }
    }

    // Dipanggil ketika Fragment terlihat ke user
    override fun onStart() {
        super.onStart()
    }

    // Dipanggil ketika Fragment aktif dan bisa diinteraksi user
    override fun onResume() {
        super.onResume()
    }

    // Dipanggil ketika Fragment berhenti sejenak (misalnya ada activity lain di atasnya)
    override fun onPause() {
        super.onPause()
    }

    // Dipanggil ketika Fragment tidak lagi terlihat
    override fun onStop() {
        super.onStop()
    }

    // Dipanggil ketika View Fragment dihancurkan (misalnya keluar dari fragment)
    override fun onDestroyView() {
        super.onDestroyView()
    }

    // Dipanggil ketika Fragment benar-benar dihancurkan
    override fun onDestroy() {
        super.onDestroy()
    }

    // Dipanggil terakhir ketika Fragment dilepas dari Activity
    override fun onDetach() {
        super.onDetach()
    }
}
