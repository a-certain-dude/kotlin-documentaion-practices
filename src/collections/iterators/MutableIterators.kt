package collections.iterators

fun main() {


    val noMisinNumbers = mutableListOf("One", "Two", "Three", "Four", "Five")
    val mutableIterateNoMissing = noMisinNumbers.iterator()

    println("Before moving next to remove: $noMisinNumbers")

    mutableIterateNoMissing.next()
    mutableIterateNoMissing.remove()

    println("After moving next to remove: $noMisinNumbers")

    // Inserting , Replacing
    val fillInTheMissingNumbers = mutableListOf("One", "Five", "Five")
    val iteratorMisin = fillInTheMissingNumbers.listIterator()
    iteratorMisin.next()
    iteratorMisin.add("Two") // adds Two to the list, cursor or arrow currently in front of Two
    println(fillInTheMissingNumbers) // prints them out
    iteratorMisin.next()  //   cursor or arrow moves to next item, Five
    iteratorMisin.set("Three")  // Replaces Five with Three
    iteratorMisin.next()
    iteratorMisin.set("Four")
    println(fillInTheMissingNumbers)

}