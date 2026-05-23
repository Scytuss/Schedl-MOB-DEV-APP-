package com.example.schedl.screens.dashboard

import com.example.schedl.data.Task

interface DashboardContract {

    interface View {
        fun showMessage(message: String)
        fun navigateToProfile()
        fun navigateToLogin()
        fun displayTasks(tasks: MutableList<Task>)
        fun showTaskDetails(task: Task)
    }

    interface Presenter {
        fun loadTasks()
        fun addTask(
            title: String,
            description: String,
            timeFrom: String,
            timeTo: String,
            date: String
        )
        fun onTaskClicked(position: Int)
        fun onTaskLongClicked(position: Int)
        fun onProfileClicked()
        fun onLogoutClicked()
        fun getUpcomingTasksList(): List<Task>
        fun getUpcomingTasksCount(): Int
    }
}