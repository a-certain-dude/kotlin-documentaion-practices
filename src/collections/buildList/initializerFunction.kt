package collections.buildList

// List initializer
// has nine element, each index starting from 0 to 9 is multiplied by 2 to produce a list
// of numbers of the result of each multiplication.

fun main() {
    val double = List(9, { it * 2 })
    println(double)
}