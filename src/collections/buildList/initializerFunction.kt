package collections.buildList

// List initializer
// has nine element, each index starting from 0 to 9 is multiplied by 2 to produce a list
// of numbers of the result of each multiplication.

fun main() {
    val double = List(size = 9, init = { index -> index * 2 })
    println(double)

    // Copying functions
    val joe = Person("Joe")
    val sourceList = mutableListOf(joe, Person("Nkwantabisa"))
    sourceList.add(Person("Joseph"))
    joe.name = "Mensah"

    val copyList = sourceList.toList()
    println(copyList)

    // Can be used to convert one function to another
    val numList = mutableListOf(1, 2, 2, 3, 3, 4, 5, 6)
    val newNumList = numList.toSet()
    println(newNumList)

    // Collection referencing to prevent mutability
    val someNumbers = mutableListOf(1, 4, 8, 0, 5, 3, null)
    val newSomeNumbers: List<Int?> = someNumbers
    // newSomeNumbers.add() this gives error as the variable type (List) is read Only(immutability)
    someNumbers.add(null)
    someNumbers.add(9)
    println(newSomeNumbers)


}

data class Person(var name: String)
