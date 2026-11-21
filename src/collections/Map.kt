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


}