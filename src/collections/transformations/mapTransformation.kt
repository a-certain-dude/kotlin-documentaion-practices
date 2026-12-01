package collections.transformations

fun main() {
    val numSet = setOf(3, 5, 0, 8)
    println(numSet.map { x -> x * 3 })
    numSet.mapIndexed { index, value -> println("$index -> $value") }
    val x = numSet.map { value -> if (value == 0) null else value * 3 }
    println(x)

    val y = numSet.mapNotNull { value -> if (value == 0) null else value * 3 }
    println(y)


}