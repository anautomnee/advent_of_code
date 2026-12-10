fun main() {
    val map = readInputOfDay(3).toList()
    val mapSize = map.size
    var squaresCount = 0

    for (row in 0..(mapSize - 2)) {
        for (column in 0..(mapSize - 2)) {
            if(map[row][column] != '#') continue
            var index = 1
            while((row + index) <= (mapSize -1) &&
                (column + index) <= (mapSize -1)
            ) {
                if(map[row][column] == '#' &&
                    map[row][column + index] == '#' &&
                    map[row + index][column] == '#' &&
                    map[row + index][column + index] == '#'
                ) {
                    squaresCount++
                }
                index++
            }
        }
    }
    println(squaresCount)
}   