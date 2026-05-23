package com.example.schedl.screens.dashboard

import com.example.schedl.data.Task
import java.text.SimpleDateFormat
import java.util.*

class DashboardPresenter(
    private val view: DashboardContract.View,
    private val model: DashboardModel
) : DashboardContract.Presenter {

    override fun loadTasks() {
        view.displayTasks(model.getTasks())
    }

    override fun addTask(
        title: String,
        description: String,
        timeFrom: String,
        timeTo: String,
        date: String
    ) {
        if (title.isEmpty() || description.isEmpty()
            || timeFrom.isEmpty() || timeTo.isEmpty() || date.isEmpty()
        ) {
            view.showMessage("Please fill all fields")
            return
        }

        val task = Task(title, description, timeFrom, timeTo, date)
        model.addTask(task)
        view.displayTasks(model.getTasks())
        view.showMessage("Task Added Successfully!")
    }

    override fun onTaskClicked(position: Int) {
        val task = model.getTasks()[position]
        view.showTaskDetails(task)
    }

    override fun onTaskLongClicked(position: Int) {
        val task = model.getTasks()[position]
        model.removeTask(position)
        view.displayTasks(model.getTasks())
        view.showMessage("${task.title} removed")
    }

    override fun onProfileClicked() {
        view.navigateToProfile()
    }

    override fun onLogoutClicked() {
        if (model.performLogout()) {
            view.navigateToLogin()
        } else {
            view.showMessage("Logout Failed")
        }
    }

    override fun getUpcomingTasksList(): List<Task> {
        val allTasks = model.getTasks()
        val currentTime = System.currentTimeMillis()

        return allTasks.filter { task ->
            val taskTimestamp = getTaskTimestamp(task)
            taskTimestamp >= currentTime
        }.sortedBy { getTaskTimestamp(it) }
    }

    override fun getUpcomingTasksCount(): Int {
        return getUpcomingTasksList().size
    }

    private fun getTaskTimestamp(task: Task): Long {
        return try {
            val dateFormat = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault())
            val timeParts = task.timeFrom.split(":")
            val hour = timeParts[0].toInt()
            val minute = timeParts[1].toInt()
            val dateTimeString = "${task.date} $hour:$minute"
            dateFormat.parse(dateTimeString)?.time ?: 0
        } catch (e: Exception) {
            task.timestamp
        }
    }
}