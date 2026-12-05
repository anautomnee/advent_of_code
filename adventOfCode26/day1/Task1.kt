fun main() {
    val ids: List<String> = readInputOfDay(1)
    val result = ids.groupingBy { it }
        .eachCount()
        .entries
        .sortedByDescending { it.value }
        .take(3)
        .map { it -> it.key.toInt() }
        .reduce { acc, item -> acc * item}
        // .reduce(Int::times)

    println(result)
}



// Version 1

// fun main() {
//     val ids: List<String> = readInputOfDay(1)
//     // val idsCount = mutableMapOf<String, Int>()
//     // ids.forEach { id -> idsCount[id] = idsCount.getOrDefault(id, 0) + 1}
//     var result = 0
//     ids.groupingBy { it }
//         .eachCount()
//         .entries
//         .sortedByDescending { it.value }
//         .take(3)
//         .map { it -> it.key }
//         .forEach { it ->
//             if(result != 0){
//                 result = result * it.toInt()
//             } else {
//                 result = it.toInt()
//             }
//         }

//     println(result)
// }