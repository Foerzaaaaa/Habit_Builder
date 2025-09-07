// Data class untuk menyimpan informasi habit
package com.example.habit_builder.data

data class Habit(
    val id: Int,              // ID unik untuk tiap habit
    val name: String,         // Nama habit
    val description: String,  // Deskripsi habit
    var isCompleted: Boolean, // Status: sudah selesai atau belum
    var points: Int           // Poin untuk habit ini
)
