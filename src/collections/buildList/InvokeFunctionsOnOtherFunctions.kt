package collections.buildList

// Creating collections to reference collections and calling functions on them.
fun main() {
    val someWords = listOf("Amasaman", "Asato", "Aswoshi", "Asante Mampong", "Abutia", "Abotoase")
    val filterWordsLongerThanSix = someWords.filter { word -> word.length > 6 }
    println(filterWordsLongerThanSix)

    // Produce new list of data that obeys the lambda
    val wordsOfFive = mutableListOf("Malaria", "Feve", "Cough", "Catarrh")
    val new: List<String> = wordsOfFive.filter { it.length < 5 }
    println(new)

}