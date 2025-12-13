package event2025

fun main(args: Array<String>) {
    println("Event 2025, day 8")
    val input = getResourceAsText("/input.txt")
    val locations = input
        .lines().map {
            it.split(",")
                .map { it.toLong() }

        }.map { Triple(it[0], it[1], it[2]) }

    val circuits: MutableList<MutableSet<Triple<Long, Long, Long>>> = mutableListOf()
    val distances: MutableList<Triple<Double, Triple<Long, Long, Long>, Triple<Long, Long, Long>>> = mutableListOf()

    // Get all distances
    for (i in 0 until locations.size - 1) {
        for (j in i + 1 until locations.size) {
            val distance = getDistance(locations[i], locations[j])
            distances.add(Triple(distance, locations[i], locations[j]))
        }
    }

    // Sort by distance
    distances.sortBy { it.first }

    // Arbitrarily large number to ensure we cover all connections
    for (i in 0 until 5000) {
        val distance = distances[i]
        val loc1 = distance.second
        val loc2 = distance.third

        var foundCircuit = false
        var multipleCircuits = mutableListOf<Int>()
        for ((index, circuit) in circuits.withIndex()) {
            if (circuit.contains(loc1) && circuit.contains(loc2)) {
                // Both locations already in this circuit, nothing to do
                foundCircuit = true
                break
            } else if (circuit.contains(loc1) || circuit.contains(loc2)) {
                circuit.add(loc1)
                circuit.add(loc2)
                multipleCircuits.add(index)
                foundCircuit = true
            }
        }

        // Create new circuit if needed
        if (!foundCircuit) {
            circuits.add(mutableSetOf(loc1, loc2))
        }

        // Merge circuits if needed
        if (multipleCircuits.size > 1) {
            val firstIndex = multipleCircuits[0]
            val removeIndex = multipleCircuits[1]
            circuits[firstIndex].addAll(circuits[removeIndex])
            circuits.removeAt(removeIndex)
        }

        if (i == 999) {
            val resultA = circuits.distinct()
                .map { it.size }
                .sorted()
                .takeLast(3)
                .reduce(Int::times)
            println("Answer for part A $resultA")
        }

        if (circuits.size == 1 && circuits[0].size == locations.size) {
            println("Answer for part B ${loc1.first * loc2.first}")
            break
        }
    }
}

private fun getDistance(
    location: Triple<Long, Long, Long>,
    otherLocation: Triple<Long, Long, Long>
) = Math.sqrt(location.let { (x1, y1, z1) ->
    otherLocation.let { (x2, y2, z2) ->
        ((x2 - x1) * (x2 - x1) + (y2 - y1) * (y2 - y1) + (z2 - z1) * (z2 - z1)).toDouble()
    }
})





