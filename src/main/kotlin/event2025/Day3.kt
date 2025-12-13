package event2025

fun main(args: Array<String>) {
    println("Event 2025, day 4")
    val input = getResourceAsText("/input.txt")
    var data = input.lines().map { it.split("").filter { it.isNotEmpty() }.map { it.toLong() } }

    var sum1 = 0L
    var sum2 = 0L
    for (line in data) {
        sum1 += find(line, 2)
        sum2 += find(line, 12)
    }

    println(sum1)
    println(sum2)

}

fun find(line: List<Long>, size: Int): Long {
    var remaiming = size
    var pos = 0
    var batteries: MutableList<Long> = mutableListOf()
    while (remaiming > 0) {
        var end = line.size - remaiming + 1
        var (indexBest, best) = line.subList(pos, end)
            .withIndex()
            .maxByOrNull { it.value }!!
        batteries.add(best)
        pos += indexBest + 1
        remaiming--
    }
    return batteries.map { "" + it }.joinToString("").toLong()
}

//172323456047664