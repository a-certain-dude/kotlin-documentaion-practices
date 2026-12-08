package collections.transformations

data class StringItems(val strings: List<String>)

fun main() {

    val nestedList =
        listOf(
            listOf("Akosua", "Menu", "Mensah", "Miensah"),
            //setOf(1, 5, 6, 8),
            setOf("Green", "Yellow", "Brown")
        )
    val dismantledNestedList = nestedList.flatten()
    val transList = dismantledNestedList
        .mapIndexed { i, s -> s.uppercase() + " - ${i + 1}" }
    println(transList)

}