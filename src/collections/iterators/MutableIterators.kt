package collections.iterators

fun main() {

    val fillInTheMissingNumbers = mutableListOf("One", "Three", "Five", "Seven")

    val noMisinNumbers = mutableListOf("One", "Two", "Three", "Four", "Five")
    val mutableIterateNoMissing = noMisinNumbers.iterator()
    println("Before moving next to remove: $noMisinNumbers")
    mutableIterateNoMissing.next()
    mutableIterateNoMissing.remove()
    println("After moving next to remove: $noMisinNumbers")
    println(noMisinNumbers)

}