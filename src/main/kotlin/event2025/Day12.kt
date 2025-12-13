package event2025


fun main() {
    println("Event 2025, day 11")
    val input = getResourceAsText("/input.txt")
    val inputShapes = input.split("\n\r\n")

    var shapes: MutableMap<Int, List<List<Char>>> = mutableMapOf()
    for (shape in inputShapes.dropLast(1)) {
        val lines = shape.lines()
        var number = lines[0].dropLast(1).toInt()
        val shapeLines = Array<CharArray>(3) { CharArray(3) { ' ' } }
        for (i in 0 until 3) {
            for (j in 0 until 3) {
                shapeLines[i][j] = lines.drop(1)[i][j]
            }
        }
        shapes[number] = shapeLines.map { it.toList() }.toList()
    }
    println(shapes)

    var toFill: MutableList<Pair<Pair<Int, Int>, List<Int>>> = mutableListOf()
    val takeLast = inputShapes.takeLast(1).flatMap { it.lines() }
    for (inputShape in takeLast) {
        val split = inputShape.split("x|:| ".toRegex()).filter { it.isNotEmpty() }
        val size = Pair(split[0].toInt(), split[1].toInt())
        val neededShapes = mutableListOf<Int>()
        for (i in 2 until split.size) {
            neededShapes.add(split[i].toInt())
        }
        toFill.add(Pair(size, neededShapes))
    }

    println(toFill)
    var sum1 = 0
    var sum2 = 0
    for (line in toFill) {
        var minsize = 0
        var minsize2 = 0
        for ((i, size) in line.second.withIndex()) {
            val shapeSize = shapes[i]!!
            minsize += shapeSize.flatMap { it }.count { it == '#' } * size
            minsize2 = 9 * size
        }
        if (line.first.first * line.first.second >= minsize2) {
            sum2++
        }
        if (line.first.first * line.first.second >= minsize) {
            sum1++
        }
    }

    println("sum1")
    println("Simulating all blocks as 3x3 $sum1")
}

// 656