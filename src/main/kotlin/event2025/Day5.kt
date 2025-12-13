package event2025

fun main(args: Array<String>) {
    println("Event 2025, day 5")
    val input = getResourceAsText("/input.txt")
    val data = input
        .split("\n\r\n")

    var ranges =
        data[0].lines().filter { it.isNotEmpty() }.map { it.split("-") }.map { Pair(it[0].toLong(), it[1].toLong()) }
    var value = data[1].lines().map { it.toLong() }.toMutableList()


    var count = 0
    for (value in value) {
        for (range in ranges) {
            if (value >= range.first && value <= range.second) {
                count++
                break
            }
        }
    }
    println("Count (part 1): $count")


    val sortedRanges = ranges.sortedBy { it.first }
    val mergedRanges: MutableList<Pair<Long, Long>> = mutableListOf()
    mergedRanges.add(sortedRanges[0])

    for (range in sortedRanges.drop(1)) {
        val lastRange = mergedRanges.last()
        if (range.first <= lastRange.second + 1) {
            mergedRanges[mergedRanges.size - 1] = Pair(lastRange.first, maxOf(lastRange.second, range.second))
        } else {
            mergedRanges.add(range)
        }
    }

    // + 1 to include both endpoints of the ranges.
    println("Merged Ranges sum (part 2): ${mergedRanges.map { it.second - it.first + 1 }.sum()} ")

}
