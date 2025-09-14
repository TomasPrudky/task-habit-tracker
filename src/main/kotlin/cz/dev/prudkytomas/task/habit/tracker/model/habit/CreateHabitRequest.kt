package cz.dev.prudkytomas.task.habit.tracker.model.habit

import jakarta.validation.constraints.Min
import jakarta.validation.constraints.NotBlank

data class CreateHabitRequest(

    @field:NotBlank
    val id: String?,

    @field:NotBlank
    val name: String,

    @field:Min(1)
    val frequency: Int,
)
