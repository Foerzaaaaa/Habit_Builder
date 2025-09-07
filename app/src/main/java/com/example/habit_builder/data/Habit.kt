package com.example.habit_builder.data

data class Habit(
    val id: Int,
    val name: String,
    val description: String,
    val isCompleted: Boolean = false,
    val points: Int = 0
)
