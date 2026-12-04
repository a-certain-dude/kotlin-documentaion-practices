package collections.transformations

fun main() {
    /**
     * assSome creates a map with someItems being
     * the Key and items.length being
     * the value
     * */
    val someItems = listOf("One", "Two", "Three", "Four", "Five", "Six")
    val assWithSome = someItems.associateWith { items -> items.length }
    println(assWithSome)


    // Creates a pair of both, making the lie by each other.
    println(someItems zip assWithSome.values)
}