package cz.dev.prudkytomas.task.habit.tracker.model.habit

data class HabitResponse(

    val id: String,
    val name: String,
    val frequency: Int,
    val streakCount: Int
)
