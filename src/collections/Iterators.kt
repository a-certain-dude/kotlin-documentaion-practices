package collections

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
    val listIterator = someGhanaianFoods.listIterator()
    while (listIterator.hasNext())
        println(listIterator.next())

    println("******************")

    // this works because of the earlier iteration to the last
    while (listIterator.hasPrevious()) {
        println("Previous: ${listIterator.previous() + ", Index:" + "${listIterator.previousIndex()}"}")
    }

}