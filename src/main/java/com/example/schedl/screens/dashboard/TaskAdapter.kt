package com.example.schedl.screens.dashboard

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.TextView
import com.example.schedl.R
import com.example.schedl.data.Task

class TaskAdapter(
    context: Context,
    private val tasks: MutableList<Task>
) : ArrayAdapter<Task>(context, 0, tasks) {

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {

        val view = convertView ?: LayoutInflater.from(context)
            .inflate(R.layout.item_task, parent, false)

        val task = tasks[position]

        val title = view.findViewById<TextView>(R.id.textTitle)
        val description = view.findViewById<TextView>(R.id.textDescription)
        val time = view.findViewById<TextView>(R.id.textTime)

        title.text = task.title
        description.text = task.description
        time.text = "From: ${task.timeFrom} - ${task.timeTo}"

        return view
    }
}