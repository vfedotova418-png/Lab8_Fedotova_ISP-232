package Homework

import Classwork.world.Quest
import Classwork.world.QuestType
import Homework.Trader

fun main() {
    //Задание 1
    println("Задание 1")
    println()
    println("Список квестов:")
    val quests = mutableListOf<Quest>(
        Quest("Rite Of The Pollip", 2, 20, "Лёгкий", QuestType.DELIVERY),
        Quest("Volatile FlintBeetles", 1, 30, "Средний", QuestType.ELIMINATION),
        Quest("Trail's End", 1, 30, "Средний", QuestType.ESCORT),
        Quest("The Lost Fleas", 3, 100, "Средний", QuestType.EXPLORE),
        Quest("Savage Beastfly", 2, 50, "Трудный", QuestType.BOSSFIGHT)
    )
    for (quest in quests) {
        quest.describe()
        println()
        quest.printInfo()
        println()
    }
    println()
    println("Список квестов после применения филтра:")
    Filter(quests, QuestType.EXPLORE)
    println()

    //Задание 2
    println("Задание 2")
    println()
    val trader = Trader()
    trader.start()
    println()
}

//Задание 1
fun Filter(list: List<Quest>, questType: QuestType) {
    for (quest in list) {
        if (quest.questType == questType)
            quest.printInfo()
    }
}