package event2025

fun main(args: Array<String>) {
    println("Event 2025")
    val input = getResourceAsText("/test2.txt")
    val inputLines = input
        .lines().map {
            it.split("   ")
                .map { it.toLong() }
        }

}

fun getResourceAsText(path: String): String {
    return object {}.javaClass.getResource(path).readText()
}