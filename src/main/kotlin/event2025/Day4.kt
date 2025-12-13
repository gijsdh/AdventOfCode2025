package event2025

fun main(args: Array<String>) {
    println("Event 2025, day 4")
    val input = getResourceAsText("/input.txt")
    var data = input.lines().map { it.split("").filter { it.isNotEmpty() }.toMutableList() }.toMutableList()

    println(data)

    var k = 0
    var sum = 0
    while (true) {
        var toBeRemoved: MutableList<Pair<Int, Int>> = mutableListOf()
        for (i in data.indices) {
            for (j in data[i].indices) {
                if (data[i][j] == "@" && findNeighbours(data, Pair(i, j))) {
                    toBeRemoved.add(Pair(i, j))
                    sum++
                }
            }
        }
        if (toBeRemoved.isEmpty()) break
        if (k++ == 0) println("Part one solution: $sum")
        data = cleanData(data, toBeRemoved)
    }


    println("Part two solution: $sum")
}

fun cleanData(
    data: MutableList<MutableList<String>>,
    toBeRemoved: MutableList<Pair<Int, Int>>
): MutableList<MutableList<String>> {
    var work = data.toMutableList()
    for (pos in toBeRemoved) {
        work[pos.first][pos.second] = "."
    }
    return work
}

private fun findNeighbours(map: List<List<String>>, position: Pair<Int, Int>): Boolean {
    val ith = intArrayOf(0, 1, -1, 0, -1, 1, 1, -1)
    val jth = intArrayOf(1, 0, 0, -1, -1, 1, -1, 1)

    var counter = 0
    for (k in ith.indices) {
        val index_I = position.first + ith[k]
        val index_J = position.second + jth[k]
        if (!isValidIndex(index_I, index_J, map.size, map[0].size)) continue
        if (map[index_I][index_J] == "@") {
            counter++
        }
    }

    return counter < 4
}

private fun isValidIndex(i: Int, j: Int, l: Int, k: Int): Boolean {
    if (i < 0 || j < 0 || i >= l || j >= k) return false
    return true
}