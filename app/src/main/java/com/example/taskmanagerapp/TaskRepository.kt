package com.example.taskmanagerapp

class TaskRepository(private val dao: TaskDao) {
    val tasks = dao.getAllTasks()

    suspend fun insert(task: Task){
        return dao.insertTask(task)
    }
    suspend fun delete(task: Task){
        return dao.deleteTask(task)
    }

}