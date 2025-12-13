package event2025

import com.microsoft.z3.Context
import com.microsoft.z3.IntExpr
import com.microsoft.z3.Status


fun main() {
    println("Event 2025, day 9")
    val input = getResourceAsText("/input.txt")
    val lights = input
        .lines()
        .map { it.split(" ") }
        .map { it.map { it.drop(1).dropLast(1) } }
        .map { parseLights(it) }

    partOne(lights)
    partTwo(lights)
}


//[.##.] (3) (1,3) (2) (2,3) (0,2) (0,1) {3,5,4,7}
//[...#.] (0,2,3,4) (2,3) (0,4) (0,1,2) (1,2,3,4) {7,5,12,7,2}
//[.###.#] (0,1,2,3,4) (0,3,4) (0,1,2,4,5) (1,2) {10,11,11,5,10,5}
fun partTwo(lights: List<Lights>) {
    var sum = 0
    for (light in lights) {
        // Using Z3 SMT solver to find minimal button presses
        // AI helping me with this part.
        // TODO build own solver for this problem?
        val ctx = Context()
        val opt = ctx.mkOptimize() // Use optimizer instead of solver

        // Create integer variables for button presses
        val buttonVars = light.switches.mapIndexed { i, _ ->
            ctx.mkIntConst("button_$i")
        }

        // Add non-negativity constraints
        for (buttonVar in buttonVars) {
            opt.Add(ctx.mkGe(buttonVar, ctx.mkInt(0)))
        }

        // Add constraints for each light position and needed joltage.
        for (pos in light.joltage.indices) {
            val target = light.joltage[pos]
            var expr: IntExpr = ctx.mkInt(0)

            for (switchIdx in light.switches.indices) {
                val switch = light.switches[switchIdx]
                if (pos in switch) {
                    expr = ctx.mkAdd(expr, buttonVars[switchIdx]) as IntExpr
                }
            }
            opt.Add(ctx.mkEq(expr, ctx.mkInt(target)))
        }

        // Minimize total button presses, so feed z3 which variables to minimize.
        val totalPresses = buttonVars.reduce { acc, next ->
            ctx.mkAdd(acc, next) as IntExpr
        }
        opt.MkMinimize(totalPresses)

        if (opt.Check() == Status.SATISFIABLE) {
            val model = opt.model
            val outputValue = model.evaluate(totalPresses, false)
            sum += outputValue.toString().toInt()
            println("presses for light $light is ${outputValue}, so state size would be ${Math.pow(light.switches.size.toDouble(), outputValue.toString().toDouble())}")
        } else {
            throw RuntimeException("No solution found for light: $light")
        }
    }
    println(sum)
}

// The amount of states grows too fast for part two larger key presses.
// Idea would be to use A* and move backwards from the goal state to the initial state.
// That does not work as some answers require 240 button presses, this would mean the search space is still huge (10^240).
private fun partTwoToSlow(lights: List<Lights>) {
    var sum = 0
    for (light in lights) {
        var states: MutableSet<List<Int>> =
            IntArray(light.result.size) { 0 }.toList().let { mutableSetOf(it) }
        var count = 1
        while (true) {
            var workStates: MutableSet<List<Int>> = mutableSetOf()
            for (switch in light.switches) {
                for (state in states.toList()) {
                    val newState = state.toMutableList()
                    for (index in switch) {
                        newState[index] += 1
                    }
                    workStates.add(newState)
                }
            }
            states = workStates.toMutableSet()

            if (states.size > 10_000_000) {
                println("Too many states, aborting for light: $light")
                break
            }

            if (states.contains(light.joltage)) {
                println("Found solution for light: $light")
                break
            }
            count++
        }
        sum += count
    }
    println("Part two $sum")
}

private fun partOne(lights: List<Lights>) {
    var sum = 0
    for (light in lights) {
        var states: MutableSet<List<Boolean>> =
            BooleanArray(light.result.size) { false }.toList().let { mutableSetOf(it) }
        var count = 1
        while (true) {
            var workStates: MutableSet<List<Boolean>> = mutableSetOf()
            for (switch in light.switches) {
                for (state in states.toList()) {
                    val newState = state.toMutableList()
                    for (index in switch) {
                        newState[index] = !newState[index]
                    }
                    workStates.add(newState)
                }
            }
            states = workStates.toMutableSet()

            if (states.contains(light.result)) {
//                println("Found solution for light: $light")
                break
            }
            count++
        }
        sum += count
    }
    println(sum)
}


data class Lights(val result: List<Boolean>, val switches: List<List<Int>>, val joltage: List<Int>) {

    override fun toString(): String {
        return "Lights(result=${result.joinToString("") { if (it) "#" else "." }}, switches=$switches, joltage=$joltage)"
    }
}

private fun parseLights(it: List<String>): Lights {
    val result = it[0]
        .map { if (it == '#') true else false }
        .toMutableList()

    val switches = it
        .drop(1)
        .dropLast(1)
        .map {
            it.split(",")
                .filter { it.isNotEmpty() }.map { it.toInt() }
        }
    val joltage = it
        .last()
        .split(",")
        .filter { it.isNotEmpty() }.map { it.toInt() }
    return Lights(
        result,
        switches, joltage
    )
}

