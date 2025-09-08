package com.example.habit_builder.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.habit_builder.R
import com.example.habit_builder.data.Habit

class HabitAdapter(
    private var habitList: List<Habit>,
    private val onHabitClick: (Habit) -> Unit
) : RecyclerView.Adapter<HabitAdapter.HabitViewHolder>() {

    inner class HabitViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val nameText: TextView = itemView.findViewById(R.id.tv_habit_name)
        val descText: TextView = itemView.findViewById(R.id.tv_habit_desc)
        val pointsText: TextView = itemView.findViewById(R.id.tv_habit_points)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HabitViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_habit, parent, false)
        return HabitViewHolder(view)
    }

    override fun onBindViewHolder(holder: HabitViewHolder, position: Int) {
        val habit = habitList[position]
        holder.nameText.text = habit.name
        holder.descText.text = habit.description
        holder.pointsText.text = "${habit.points} pts"
        holder.itemView.setOnClickListener { onHabitClick(habit) }
    }

    override fun getItemCount(): Int = habitList.size

    fun updateData(newList: List<Habit>) {
        habitList = newList
        notifyDataSetChanged()
    }
}
