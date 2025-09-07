package com.example.habit_builder.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.habit_builder.data.Habit

class HabitViewModel : ViewModel() {

    private val _habits = MutableLiveData<List<Habit>>(emptyList())
    val habits: LiveData<List<Habit>> get() = _habits

    // Add new habit
    fun addHabit(habit: Habit) {
        _habits.value = _habits.value.orEmpty() + habit
    }

    // Mark habit as completed
    fun markHabitCompleted(habitId: Int) {
        _habits.value = _habits.value.orEmpty().map { habit ->
            if (habit.id == habitId) habit.copy(isCompleted = true) else habit
        }
    }

    // Total points
    fun getTotalPoints(): Int {
        return _habits.value.orEmpty().sumOf { it.points }
    }
}
