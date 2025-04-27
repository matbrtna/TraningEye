import cz.cvut.fel.zan.SortType
import cz.cvut.fel.zan.entity.Training


data class TrainingState(
    val trainings: List<Training> = emptyList(),
    val type: String = "",
    val location: String = "",
    val date: String = "",
    val description: String = "",
    val burntCalories: Int = 0,
    val duration: Int = 0,
    val isAddingTraining: Boolean = false,
    val sortType: SortType = SortType.ID
)