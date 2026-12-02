package collections.transformations


fun main() {
    val colors = listOf("Red", "Green", "Blue")
    val reps = listOf("Blood", "Leaves", "Skies")
    val zipThem = colors zip reps
    println(zipThem)

}