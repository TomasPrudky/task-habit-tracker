import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull
import org.springframework.data.annotation.Id
import org.springframework.data.mongodb.core.mapping.Document


@Document("habits")
data class Habit (

    @Id
    val id: String? = null,

    @field:NotBlank
    val name: String,

    @field:NotNull
    val frequency: Int,

    val streakCount: Int = 0
)