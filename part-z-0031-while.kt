fun main() {

    var counter = 1
    
    var sum = 0
    
    while (counter < 10) {
        
        sum += counter
        
        println("Sum: $sum")
        
        counter += 1
    }
    
    println("Sum final val: $sum")
}

// Sum: 1
// Sum: 3
// Sum: 6
// Sum: 10
// Sum: 15
// Sum: 21
// Sum: 28
// Sum: 36
// Sum: 45
// Sum final val: 45
