package collections

/*
*ArrayDeque is a double-ended que that allows adding and removing elements from
*both the end and at the beginning.
*/

fun main() {
    val bothSides = ArrayDeque(elements = listOf(1, "a", 2, "b"))
    bothSides.add(5)
    bothSides.addFirst(0)
    bothSides.addLast(6)

    println(bothSides)

}