package Classwork.magic

fun main() {
    val fireball = Spell("Огненная Стена", 5, 3, "\uD83D\uDD25")
    val heal = InstantSpell(5, "Лечение", "\uD83D\uDC9A")

    println("Заклинание: ${fireball.name}")
    println("Символ: ${fireball.symbol}")
    println("Длится: ${fireball.duration} сек")

    println("\nМгновенное заклинание: ${heal.name}")
    println("Символ: ${heal.symbol}")
    println("Сила: ${heal.power}")
    println("Длится: ${heal.duration} сек")
}