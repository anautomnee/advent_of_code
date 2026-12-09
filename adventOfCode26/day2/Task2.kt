val PATTERN = mapOf(
        'r' to 1,
        'o' to 2,
        'y' to 3,
        'g' to 4,
        'b' to 5,
        'v' to 6
    )

fun main() {
    var program = readTestInputOfDay(2).first().toList()
    var lettersLeftCount = program.groupingBy { it }.eachCount().toMutableMap()
    var result = mutableListOf<Char>()
    var distancesMap = mutableMapOf<Pair<Char, Char>, Int>()

    var currentLetter = 'r'
    var totalDistance = 0

    repeat(program.size) {
        var chosenLetter = 'x'
        var highestDiff = 0

        for((letter, count) in lettersLeftCount) {
            val diff = distancesMap.getOrPut(currentLetter to letter) {
                val distance = 
                    (PATTERN.getValue(letter) - PATTERN.getValue(currentLetter)).mod(PATTERN.size)
                if(distance == 0) 6 else distance
            }
            if(count == 0) continue
            if (highestDiff < diff) {
                highestDiff = diff
                chosenLetter = letter
            }
        }

        totalDistance += distancesMap.getValue(currentLetter to chosenLetter)
        lettersLeftCount[chosenLetter] = lettersLeftCount.getValue(chosenLetter) - 1
        currentLetter = chosenLetter
        result.add(chosenLetter)
    }
    println(totalDistance)
}