package cz.dev.prudkytomas.task.habit.tracker.model.task

import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull

data class CreateTaskRequest(

    @field:NotBlank
    val id: String?,

    @field:NotBlank
    val name: String,

    @field:NotNull
    val frequency: Int
)
