fun main() {
    println("КАЛЬКУЛЯТОР КОМИССИИ")
    println("Выберите тип карты/счёта:")
    println("1 - VK Pay")
    println("2 - MasterCard")
    println("3 - Maestro")
    println("4 - Visa")
    println("5 - Mir")
    print("Введите номер: ")
    val cardType = when (readln().toIntOrNull()) {
        1 -> "VK Pay"
        2 -> "MasterCard"
        3 -> "Maestro"
        4 -> "Visa"
        5 -> "Mir"
        else -> {
            println("Ошибка: неверный выбор карты")
            return
        }
    }
    print("Введите сумму предыдущих переводов в этом месяце (руб): ")
    val previousTransfers = readln().toIntOrNull() ?: 0
    print("Введите сумму перевода (руб): ")
    val transferAmount = readln().toIntOrNull() ?: run {
        println("Ошибка: неверная сумма перевода")
        return
    }
    val commission = Commission(cardType, previousTransfers, transferAmount)
    println("\n Результат: ")
    println("Тип карты: $cardType")
    println("Уже переведено в этом месяце: $previousTransfers руб")
    println("Сумма перевода: $transferAmount руб")
    when {
        commission == 0 -> println("Комиссия: Не учитывается")
        commission > 0 -> println("Комиссия: $commission руб")
        else -> println("Перевод невозможен")
    }
}
fun Commission(
    cardType: String = "VK Pay",
    previousTransfers: Int = 0,
    transferAmount: Int
): Int {
    if (cardType == "VK Pay") {
        if (transferAmount > 15_000) {
            println("Превышен лимит 15,000 руб за перевод для VK Pay")
            return -1
        }
        if (previousTransfers + transferAmount > 40_000) {
            println("Превышен месячный лимит 40,000 руб для VK Pay")
            return -1
        }
        return 0
    }
    if (cardType == "MasterCard" || cardType == "Maestro") {
        if (transferAmount > 60_000) {
            println("Превышен лимит 60,000 руб за перевод для карты")
            return -1
        }
        if (previousTransfers + transferAmount > 150_00) {
            println("Превышен месячный лимит 150,00 руб для карты")
            return -1
        }
        if (previousTransfers + transferAmount <= 75_000) {
            return 0
        }
        val commission = (transferAmount * 0.006 + 20).toInt()
        println("Комиссия 0.6% + 20 руб (превышен лимит 75,000 руб в месяц)")
        return commission
    }
    if (cardType == "Visa" || cardType == "Mir") {
        if (transferAmount > 60_000) {
            println("Превышен лимит 60,000 руб за перевод для карты")
            return -1
        }
        if (previousTransfers + transferAmount > 150_00) {
            println("Превышен месячный лимит 150,00 руб для карты")
            return -1
        }
        val commission = (transferAmount * 0.0075).toInt()
        val finalCommission = if (commission < 35) 35 else commission
        if (finalCommission == 35) {
            println("Минимальная комиссия 35 руб")
        } else {
            println("Комиссия 0.75% от суммы")
        }
        return finalCommission
    }
    println("Неизвестный тип карты")
    return -1
}