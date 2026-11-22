package collections.buildList

fun main() {
    val numberToNumerals: Map<Int, String> = buildMap {
        put(1, "One")
        put(2, "Two")
        put(3, "Three")
        put(4, "Four")
        put(5, "Five")
    }

    println(numberToNumerals)
}