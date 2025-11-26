fun main() {
    // Форматируем часы аналогично минутам
    fun formatHours(hours: Long): String {
        val ending = when {
            hours % 10 == 1L && hours != 11L -> " час назад"
            hours % 10 in 2..4L && !(hours in 12..14) -> " часа назад"
            else -> " часов назад"
        }
        return "был(а) ${hours}$ending"
    }

    // Форматируем число минут согласно правилам русского языка
    fun formatMinutes(minutes: Long): String {
        val ending = when {
            minutes % 10 == 1L && minutes != 11L -> " минуту назад"
            minutes % 10 in 2..4L && !(minutes in 12..14) -> " минуты назад"
            else -> " минут назад"
        }
        return "был(а) ${minutes}$ending"
    }

    // Главная функция для преобразования секунд в фразу
    fun agoToText(seconds: Long): String {
        return when {
            seconds in 0..60 -> "был(а) только что"
            seconds in 61 ..< 60 * 60 -> formatMinutes((seconds / 60))
            seconds in 60 * 60 ..< 24 * 60 * 60 -> formatHours((seconds / 3600))
            seconds in 24 * 60 * 60 ..< 2 * 24 * 60 * 60 -> "был(а) вчера"
            seconds in 2 * 24 * 60 * 60 ..< 3 * 24 * 60 * 60 -> "был(а) позавчера"
            else -> "был(а) давно"
        }
    }
    // Вывод результатов в консоль
    println(agoToText(30))
    println(agoToText(61))
    println(agoToText(121))
    println(agoToText(301))
    println(agoToText(661))
    println(agoToText(1261))
    println(agoToText(1501))
    println(agoToText(3601))
    println(agoToText(7201))
    println(agoToText(18001))
    println(agoToText(39601))
    println(agoToText(75601))
    println(agoToText(90001))
    println(agoToText(86401))
    println(agoToText(172801))
    println(agoToText(259201))
}