package collections.iterators

fun main() {
    val someGhanaianFoods = listOf<String>("How", "to", "prepare", "banku", "ampesie")
    // iteration using the for loop, foods is the iterator(object)
    for (foods in someGhanaianFoods)
        println(foods)


    println("\nUsing forEach")
    someGhanaianFoods.forEach { items: String ->
        println(items)
    }


    println("\nUsing iterator functions")
    val iterateFood = someGhanaianFoods.iterator()
    while (iterateFood.hasNext())
        println(iterateFood.next())


    println("\nUsing list Iterator objects")
    val someAkanFoods = listOf("Fufu", "Benku", "Ampesie", "Nyomba", "Aprapransa")
    val okay = listOf("One", "Two", "Three", "Four")
    val listIterator = okay.listIterator()
    while (listIterator.hasNext()) {
        println(listIterator.next())
        println(listIterator.nextIndex())
    }
    println("******************")

    // this works because of the earlier iteration to the last
    while (listIterator.hasPrevious()) {
        println("Value: ${listIterator.previousIndex()} Index:  ${listIterator.previous()}")
    }


}