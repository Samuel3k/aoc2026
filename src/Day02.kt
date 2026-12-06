fun main() {
    fun part1(input: List<String>): Int {
        val seq = "roygbv"
        val input2 = input[0]
        var last = 0
        var total = 0
        for(i in input2) {
            val curr = seq.indexOf(i)
            total += if(curr > last) curr - last
            else 6 - last + curr
            last = curr
        }
        return total
    }

    fun part2(input: List<String>): Int {
        val seq = "roygbv"
        val seq2 = "rvbgyo"
        val input2 = input[0].toCharArray().sortedBy { seq2.indexOf(it) }
        var last = 0
        var total = 0

        for(i in input2) {
            val curr = seq.indexOf(i)
            total += if(curr > last) curr - last
            else 6 - last + curr
            last = curr
        }
        return total
    }

    val input = readInput("Day02")
    part1(input).println()
    part2(input).println()
}
