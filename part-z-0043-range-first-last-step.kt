fun main() {

	val nums = -2 .. 7 step 3
    
    println(nums.first)
    
    println(nums.last)
    
    if (nums.step == 3) {
        
        println("Right!")
    }
}

// -2
// 7
// Right!
