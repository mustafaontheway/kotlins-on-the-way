/*
Go initializes every declared variable to its zero value automatically:

int, float64 → 0
string → "" (empty string)
bool → false
Pointers, slices, maps, channels → nil
Zero values eliminate uninitialized-variable bugs common in C/C++.

*/

package main

import "fmt"

func main() {

	var completed bool

	var year int

	fmt.Println(completed)

	fmt.Println(year)
}

// false
// 0
