fun main() {
    
	val year = 2026
    
    val birth = 2015
    
    println("Can vote: ${if ((year - birth) >= 18) "he/she can vote" else "he/she can't vote"}")  
}

//Can vote: he/she can't vote
