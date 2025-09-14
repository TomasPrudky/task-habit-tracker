package cz.dev.prudkytomas.task.habit.tracker.repository

import Habit
import org.springframework.data.mongodb.repository.MongoRepository

interface HabitRepository : MongoRepository<Habit, String> {
}