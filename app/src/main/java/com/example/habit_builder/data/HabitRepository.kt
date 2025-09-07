// Repository untuk menyimpan & mengambil data habit
package com.example.habit_builder.data

class HabitRepository {

    // Data dummy, nanti bisa diganti pakai Room DB atau SharedPreferences
    private val habitList = mutableListOf<Habit>()

    fun getHabits(): List<Habit> {
        return habitList
    }

    fun addHabit(habit: Habit) {
        habitList.add(habit)
    }

    fun updateHabit(habit: Habit) {
        val index = habitList.indexOfFirst { it.id == habit.id }
        if (index != -1) {
            habitList[index] = habit
        }
    }

    fun deleteHabit(id: Int) {
        habitList.removeAll { it.id == id }
    }

    fun getCompletedPoints(): Int {
        return habitList.filter { it.isCompleted }.sumOf { it.points }
    }
}
