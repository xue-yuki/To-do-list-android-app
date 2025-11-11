package com.erlangga.todolist.data.model

data class Task(
    val id: String,
    val title: String,
    val description: String,
    val startTime: String,
    val endTime: String,
    val category: TaskCategory,
    val priority: TaskPriority,
    val iconType: TaskIcon,
    var isCompleted: Boolean = false
) {
    fun getTimeRange(): String = "$startTime - $endTime"
}

enum class TaskCategory(val displayName: String) {
    STUDY("Study"),
    SPORT("Sport"),
    WORK("Work"),
    HOME("Home"),
    OTHER("Other")
}

enum class TaskPriority {
    HIGH,
    MEDIUM,
    LOW
}

enum class TaskIcon {
    NOTES,
    RUNNING,
    BRIEFCASE,
    HOME,
    OTHER
}


