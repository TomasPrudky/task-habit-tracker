package cz.dev.prudkytomas.task.habit.tracker.model.task

import TaskStatus

data class TaskResponse(
    val id: String,
    val title: String,
    val description: String?,
    val dueDate: String,
    val status: TaskStatus
)
