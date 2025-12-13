package event2025

import java.util.*

fun main() {
    println("Event 2025, day 9")
    val input = getResourceAsText("/input.txt")
    val points: MutableList<Point> = input
        .lines()
        .map { it.split(",") }
        .mapIndexed { index, it -> Point(index, it[0].toInt(), it[1].toInt()) }
        .toMutableList()

    // X-coordinate compression
    points.sortBy { it.x }
    var prev = 0
    var index = 0
    for (point in points) {
        // Assign new compressed coordinate, incrementing index only when value changes, duplicate values get same uid.
        if (point.x != prev) {
            index++
            prev = point.x
        }
        point.xx = index
    }

    // Y-coordinate compression
    points.sortBy { it.y }
    var prevY = 0
    var indexY = 0
    for (point in points) {
        if (point.y != prevY) {
            indexY++
            prevY = point.y
        }
        point.yy = indexY
    }

    val maxX = points.maxOf { it.xx } + 3
    val maxY = points.maxOf { it.yy } + 3


    // Sort back by original order
    points.sortBy { it.id }
    val M = Array(maxY) { CharArray(maxX) { 'e' } }

    // Fill boundary lines
    var pointOne = points.last { true }
    for (i in points.indices) {
        val pointTwo = points[i]
        val x1 = minOf(pointOne.xx, pointTwo.xx)
        val x2 = maxOf(pointOne.xx, pointTwo.xx)
        val y1 = minOf(pointOne.yy, pointTwo.yy)
        val y2 = maxOf(pointOne.yy, pointTwo.yy)
        pointOne = pointTwo

        for (x in x1..x2) {
            for (y in y1..y2) {
                M[y][x] = 'O'
            }
        }
    }

    // Flood fill from origin
    floodFill(0, 0, M)
    printGrid(M)

    var bestOne = 0L
    var bestTwo = 0L
    // Find maximum areas
    for (i in points.indices) {
        for (j in (i + 1) until points.size) {
            val area = area(points[i], points[j])
            if (area > bestOne) bestOne = area
            if (area > bestTwo && rectContained(points[i], points[j], M)) bestTwo = area
        }
    }

    println("$bestOne $bestTwo")
}

fun printGrid(arrays: Array<CharArray>) {
    for (row in arrays) {
        for (cell in row) {
            print(cell)
        }
        println()
    }
}

data class Point(val id: Int, val x: Int, val y: Int, var xx: Int = 0, var yy: Int = 0)

fun area(a: Point, b: Point): Long {
    return (kotlin.math.abs(b.x - a.x) + 1).toLong() * (kotlin.math.abs(a.y - b.y) + 1).toLong()
}


fun floodFill(i: Int, j: Int, M: Array<CharArray>) {
    val stack = LinkedList<Pair<Int, Int>>()
    stack.add(Pair(i, j))

    val ith = intArrayOf(0, 1, -1, 0)
    val jth = intArrayOf(1, 0, 0, -1)

    while (stack.isNotEmpty()) {
        val (i, j) = stack.pollFirst()
        if (i < 0 || i >= M.size || j < 0 || j >= M[i].size) continue
        if (M[i][j] != 'e') continue

        M[i][j] = '!'
        // Add adjacent cells to stack
        for (k in ith.indices) {
            stack.add(Pair(i + ith[k], j + jth[k]))
        }
    }
}

fun rectContained(a: Point, b: Point, M: Array<CharArray>): Boolean {
    val minX = minOf(a.xx, b.xx)
    val maxX = maxOf(a.xx, b.xx)
    val minY = minOf(a.yy, b.yy)
    val maxY = maxOf(a.yy, b.yy)

    // Check all cells within the rectangle boundary, faster would be just to check the edges. But with the data compression this does not matter.
    for (x in minX..maxX) {
        for (y in minY..maxY) {
            if (M[y][x] == '!') return false
        }
    }
    return true
}


