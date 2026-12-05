fun main() {
    val ids: List<String> = readInputOfDay(1)
    val result = ids.groupingBy { it }
        .eachCount()
        .entries
        .sortedBy { it.value }
        .take(3)
        .map { it -> it.key.toInt() }
        .reduce { acc, item -> acc * item }
    println(result)
}