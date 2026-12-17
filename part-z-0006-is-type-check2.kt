fun main() {
    
	val txt = "42"
    
    val txtInt = txt.toIntOrNull() // Int?
    
   	var sum = 17
    
    if (txtInt is Int) {
        
        sum += txtInt
    }
    
    println(sum)
}

// 59
