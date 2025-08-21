package com.example.todoapp.database

import android.app.Application

class MyApplication: Application() {
    override fun onCreate() {
        super.onCreate()
        MyDatabase.init(this)
    }
}