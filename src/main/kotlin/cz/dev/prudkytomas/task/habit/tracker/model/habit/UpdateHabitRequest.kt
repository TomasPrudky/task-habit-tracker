package cz.dev.prudkytomas.task.habit.tracker.model.habit

import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull

data class UpdateHabitRequest (

    @field:NotBlank
    val name: String,

    @field:NotNull
    val frequency: Int,

    val streakCount: Int
)