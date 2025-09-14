package cz.dev.prudkytomas.task.habit.tracker.service.habit

import cz.dev.prudkytomas.task.habit.tracker.model.habit.CreateHabitRequest
import cz.dev.prudkytomas.task.habit.tracker.model.habit.HabitResponse
import cz.dev.prudkytomas.task.habit.tracker.model.habit.ListHabitRequest
import cz.dev.prudkytomas.task.habit.tracker.model.habit.UpdateHabitRequest

interface HabitService {

    fun create(createHabitRequest: CreateHabitRequest): HabitResponse

    fun get(id: String): HabitResponse

    fun update(id: String, updateHabitRequest: UpdateHabitRequest): HabitResponse

    fun delete(id: String)

    fun list(listHabitRequest: ListHabitRequest): List<HabitResponse>
}