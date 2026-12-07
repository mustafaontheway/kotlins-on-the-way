fun main() {

    // val prevents reassignment of the reference, but the object itself can still be mutable

    val ages = mutableListOf<Int>(22, 33, 44)

    //ages = mutableListOf("lorem", "ipsum") // 'val' cannot be reassigned.

    ages.add(55)
}

