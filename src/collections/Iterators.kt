package collections

fun main() {
    val someGhanaianFoods = listOf<String>("How", "to", "prepare", "banku", "ampesie")
    // iteration using the for loop, foods is the iterator(object)
    for (foods in someGhanaianFoods)
        println(foods)
}