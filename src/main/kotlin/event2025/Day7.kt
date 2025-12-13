package event2025

fun main(args: Array<String>) {
    println("Event 2025, day 7")
    val input = getResourceAsText("/input.txt")
    val grid = input
        .lines().map {
            it.split("").filter { it.isNotEmpty() }
        }
    println("Grid: $grid")

    var start = Pair(0, 0)
    for (i in grid.indices) {
        for (j in grid[i].indices) {
            if (grid[i][j] == "S") {
                start = Pair(i, j)
            }
        }
    }
    var tachyons: MutableMap<Pair<Int, Int>, Long> = mutableMapOf()
    tachyons[start] = 1

    var count = 0
    for (i in 0 until grid.size - 1) {
        var workTachyons: MutableMap<Pair<Int, Int>, Long> = mutableMapOf()
        for (tachyon in tachyons) {
            val z = tachyon.key.first + 1
            val x = tachyon.key.second
            val numTachyons = tachyon.value
            if (grid[z][x] == "^") {
                workTachyons.merge(Pair(z, x - 1), numTachyons, Long::plus)
                workTachyons.merge(Pair(z, x + 1), numTachyons, Long::plus)
                count++
            } else {
                workTachyons.merge(Pair(z, x), numTachyons, Long::plus)
            }
        }
        tachyons = workTachyons.toMutableMap()
    }
    println("Part one: $count")
    println("Part Two: ${tachyons.values.sum()}")
}


