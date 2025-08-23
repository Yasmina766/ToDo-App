package com.example.todoapp.fragments.todoList.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.constraintlayout.helper.widget.Carousel
import androidx.recyclerview.widget.RecyclerView
import com.example.todoapp.databinding.FragmentListBinding
import com.example.todoapp.databinding.ItemTaskBinding
import com.example.todoapp.fragments.todoList.TaskDM

class TaskAdapter(private val tasks: List<TaskDM>): RecyclerView.Adapter<TaskAdapter.TaskViewHolder>() {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): TaskViewHolder {
        val context=parent.context
        val layoutInflater= LayoutInflater.from(context)
        val binding= ItemTaskBinding.inflate(layoutInflater,parent,false)
        return TaskViewHolder(binding)
    }

    override fun onBindViewHolder(holder: TaskViewHolder, position: Int) {
        val item = tasks.get(position)
        holder.bind(item)
    }

    override fun getItemCount(): Int {
        return tasks.size
    }

    class TaskViewHolder(private val binding: ItemTaskBinding): RecyclerView.ViewHolder(binding.root){
        fun bind(item : TaskDM)
        {
            binding.taskTitleTextView.text=item.title
            binding.timeTextView.text=item.date.toString()
        }
    }
}