package cz.dev.prudkytomas.task.habit.tracker.repository

import Task
import org.springframework.data.mongodb.repository.MongoRepository

interface TaskRepository : MongoRepository<Task, String> {
}