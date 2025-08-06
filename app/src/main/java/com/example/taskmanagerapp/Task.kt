package com.example.taskmanagerapp

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity(tableName="task_data_table")
data class Task(

    //
    @ColumnInfo(name="title")
    val title: String,

    @ColumnInfo(name = "description")
    val description: String,

    @ColumnInfo(name="isCompleted")
    val isCompleted: Boolean,
    @PrimaryKey(autoGenerate = true) var id:Int=0
)
