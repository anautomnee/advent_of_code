import java.io.File

fun readInputOfDay(day: Int): List<String> {
    return File("adventOfCode26/day$day/input").readLines()
}

fun readTestInputOfDay(day: Int): List<String> {
    return File("adventOfCode26/day$day/test_input").readLines()
}