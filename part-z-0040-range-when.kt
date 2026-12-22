fun main() {

	val score = 97
    
    val result = when (score) {
        
        in 90..99 -> "Best"
        in 70..98 -> "Ok"
        else -> "Bad"
    }
    
    println(result)
}

// Best
