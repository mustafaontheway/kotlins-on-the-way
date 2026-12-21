fun main() {
   
	val years = listOf(2000, 2006, 2008, 2018, 2020, 2027)
    
    for ((i, year) in years.withIndex()) {
        
        println("year${i + 1} = $year")
    }
}

// year1 = 2000
// year2 = 2006
// year3 = 2008
// year4 = 2018
// year5 = 2020
// year6 = 2027
