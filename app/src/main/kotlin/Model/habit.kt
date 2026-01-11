package Model

data class Habit(
    val id: Int = 0,
    val name: String,
    val target: Int,
    val period: Period
)
