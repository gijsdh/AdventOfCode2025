package event2025

fun main(args: Array<String>) {
    println("Event 2025")
    val input = getResourceAsText("/input.txt")
    val ranges = input.lines()
        .map { it.split(",") }[0]
        .map { it.split("-") }
        .map { Pair(it[0].toLong(), it[1].toLong()) }

    println(ranges)

    var sum = 0L
    var sum2= 0L
    for (range in ranges) {
        for (i in range.first..range.second) {
            val number = "" + i
            if (number.substring(0, number.length / 2) == number.substring(number.length / 2)) {
                sum += i
            }
            if (isRepeating(number)) {
                sum2 += i
            }
        }
    }
    println(sum)
    println(sum2)
}

fun isRepeating(number: String): Boolean {
    for (i in 1 until number.length / 2 + 1) {
        var multiplier = number.length / i
        val first = number.substring(0, i)
        if (first.repeat(multiplier) == number) {
            return true
        }
    }
    return false
}

