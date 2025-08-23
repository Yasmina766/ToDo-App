package com.example.todoapp.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.todoapp.database.dao.TasksDao
import com.example.todoapp.entity.Task

@Database(entities = [Task::class], version = 1, exportSchema = true)
abstract class MyDatabase: RoomDatabase() {
    abstract fun tasksDao(): TasksDao
    companion object{
        private var myDatabase: MyDatabase?=null
        private val DATABASE_NAME="tasks"

        fun init(applicationContext: Context)
        {
            if(myDatabase==null)
            {
                myDatabase= Room.databaseBuilder(applicationContext, MyDatabase::class.java,DATABASE_NAME)
                                .allowMainThreadQueries().fallbackToDestructiveMigration(false)
                    .build()
            }
        }
        fun getInstance(): MyDatabase{
            return myDatabase!!
        }
    }

}
