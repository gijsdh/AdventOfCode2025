package event2025

import java.util.*


fun main() {
    println("Event 2025, day 11")
    val input = getResourceAsText("/input.txt")
    val lights = input
        .lines().map { it.split(":| ".toRegex()).filter { it.isNotEmpty() } }

    var map: MutableMap<String, List<String>> = mutableMapOf()
    for (line in lights) {
        map[line[0]] = line.subList(1, line.size)
    }

    val stack = LinkedList<Pair<String, MutableSet<String>>>()
    stack.add(Pair("you", mutableSetOf("you")))
    walkPaths(stack, map)
        .also { println(it) }

    walkPath(Triple("svr", false, false), map)
        .also { println(it) }
}

val memo = mutableMapOf<Triple<String, Boolean, Boolean>, Long>()


private fun walkPath(state: Triple<String, Boolean, Boolean>, map: MutableMap<String, List<String>>): Long {
    val current = state.first
    if (current == "out") {
        return if (state.second && state.third) 1L else 0L
    }
    if (memo.containsKey(state)) {
        return memo[state]!!
    }
    var sum = 0L
    for (path in map[current]!!) {
        val newState = Triple(path, state.second || path == "dac", state.third || path == "fft")
        sum += walkPath(newState, map).also { memo[newState] = it }
    }
   // memo[state] = sum
    return sum;
}

private fun walkPaths(
    stack: LinkedList<Pair<String, MutableSet<String>>>,
    map: MutableMap<String, List<String>>,
    end: String = "out",
): Long {
    var sum = 0L
    while (stack.isNotEmpty()) {
        val current = stack.pollFirst();
        val paths = map[current.first]!!
        for (path in paths) {
            if (path == end) {
                sum++
            } else if (!current.second.contains(path)) {
                val newVisited = current.second.toMutableSet()
                newVisited.add(path)
                stack.add(Pair(path, newVisited))
            }
        }
    }
    return sum
}
