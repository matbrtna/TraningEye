package cz.cvut.fel.zan

import cz.cvut.fel.zan.entity.Training

sealed interface TrainingEvent {
    object SaveTraining : TrainingEvent
    data class SetType(val type: String) : TrainingEvent
    data class SetLocation(val location: String) : TrainingEvent
    data class SetDate(val date: String) : TrainingEvent
    data class SetDescription(val description: String) : TrainingEvent
    data class SetBurntCalories(val burntCalories: Int) : TrainingEvent
    data class SetDuration(val duration: Int) : TrainingEvent
    object ShowDialog : TrainingEvent
    object HideDialog : TrainingEvent
    data class SortTrainings(val sortType: SortType) : TrainingEvent
    data class DeleteTraining(val training: Training) : TrainingEvent
}