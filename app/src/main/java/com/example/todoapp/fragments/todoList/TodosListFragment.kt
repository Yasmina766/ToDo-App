package com.example.todoapp.fragments.todoList

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.todoapp.databinding.FragmentAddTodoBinding
import com.example.todoapp.databinding.FragmentListBinding
import com.example.todoapp.fragments.todoList.adapter.TaskAdapter
import java.util.Date

class TodosListFragment: Fragment() {
    private lateinit var binding: FragmentListBinding
    private lateinit var taskList: MutableList<TaskDM>
    private lateinit var adapter: TaskAdapter
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentListBinding.inflate(layoutInflater,container,false)
        return binding.root
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        taskList=mutableListOf()
        taskList.add(TaskDM("Play BasketBall 1",date = Date()))
        taskList.add(TaskDM("Play BasketBall 2",date = Date()))
        taskList.add(TaskDM("Play BasketBall 3", date = Date()))
        for (i in 0 .. 20)
        {
            taskList.add(TaskDM("Play FootBall +$i",date = Date()))
        }
        adapter= TaskAdapter(taskList)
        binding.taskRecyclerView.adapter=adapter
    }
}