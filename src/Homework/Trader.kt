package Homework

import Classwork.world.Quest
import Classwork.world.QuestType

class Trader {
    val quests: MutableList<Quest> = mutableListOf()

    fun addQuest(quest: Quest) {
        quests.add(quest)
        println("Квест '${quest.title}' добавлен.")
    }

    fun showAvailableQuests(){
        if (quests.isNotEmpty()) {
            quests.forEachIndexed { index, quest ->
                println("${index + 1}. ${quest.title} (${quest.questType.description}) - награда: ${quest.reward} золота")
            }
        } else {
            println("Квесты отсутствуют!")
        }
    }

    fun giveQuest(index: Int): Quest? {
        return quests[index - 1]
    }

    fun removeQuest(index: Int) {
        if (index in 0 .. quests.size) {
            val removedQuest = quests.removeAt(index - 1)
            println("Квест '${removedQuest.title}' удален")
        } else {
            println("Неверный индекс квеста")
        }
    }

    fun start() {
        while (true) {
            println("Выберите действие:")
            println("1 - Добавить квест")
            println("2 - Показать все квесты")
            println("3 - Взять квест (удалить из списка)")
            println("0 - Выйти")
            print("Выш выбор: ")

            when (readln()) {
                "1" -> {
                    print("Введите название квеста: ")
                    val title = readln()
                    print("Введите длительность (часы): ")
                    val duration = readln().toInt()
                    print("Введите награду (золото): ")
                    val reward = readln().toInt()
                    print("Введите сложность: ")
                    val difficulty = readln()
                    print("Введите тип квеста (DELIVERY, ELIMINATION, ESCORT, BOSSFIGHT): ")
                    val questTypeInput = readln()
                    if (questTypeInput == "DELIVERY" || questTypeInput == "ELIMINATION" || questTypeInput == "ESCORT" || questTypeInput == "BOSSFIGHT") {
                        val questType = QuestType.valueOf(questTypeInput.uppercase())
                        val quest = Quest(title, duration, reward, difficulty, questType)
                        addQuest(quest)
                    } else {
                        println("Некорректный ввод.")
                    }

                    println()
                }

                "2" -> {
                    println("Все квесты:")
                    showAvailableQuests()
                    println()
                }

                "3" -> {
                    if (quests.isEmpty()) {
                        println("Нет квестов.")
                    } else {
                        println("Квесты, которые можно взять:")
                        showAvailableQuests()
                        print("Введите номер квеста для удаления: ")
                        val num = readln().toIntOrNull()
                        if (num == null || num !in 1..quests.size) {
                            println("Некорректный номер.")
                        } else {
                            if (giveQuest(num) != null) {
                                println("Квест выдан.")
                                removeQuest(num)
                            } else {
                                println("Квест отсутствует.")
                            }
                        }
                    }
                    println()
                }

                "0" -> {
                    println("Выход из программы.")
                    break
                }

                else -> println("Некорректный ввод. Попробуйте снова.")
            }
        }
    }
}