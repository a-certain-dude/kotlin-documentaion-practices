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

    //associateBy generates the keys and make the called-on collection the values
    val someItemsX = listOf("One", "Two", "Three", "TTaTa", "Four", "Five", "Six")
    val assBySome = someItemsX.associateBy { it.first().uppercase() }

    /**
     *  Two,Three are left out because Their
     *  first letters(the keys) are the same.
     *  Only TTata would be left, since is the
     *  last one.
     *  That's what the rule says.
     */

    println(assBySome)
    println("*****")
    println(
        someItemsX.associateBy(
            keySelector = { letter -> letter.first().uppercase() },
            valueTransform = { it.length })
    )

    // Creates a pair of both, making the lie by each other.
    println(someItems zip assWithSome.values)
}