package cz.cvut.fel.zan.api

data class TrainingRequest(
    var id: Int = 0,
    var type: String = "None",
    var location: String = "None",
    var date: String = "01/01/2000",
    val description: String = "None",
    val burntCalories: Int = 0,
    val duration: Int = 0
)
