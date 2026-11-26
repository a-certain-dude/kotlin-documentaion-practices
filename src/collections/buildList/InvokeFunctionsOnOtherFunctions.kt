package collections.buildList

// Creating collections to reference collections and calling functions on them.
fun main() {
    // Produce new list of data that obeys the lambda
    val someWords = listOf("Amasaman", "Asato", "Aswoshi", "Asante Mampong", "Abutia", "Abotoase")
    val filterWordsLongerThanSix = someWords.filter { word -> word.length > 6 }
    println(filterWordsLongerThanSix)

    // Produce new list of data that obeys the lambda
    val wordsOfFive = mutableListOf("Malaria", "Feve", "Cough", "Catarrh")
    val new: List<String> = wordsOfFive.filter { it.length < 5 }
    println(new)

    // Map to transform data into a new list
    val calcMultiplication = listOf(56, 2, 3, 4, 5, 6)
    val newResult = calcMultiplication.map { num -> num * 2 }
    println(newResult)


    // associateWith creates a map with the referenced collection being the Key obeyed
    // lambda of associateWith function becoming the Value

    val towns = listOf("Amasaman", "Asato", "Aswoshi", "Asante Mampong", "Abutia", "Abotoase")
    val newTowns = towns.associateWith { value -> value.length }
    println(newTowns)
    val mapingss = mutableMapOf<String, Int>("Amasaman" to "Amasaman".length, "Asato" to "Asato".length)
    println(mapingss)


}