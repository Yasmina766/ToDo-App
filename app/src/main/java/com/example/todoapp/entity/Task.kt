package com.example.todoapp.entity
import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.Ignore
import androidx.room.PrimaryKey

@Entity
data class Task (
    @PrimaryKey(autoGenerate = true)
    var id: Int? = null,

    var title: String? = null,
    var description: String? = null,
    var date: Long? = null,
    var time: Long? = null,
    var isDone: Boolean = false,

    @Ignore
    var creator: String? = null
)
 //make only id val for not changing
