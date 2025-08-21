package com.example.todoapp

import android.os.Binder
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import com.example.todoapp.database.MyDatabase
import com.example.todoapp.databinding.ActivityMainBinding
import com.example.todoapp.databinding.FragmentAddTodoBinding
import com.example.todoapp.fragments.addTodo.AddTodoBottomSheetFragment
import com.example.todoapp.fragments.todoList.TodosListFragment
import com.example.todoapp.settings.TodoSettingsFragment

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        MyDatabase.getInstance().tasksDao().getAllTasks()
        initViews()
    }
    private fun showFragment(fragment: Fragment)
    {
        supportFragmentManager.beginTransaction().replace(binding.todoFragmentContainer.id,fragment).commit()
    }

    private fun initViews() {
//        val fragment = TodosListFragment()
//        supportFragmentManager.beginTransaction().show(fragment).commit()
        binding.fabMain.setOnClickListener {
            val bottomSheetFragment= AddTodoBottomSheetFragment()
            bottomSheetFragment.show(supportFragmentManager,null)
        }
        binding.todoBottomNavigationView.setOnItemSelectedListener {
            when(it.itemId)
            {
                R.id.navigation_list->showFragment(TodosListFragment())
                R.id.navigation_setting->showFragment(TodoSettingsFragment())
            }
            return@setOnItemSelectedListener true
        }
        binding.todoBottomNavigationView.selectedItemId = R.id.navigation_list
    }
}