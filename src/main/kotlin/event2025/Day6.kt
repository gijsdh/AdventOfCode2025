package event2025

fun main(args: Array<String>) {
    println("Event 2025, day 6")
    val input = getResourceAsText("/input.txt")
    val lines = input
        .lines()


    var sumOne = 0L
    val partOne = input
        .lines().map {
            it.split(" ").filter { it.isNotEmpty() }
        }

    for (j in 0 until partOne[0].size) {
        var numbers: MutableList<Long> = mutableListOf()
        for (i in partOne.size - 2 downTo 0) {
            numbers.add(partOne[i][j].toLong())
        }
        sumOne += calculateColumnSum(numbers, partOne[partOne.size - 1][j])
    }
    println(sumOne)


    // Part two
    var sumTwo = 0L
    var index = 0
    var lastline = lines.last()
    while (true) {
        var current = lastline[index]
        var nextIndex = nextOperator(index, lastline)

        // had to add an operator to the end of the last line to make this work.
        // The size is distance between operators but also how longs the numbers in the current column are.
        var size = nextIndex - index - 1

        var numbers: MutableList<Long> = mutableListOf()
        for (i in index until index + size) {
            var number = ""
            // Collect the column, and construct the number.
            for (j in 0 until lines.size - 1) {
                if (lines[j].length <= i) continue
                number += lines[j][i]
            }
            numbers.add(number.trim().toLong())
        }
        sumTwo += calculateColumnSum(numbers, current.toString())
        index = nextIndex
        if (nextIndex >= lastline.length - 1) break
    }
    println(sumTwo)
}

private fun nextOperator(current: Int, lastline: String): Int {
    var index = current + 1
    while (true) {
        index++
        if (lastline[index] == '+' || lastline[index] == '*') {
            return index
        }
    }
}

fun calculateColumnSum(numbers: List<Long>, operationString: String): Long {
    var (operation, localSum) = when (operationString) {
        "+" -> Pair(Operation.PLUS, 0L)
        "*" -> Pair(Operation.TIMES, 1L)
        else -> throw IllegalArgumentException("Invalid operation: $operationString")
    }

    for (number in numbers) {
        when (operation) {
            Operation.PLUS -> localSum += number
            Operation.TIMES -> localSum *= number
        }
    }
    return localSum
}

enum class Operation {
    PLUS,
    TIMES
}
