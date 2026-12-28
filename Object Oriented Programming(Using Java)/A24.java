/* Problem Statement:
Develop a Java program to create a simple calculator that performs 
division of two numbers.
The program should accept:
• First Number 
• Second Number 
The program must:
1. Perform the division operation inside a try block. 
2. Handle ArithmeticException using a catch block if the 
second number is zero. 
3. Display a meaningful error message instead of terminating the program. 
4. Use a finally block to display:"Calculation completed."
Test Case 1 
Input
First Number: 100
Second Number: 20
Output
Result: 5
Calculation 
completed.
Test Case 2 
Input
First Number: 100
Second Number: 0
Output
Error: Cannot 
divide by zero.
Calculation 
completed.
Test Case 3
Input
First Number: -100
Second Number: 20
Output
Result: -5
Calculation 
completed.*/

//Source Code:

import java.util.Scanner;
public class DivisionCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        try {
            int result = a / b;
            System.out.println("Result: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Error: Cannot divide by zero.");
        } finally {
            System.out.println("Calculation completed.");
        }
        sc.close();
    }
}
