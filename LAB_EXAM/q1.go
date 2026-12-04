package main

import "fmt"

func main() {
	var a, b float64
	var op string
	fmt.Println("Enter the first number ")
	fmt.Scan(&a)
	fmt.Println("Enter the operator (+, -, *, /) ")
	fmt.Scan(&op)
	fmt.Println("Enter the second number ")
	fmt.Scan(&b)

	switch op {
	case "+":
		fmt.Printf("%.2f\n", a+b)
	case "-":
		fmt.Printf("%.2f\n", a-b)
	case "*":
		fmt.Printf("%.2f\n", a*b)
	case "/":
		if b == 0 {
			fmt.Println("Cannot divide by zero")
		} else {
			fmt.Printf("%.2f\n", a/b)
		}
	default:
		fmt.Println("Invalid operator")
	}

	var n int
	fmt.Scan(&n)

	for i := 1; i <= 10; i++ {
		fmt.Printf("%d x %d = %d\n", n, i, n*i)
	}

	if n%2 == 0 {
		fmt.Println("Even")
	} else {
		fmt.Println("Odd")
	}
}
