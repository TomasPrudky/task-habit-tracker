package cz.dev.prudkytomas.task.habit.tracker.service.task.impl

import cz.dev.prudkytomas.task.habit.tracker.model.task.CreateTaskRequest
import cz.dev.prudkytomas.task.habit.tracker.model.task.ListTaskRequest
import cz.dev.prudkytomas.task.habit.tracker.model.task.TaskResponse
import cz.dev.prudkytomas.task.habit.tracker.model.task.UpdateTaskRequest
import cz.dev.prudkytomas.task.habit.tracker.repository.TaskRepository
import cz.dev.prudkytomas.task.habit.tracker.service.task.TaskService
import org.springframework.stereotype.Service

@Service
class TaskServiceImpl(
    val taskRepository: TaskRepository
) : TaskService{
    override fun create(createTaskRequest: CreateTaskRequest): TaskResponse {
        TODO("Not yet implemented")
    }

    override fun get(id: String): TaskResponse {
        TODO("Not yet implemented")
    }

    override fun update(id: String, updateTaskRequest: UpdateTaskRequest): TaskResponse {
        TODO("Not yet implemented")
    }

    override fun delete(id: String) {
        TODO("Not yet implemented")
    }

    override fun list(listTaskRequest: ListTaskRequest): List<TaskResponse> {
        TODO("Not yet implemented")
    }
}