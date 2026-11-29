package collections.iterators

fun main() {

    val fillInTheMissingNumbers = mutableListOf("One", "Three", "Five", "Seven")

    val noMisinNumbers = mutableListOf("One", "Two", "Three", "Four", "Five")
    val mutableIterateNoMissing = noMisinNumbers.iterator()
    mutableIterateNoMissing.next()
    mutableIterateNoMissing.remove()
    println(noMisinNumbers)

}