fun main() {
    fun part1(input: List<String>): Int {
        return input.map{ it.toInt()}
            .groupBy { it }
            .map { it.key to it.value.size }
            .sortedBy { it.second }
            .map { it.first }
            .takeLast(3)
            .reduce { acc, i -> acc * i }
    }

    fun part2(input: List<String>): Int {
        return input.map{ it.toInt()}
            .groupBy { it }
            .map { it.key to it.value.size }
            .sortedBy { it.second }
            .map { it.first }
            .take(3)
            .reduce { acc, i -> acc * i }
    }

    val input = readInput("Day01")
    part1(input).println()
    part2(input).println()
}
