fun main() {
    
	val info = """
    
		-A : 2
        -B : 3
        -C : 4
    """
    
    println(info.trimMargin("-").trimIndent()) // Pass any character to trimMargin to customize the marker
}

// A : 2
// B : 3
// C : 4
