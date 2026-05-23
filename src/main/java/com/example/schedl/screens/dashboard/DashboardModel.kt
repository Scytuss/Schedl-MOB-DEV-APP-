package com.example.schedl.screens.dashboard

import com.example.schedl.data.Task

class DashboardModel {

    private val taskList = mutableListOf<Task>()

    fun getTasks(): MutableList<Task> = taskList

    fun addTask(task: Task) {
        taskList.add(task)
    }

    fun removeTask(position: Int) {
        taskList.removeAt(position)
    }

    fun performLogout(): Boolean = true
}