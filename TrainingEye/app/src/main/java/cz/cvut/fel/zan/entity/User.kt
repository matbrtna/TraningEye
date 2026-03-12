package cz.cvut.fel.zan.entity

data class User(
    var username: String = "ZanUser",
    var name: String = "Matous",
    var lastName: String = "Brnta",
    var weight: Float = 80f,
    var height: Float = 180f
) {
    val bmi: Float get() = if (height > 0f) weight / (height * height) else 0f
}