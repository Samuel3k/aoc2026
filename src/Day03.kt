fun main() {

    fun walk(x: Int, y: Int, input: List<String>): Int {
        if(input[x][y] != '#') return 0
        var delta = 1
        var total = 0

        while(delta + x < input.size) {
            if(input[delta + x][y] == '#') {
                if(delta+y < input[0].length && input[delta + x][delta + y] == '#' && input[x][delta+y] == '#'){
                    total += 1
                }
            }
            delta++
        }
        return total
    }
    fun part1(input: List<String>): Int {
        var total = 0
        for(i in input.indices) {
            for(j in input[0].indices){
                total += walk(i, j, input)
            }
        }
        return total
    }
    fun walk2(x: Int, y: Int, input: List<String>): Int {
        if(input[x][y] != '#') return 0
        var total = 0
        for(currX in x..input.lastIndex) {
            for(currY in 0..y) {
                if(currX == x && currY <= y) continue
                if(input[currX][currY] == '#') {
                    val deltaX = currX - x
                    val deltaY = currY - y
                    try {
                        if (input[x - deltaY][y + deltaX] == '#') {
                            if(input[currX - deltaY][currY + deltaX] == '#') {
                                total++
                            }
                        }
                    } catch (e: IndexOutOfBoundsException) {}
                }
            }
        }
        return total
    }

    fun part2(input: List<String>): Int {
        var total = 0
        for(i in input.indices) {
            for(j in input[0].indices){
                total += walk2(i, j, input)
            }
        }
        return total
    }

    val input = readInput("Day03")
    part1(input).println()
    part2(input).println()
}