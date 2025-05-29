package cz.cvut.fel.zan.api

import java.time.LocalDate

data class TrainingRequest(
    var id: Int = 0,

    var type: String = "None",
    var location: String = "None",
    var date: String="01/01/2000",
    val trainingDescription: String = "None",
    val description: String = "None",
    val burntCalories: Int = 0,
    val duration: Int = 0
)