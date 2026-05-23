package com.example.schedl.screens.dashboard

import android.app.Activity
import android.app.AlertDialog
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.widget.*
import androidx.drawerlayout.widget.DrawerLayout
import com.example.schedl.R
import com.example.schedl.data.Task
import com.example.schedl.screens.login.LoginActivity
import com.example.schedl.screens.profile.ProfileActivity
import java.util.*

class DashboardActivity : Activity(), DashboardContract.View {

    private lateinit var presenter: DashboardContract.Presenter
    private lateinit var taskAdapter: TaskAdapter
    private lateinit var taskList: MutableList<Task>
    private lateinit var drawerLayout: DrawerLayout
    private lateinit var menuButton: ImageButton
    private lateinit var notificationButton: ImageButton
    private lateinit var calendarView: CalendarView
    private var selectedDate: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)

        presenter = DashboardPresenter(this, DashboardModel())

        drawerLayout = findViewById(R.id.drawerLayout)
        menuButton = findViewById(R.id.menuButton)
        notificationButton = findViewById(R.id.notificationButton)
        calendarView = findViewById(R.id.calendarView)

        val addTaskBtn = findViewById<Button>(R.id.buttonAddTask)
        val viewTaskBtn = findViewById<Button>(R.id.buttonViewTasks)

        val menuProfile = findViewById<Button>(R.id.menuProfile)
        val menuLogout = findViewById<Button>(R.id.menuLogout)

        taskList = mutableListOf()
        taskAdapter = TaskAdapter(this, taskList)
        presenter.loadTasks()

        calendarView.setOnDateChangeListener { _, year, month, dayOfMonth ->
            selectedDate = "$dayOfMonth/${month + 1}/$year"
        }

        menuButton.setOnClickListener {
            drawerLayout.openDrawer(androidx.core.view.GravityCompat.START)
        }

        notificationButton.setOnClickListener {
            showUpcomingTasksDialog()
        }

        addTaskBtn.setOnClickListener {
            if (selectedDate.isEmpty()) {
                val calendar = Calendar.getInstance()
                selectedDate = "${calendar.get(Calendar.DAY_OF_MONTH)}/${calendar.get(Calendar.MONTH) + 1}/${calendar.get(Calendar.YEAR)}"
            }
            showAddTaskDialog()
        }

        viewTaskBtn.setOnClickListener {
            showTasksDialog()
        }

        menuProfile.setOnClickListener {
            val intent = Intent(this, ProfileActivity::class.java)
            startActivity(intent)
            drawerLayout.closeDrawer(androidx.core.view.GravityCompat.START)
        }

        menuLogout.setOnClickListener {
            presenter.onLogoutClicked()
            drawerLayout.closeDrawer(androidx.core.view.GravityCompat.START)
        }
    }

    private fun showAddTaskDialog() {
        val dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_add_task, null)

        val titleEt = dialogView.findViewById<EditText>(R.id.editTextTaskTitle)
        val descEt = dialogView.findViewById<EditText>(R.id.editTextTaskDescription)
        val fromHourEt = dialogView.findViewById<EditText>(R.id.editTextTimeFromHour)
        val fromMinuteEt = dialogView.findViewById<EditText>(R.id.editTextTimeFromMinute)
        val toHourEt = dialogView.findViewById<EditText>(R.id.editTextTimeToHour)
        val toMinuteEt = dialogView.findViewById<EditText>(R.id.editTextTimeToMinute)
        val fromAmPmSpinner = dialogView.findViewById<Spinner>(R.id.spinnerTimeFromAmPm)
        val toAmPmSpinner = dialogView.findViewById<Spinner>(R.id.spinnerTimeToAmPm)
        val dateText = dialogView.findViewById<TextView>(R.id.textViewDate)

        // Setup AM/PM spinners
        val amPmOptions = arrayOf("AM", "PM")
        val fromAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, amPmOptions)
        val toAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, amPmOptions)
        fromAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        toAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        fromAmPmSpinner.adapter = fromAdapter
        toAmPmSpinner.adapter = toAdapter

        // Set default times
        fromHourEt.setText("9")
        fromMinuteEt.setText("00")
        toHourEt.setText("10")
        toMinuteEt.setText("00")
        fromAmPmSpinner.setSelection(0) // AM
        toAmPmSpinner.setSelection(0)   // AM

        dateText.text = "Date: $selectedDate"

        val dialog = AlertDialog.Builder(this)
            .setTitle("Add Task")
            .setView(dialogView)
            .setPositiveButton("Add") { _, _ ->
                val fromTime = formatTime(
                    fromHourEt.text.toString(),
                    fromMinuteEt.text.toString(),
                    fromAmPmSpinner.selectedItem.toString()
                )
                val toTime = formatTime(
                    toHourEt.text.toString(),
                    toMinuteEt.text.toString(),
                    toAmPmSpinner.selectedItem.toString()
                )

                presenter.addTask(
                    titleEt.text.toString(),
                    descEt.text.toString(),
                    fromTime,
                    toTime,
                    selectedDate
                )
            }
            .setNegativeButton("Cancel", null)
            .create()

        dialog.show()

        // Adjust dialog width
        dialog.window?.setLayout(
            (resources.displayMetrics.widthPixels * 0.9).toInt(),
            android.view.ViewGroup.LayoutParams.WRAP_CONTENT
        )
    }

    private fun formatTime(hour: String, minute: String, amPm: String): String {
        var hourInt = hour.toIntOrNull() ?: 0
        val minuteInt = minute.toIntOrNull() ?: 0

        // Validate hour range
        hourInt = when {
            hourInt > 12 -> 12
            hourInt < 1 -> 1
            else -> hourInt
        }

        val formattedMinute = if (minuteInt < 10) "0$minuteInt" else minuteInt.toString()

        return "$hourInt:$formattedMinute $amPm"
    }

    private fun showTasksDialog() {
        if (taskList.isEmpty()) {
            showMessage("No tasks available. Add some tasks first!")
            return
        }

        val dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_tasks, null)
        val listView = dialogView.findViewById<ListView>(R.id.dialogListViewTasks)
        val dialogAdapter = TaskAdapter(this, taskList)

        listView.adapter = dialogAdapter

        listView.setOnItemClickListener { _, _, position, _ ->
            presenter.onTaskClicked(position)
        }

        listView.setOnItemLongClickListener { _, _, position, _ ->
            presenter.onTaskLongClicked(position)
            dialogAdapter.notifyDataSetChanged()
            true
        }

        AlertDialog.Builder(this)
            .setTitle("My Tasks")
            .setView(dialogView)
            .setPositiveButton("Close", null)
            .show()
    }

    private fun showUpcomingTasksDialog() {
        val upcomingTasks = presenter.getUpcomingTasksList()

        if (upcomingTasks.isEmpty()) {
            AlertDialog.Builder(this)
                .setTitle("Upcoming Tasks")
                .setMessage("No upcoming tasks!")
                .setPositiveButton("OK", null)
                .show()
            return
        }

        val dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_upcoming_task, null)
        val listView = dialogView.findViewById<ListView>(R.id.listViewUpcomingTasks)

        val adapter = ArrayAdapter<String>(this, android.R.layout.simple_list_item_1,
            upcomingTasks.map { task -> "${task.title} - ${task.date} at ${task.timeFrom}" })
        listView.adapter = adapter

        listView.setOnItemClickListener { _, _, position, _ ->
            val task = upcomingTasks[position]
            showTaskDetails(task)
        }

        AlertDialog.Builder(this)
            .setTitle("Upcoming Tasks (${upcomingTasks.size})")
            .setView(dialogView)
            .setPositiveButton("Close", null)
            .show()
    }

    override fun showTaskDetails(task: Task) {
        AlertDialog.Builder(this)
            .setTitle(task.title)
            .setMessage("Description: ${task.description}\n\nDate: ${task.date}\nTime: ${task.timeFrom} - ${task.timeTo}")
            .setPositiveButton("OK", null)
            .show()
    }

    override fun displayTasks(tasks: MutableList<Task>) {
        taskList.clear()
        taskList.addAll(tasks.sortedBy { it.timestamp })
        taskAdapter.notifyDataSetChanged()
        updateNotificationBadge()
    }

    private fun updateNotificationBadge() {
        val upcomingCount = presenter.getUpcomingTasksCount()
        if (upcomingCount > 0) {
            notificationButton.setImageResource(R.drawable.ic_notifications_active)
        } else {
            notificationButton.setImageResource(R.drawable.ic_notifications)
        }
    }

    override fun showMessage(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }

    override fun navigateToProfile() {
        startActivity(Intent(this, ProfileActivity::class.java))
    }

    override fun navigateToLogin() {
        startActivity(Intent(this, LoginActivity::class.java))
        finish()
    }
}