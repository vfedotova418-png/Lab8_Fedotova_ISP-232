package Classwork.characters
import Classwork.world.Quest
import Classwork.world.QuestType

fun main() {
    val trader = Trader("Ральф")

    trader.addQuest(Quest("Собрать травы", 2, 50, "Лёгкий", QuestType.DELIVERY))
    trader.addQuest(Quest("Убить волков", 3, 100, "Средний", QuestType.ELIMINATION))

    trader.showAvailableQuests()

    val selectedQuest = trader.giveQuest(1)
    selectedQuest.describe()
}