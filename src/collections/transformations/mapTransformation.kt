package collections.transformations

fun main() {
    val numSet = setOf(3, 5, 0, 8)
    println(numSet.map { x -> x * 3 })
    numSet.mapIndexed { index, value -> println("$index -> $value") }

    /**
     * Since there's a value that returns null, it
     * keeps it as part of the new result, because
     * normal map function does not throw away
     * null values
     */

    val x = numSet.map { value -> if (value == 0) null else value * 3 }
    println(x)

    /**
     *  Since there's a value that returns null ,
     *  the function has thrown
     *  it away from its new result
     * */
    val y = numSet.mapNotNull { value -> if (value == 0) null else value * 3 }
    println(y)

    val months = listOf("January", "February", null, "April")
    println(months.mapNotNull { it?.length })

    println(months.map { it?.length })

    // map transformation
    val population = mapOf("ho" to 99_300, "asato" to 3_400, "pampawie" to 3_500)
    population.mapKeys { println(it.key.uppercase()) }
    population.mapValues { println(it.value + it.key.length) }

}