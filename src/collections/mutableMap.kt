package collections

fun main() {
    val numbersMap = mutableMapOf<String, Int>("One" to 1, "Two" to 2, "Three" to 3, "Four" to 4)
    numbersMap.put("Five", 5)
    numbersMap["One"] = 11
    println(numbersMap)

}
