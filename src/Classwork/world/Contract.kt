package Classwork.world

class Contract (
    title: String,
    val clientName: String,
    val taskDescription: String,
    reward: Int,
    val isUrgent: Boolean = false
): Mission(title, reward) {
    fun printContractInfo() {
        println("Заказчик: $clientName")
        println("Задача: $taskDescription")
        println("Награда: $reward монет")
        println("Срочность: ${if (isUrgent) "Срочно!" else "Обычный конттракт"}")
    }

    override fun describe() {
        println("Конкрат от $clientName: $taskDescription (${if (isUrgent) "СРОЧНО" else "Обычный"}), награда: $reward")
    }
}