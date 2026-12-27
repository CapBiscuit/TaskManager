package com.example.taskmanager.data.repository

import com.example.taskmanager.data.database.TaskDao
import com.example.taskmanager.data.database.TaskEntity

class TaskRepository(
    private val taskDao: TaskDao
) {

    val tasks = taskDao.getAllTasks()

    suspend fun addTask(task: TaskEntity) {
        taskDao.insert(task)
    }

    suspend fun updateTask(task: TaskEntity) {
        taskDao.update(task)
    }

    suspend fun deleteTask(task: TaskEntity) {
        taskDao.delete(task)
    }
}