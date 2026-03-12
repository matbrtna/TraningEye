package cz.cvut.fel.zan.api

data class TrainingResponse(
    var id: Int,
    var type: String,
    var location: String,
    var date: String,
    var description: String,
    var burntCalories: Int,
    var duration: Int
)
