package com.example.habit_builder.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.habit_builder.data.Habit

class HabitViewModel : ViewModel() {

    private val _habits = MutableLiveData<List<Habit>>(emptyList())
    private val _totalPoints = MutableLiveData(0)
    val totalPoints: LiveData<Int> = _totalPoints

    private val _level = MutableLiveData(1)
    val level: LiveData<Int> = _level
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

            val newPoints = (_totalPoints.value ?: 0) + 10
            _totalPoints.value = newPoints

            val currentLevel = _level.value ?: 1
            if (newPoints >= currentLevel * 50) {
                _level.value = currentLevel + 1
            }

            currentList.removeAt(index)
            _habits.value = currentList.toList()
        }
        return true
    }


    fun getTotalPoints(): Int {
        return _habits.value.orEmpty().sumOf { it.points }
    }

    fun deleteHabit(habitId: Int) {
        val currentList = _habits.value?.toMutableList() ?: return
        val habitToRemove = currentList.find { it.id == habitId }
        if (habitToRemove != null) {
            currentList.remove(habitToRemove)
            _habits.value = currentList
        }
    }
}
