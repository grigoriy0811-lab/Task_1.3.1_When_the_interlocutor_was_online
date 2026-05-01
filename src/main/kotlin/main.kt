import java.util.Scanner

fun main() {
    val scanner = Scanner(System.`in`)
    println("Введите колличество секунд")
    val seconds = scanner.nextInt()

    val text = agoToText(seconds)
    println(text)
}

val minOne = "минуту"
val minTwo = "минут"
val minThree = "минуты"
val hourOne = "час"
val hourTwo = "часа"
val hourThree = "часов"
val yesterdayOne = "вчера"
val yesterdayTwo = "позавчера"

fun agoToText(seconds: Int): String {
    return when (seconds) {
        in 0..60 -> "был(а) только что"
        in 61..60 * 60 -> {
            val chapterMinute = 60
            val minutes = seconds / chapterMinute
            val exception = when {
                minutes in 11..14 -> minTwo
                minutes % 10 == 1 -> minOne
                minutes % 10 in 2..4 -> minThree
                else -> minTwo
            }
            "был(а) " + minutes + " " + exception + " назад"
        }

        in 60 * 60 + 1..24 * 60 * 60 -> {
            val hour = 60 * 60
            val sunOfHour = seconds / hour
            val exception = when {
                sunOfHour % 10 == 1 && sunOfHour != 11 -> hourOne
                sunOfHour % 10 in 2..4 && sunOfHour !in 12..14 -> hourTwo
                else -> hourThree
            }
            "был(а) " + sunOfHour + " " + exception + " назад"
        }

        in 24 * 60 * 60 + 1..24 * 60 * 60 * 3 -> {
            val day = 24 * 60 * 60
            val week = seconds / day
            val exception = when {
                week == 1 -> yesterdayOne
                week in 2..3 -> yesterdayTwo
                else -> "был(а) давно"
            }
            "был(а) " + exception
        }

        else -> "был(а) давно"
    }
}



