package Classwork.world

class Quest(
    title: String,
    val duration: Int,
    reward: Int,
    val difficulty: String,
    val questType: QuestType
): Mission(title, reward) {
    fun printInfo() {
        println("Название квеста: ${this.title} \nТип квеста: ${questType.description} \nBpeмя выполнения: ${this.duration} \nНаграда: ${this.reward} золотых \nУровень сложности: ${this.difficulty}")
    }

    fun isHard(): Boolean {
        return difficulty.lowercase() == "сложный"
    }

    override fun describe() {
        println("Квест '$title' на $duration часов, сложность: $difficulty, награда: $reward золотых")
        println("Тип квеста: ${questType.description}")
    }

    fun goldPerHour(): Int {
        require(duration >= 0 && reward >= 0) {"Длительность и награда не могут быть отрицательными!"}
        return if (duration == 0) 0 else reward / duration
    }
}