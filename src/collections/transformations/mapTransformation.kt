package collections.transformations

fun main() {
    val numSet = setOf(3, 5, 0, 8)
    println(numSet.map { x -> x * 3 })
    numSet.mapIndexed { index, value -> println("$index -> $value") }


}