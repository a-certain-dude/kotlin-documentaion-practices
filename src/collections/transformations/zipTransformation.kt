package collections.transformations


fun main() {

    /**
     * Zip creates a Pair by taking one list of items
     * and attaching another list of items to it.
     *
     * Kind of in real world, it's always a two
     * separate zigzag lines at the edges of a clothe
     * being brought together, tight and close
     * the small metal zipper
     *  */
    val colors = listOf("Red", "Green", "Blue")
    val reps = listOf("Blood", "Leaves", "Skies")
    val zipThem = colors zip reps
    println(zipThem)


    /**
     * Zip would ignore the last item or element
     * if it doesn't find a correspondent element
     * in the other list of items.
     * */
    val moreColors = listOf("Black", "White", "Gray", "Violet")
    val lessResp = listOf("Satan", "Jesus", "Uncategorized")
    val zipThemNew = moreColors.zip(lessResp)
    println(zipThemNew)

}