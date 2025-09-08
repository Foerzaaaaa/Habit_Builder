package com.example.habit_builder.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.habit_builder.data.Habit

class HabitViewModel : ViewModel() {

    private val _habits = MutableLiveData<List<Habit>>(emptyList())
    val habits: LiveData<List<Habit>> get() = _habits

    fun addHabit(habit: Habit) {
        val currentList = _habits.value.orEmpty().toMutableList()
        currentList.add(habit)
        _habits.value = currentList.toList()
    }

    fun getHabitById(id: Int): Habit? {
        return _habits.value?.firstOrNull { it.id == id }
    }

    fun markHabitCompleted(id: Int): Boolean {
        val currentList = _habits.value.orEmpty().toMutableList()
        val index = currentList.indexOfFirst { it.id == id }
        if (index == -1) return false

        val habit = currentList[index]
        if (!habit.isCompleted) {
            currentList[index] = habit.copy(isCompleted = true)
            _habits.value = currentList.toList()
        }
        return true
    }

    fun getTotalPoints(): Int {
        return _habits.value.orEmpty().sumOf { it.points }
    }
}
