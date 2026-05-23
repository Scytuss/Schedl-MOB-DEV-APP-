package com.example.schedl.data

data class Task(
    val title: String,
    val description: String,
    val timeFrom: String,
    val timeTo: String,
    val date: String = "",
    val timestamp: Long = System.currentTimeMillis() // For sorting
) {
    fun getFormattedTime(): String {
        return "$timeFrom - $timeTo"
    }
}