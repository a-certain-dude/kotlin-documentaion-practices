package collections.transformations

data class StringItems(val strings: List<String>)

fun main() {

    val nestedStringItems = listOf(
        StringItems(listOf("Red", "Yellow", "Green")),
        StringItems(listOf("Stop", "Get ready", "Go")),
        StringItems(listOf("Danger", "Riches", "Life"))
    )

    val flatMapStringItems = nestedStringItems.flatMap { it.strings }
    println(flatMapStringItems)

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