package collections

fun main() {
    val mapOfNumbers = mapOf<Int, String>(1 to "One", 2 to "Two", 3 to "Three", 4 to "Four")
    println(mapOfNumbers[1])
    println(mapOfNumbers.keys)
    println(mapOfNumbers.values)

    if ("One" in mapOfNumbers.values)
        println("True")

    val alphaNumeric = mapOf<String, Int>("a" to 1, "b" to 2, "c" to 3, "d" to 4)
    if ("a" in alphaNumeric)
        println("The value of \"a\": ${alphaNumeric["a"]}")

    // Two maps are equal as far as the separate two pairs can be found in the other map
    val pairOne = mapOf<String, Int>("y" to 1, "h" to 2, "c" to 3, "x" to 4)
    val pairTwo = mapOf<String, Int>("x" to 4, "y" to 1, "c" to 3, "h" to 2)

    println(pairOne == pairTwo)

}