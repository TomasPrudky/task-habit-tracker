package cz.dev.prudkytomas.task.habit.tracker.service.habit.impl

import cz.dev.prudkytomas.task.habit.tracker.model.habit.CreateHabitRequest
import cz.dev.prudkytomas.task.habit.tracker.model.habit.HabitResponse
import cz.dev.prudkytomas.task.habit.tracker.model.habit.ListHabitRequest
import cz.dev.prudkytomas.task.habit.tracker.model.habit.UpdateHabitRequest
import cz.dev.prudkytomas.task.habit.tracker.repository.HabitRepository
import cz.dev.prudkytomas.task.habit.tracker.service.habit.HabitService
import org.springframework.stereotype.Service

@Service
class HabitServiceImpl(
    val habitRepository: HabitRepository
) : HabitService {
    override fun create(createHabitRequest: CreateHabitRequest): HabitResponse {
        TODO("Not yet implemented")
    }

    override fun get(id: String): HabitResponse {
        TODO("Not yet implemented")
    }

    override fun update(id: String, updateHabitRequest: UpdateHabitRequest): HabitResponse {
        TODO("Not yet implemented")
    }

    override fun delete(id: String) {
        TODO("Not yet implemented")
    }

    override fun list(listHabitRequest: ListHabitRequest): List<HabitResponse> {
        TODO("Not yet implemented")
    }
}