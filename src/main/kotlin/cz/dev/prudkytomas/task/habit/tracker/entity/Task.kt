import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull
import org.springframework.data.annotation.Id
import org.springframework.data.mongodb.core.mapping.Document
import java.time.LocalDate

enum class TaskStatus {
    PENDING,
    IN_PROGRESS,
    DONE
}

@Document("tasks")
data class Task (

    @Id
    val id: String? = null,

    @field:NotBlank
    val title: String,


    val description: String? = null,

    @field:NotNull
    val dueDate: LocalDate,

    @field:NotNull
    val status: TaskStatus = TaskStatus.PENDING
)