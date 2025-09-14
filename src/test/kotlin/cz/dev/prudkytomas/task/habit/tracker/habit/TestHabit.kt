package cz.dev.prudkytomas.task.habit.tracker.habit

import Habit
import cz.dev.prudkytomas.task.habit.tracker.repository.HabitRepository
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest

@SpringBootTest
class TestHabit {

    @Autowired
    lateinit var habitRepository: HabitRepository

    @Test
    fun main() {
        val habit = Habit(name = "Cvičení", frequency = 3, streakCount = 0)
        habitRepository.save(habit)
    }
}