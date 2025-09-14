package cz.dev.prudkytomas.task.habit.tracker.service.task

import cz.dev.prudkytomas.task.habit.tracker.model.task.CreateTaskRequest
import cz.dev.prudkytomas.task.habit.tracker.model.task.ListTaskRequest
import cz.dev.prudkytomas.task.habit.tracker.model.task.TaskResponse
import cz.dev.prudkytomas.task.habit.tracker.model.task.UpdateTaskRequest

interface TaskService {

    fun create(createTaskRequest: CreateTaskRequest): TaskResponse

    fun get(id: String): TaskResponse

    fun update(id: String, updateTaskRequest: UpdateTaskRequest): TaskResponse

    fun delete(id: String)

    fun list(listTaskRequest: ListTaskRequest): List<TaskResponse>
}