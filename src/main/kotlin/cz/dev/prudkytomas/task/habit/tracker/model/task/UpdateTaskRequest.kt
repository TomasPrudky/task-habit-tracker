package cz.dev.prudkytomas.task.habit.tracker.model.task

import TaskStatus
import java.time.LocalDate

data class UpdateTaskRequest (

    val title: String,
    val description: String?,
    val dueDate: LocalDate,
    val status: TaskStatus
)