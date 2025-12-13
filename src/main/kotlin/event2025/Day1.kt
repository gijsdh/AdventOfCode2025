package event2025

fun main(args: Array<String>) {
    println("Event 2025")
    val input = getResourceAsText("/input.txt")
    val inputLines = input
        .lines()

    var position = 50
    var zeroCrossings = 0
    var count = 0
    for (line in inputLines) {
        val direction = if (line[0] == 'L') Direction.LEFT else Direction.RIGHT
        val rotation = line.substring(1).toInt()

        var last = position
        when (direction) {
            Direction.LEFT -> {
                val newPosition = position - rotation
                // Count how many times we cross 0 going backwards
                if (newPosition == 0) {
                    zeroCrossings += 1
                }

                if (newPosition < 0) {
                    if (last != 0) {
                        zeroCrossings += 1
                    }
                    zeroCrossings += (rotation - last) / 100
                }
                position = newPosition.mod(100)
            }
            Direction.RIGHT -> {
                val newPosition = position + rotation
                if (newPosition > 99) {
                    zeroCrossings += newPosition / 100
                }
                position = newPosition.mod(100)
            }
        }

        if (position == 0) {
            count++
        }
    }

    println(count)
    println(zeroCrossings)

}

enum class Direction {
    LEFT, RIGHT
}

fun getResourceAsText(path: String): String {
    return object {}.javaClass.getResource(path).readText()
}