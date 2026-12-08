// // With mutating array

fun main() {
    val pattern = "roygbv".toList()
    var array = List(2) { pattern }.flatten().toMutableList()
    val program = readInputOfDay(2).first().toList()
    var caret = 0
    var result = 0
    program.forEach { it ->
        if (array.size <= pattern.size) array.addAll(pattern)

        if(it == array[0]) array[0] = "z".single()
        caret = array.indexOf(it)
        result += caret
        array = array.drop(caret).toMutableList()
    }

    println(result)
}

// // With offset

fun main() {
    val program = readInputOfDay(2).first().toList()
    val pattern = "roygbv".toList()
    var array = List(program.size) { pattern }.flatten().toMutableList()
    var offset = 0
    program.forEach { it ->
        if(it == array[offset]) array[offset] = "z".single()
        var index = if (offset != 0) array.drop(offset).indexOf(it) else array.indexOf(it)
        offset += index
    }

    println(offset)
}

// With attaching position to pattern
val PATTERN = mapOf(
    'r' to 1,
    'o' to 2,
    'y' to 3,
    'g' to 4,
    'b' to 5,
    'v' to 6
)

fun main() {
    val program = readInputOfDay(2).first()
    var result = 0
    var prevValue = 1
    for (letter in program) {
        val newValue = PATTERN[letter] ?: error("Unknown character: $letter")
        var diff = (newValue - prevValue).mod(PATTERN.size)
        .let { if(it == 0) PATTERN.size else it} 
        prevValue = newValue
        result += diff
    }
    println(result)
}
