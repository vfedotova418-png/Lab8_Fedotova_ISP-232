package Classwork.world

open class Mission(
    val title: String,
    val reward: Int
) {
    open fun describe() {
        println("Миссия: $title, Награда: $reward монет")
    }

    open fun isHighReward(): Boolean {
        return reward > 1000
    }
}