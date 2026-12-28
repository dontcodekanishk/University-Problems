/* Problem Statement:
Develop a Java program to simulate a simple ATM cash withdrawal operation.
The program should accept the following information:
• Account balance 
• Withdrawal amount 
The program must:
1. Check whether the withdrawal amount is valid. 
2. Perform the division of the withdrawal amount by 10 to verify that the amount is a multiple of ₹10. 
3. Handle an ArithmeticException if an invalid operation such as division by zero occurs. 
4. Handle invalid withdrawal amounts using appropriate exception handling. 
5. Display a meaningful error message instead of terminating abnormally. 
6. Display the remaining balance when the withdrawal is successful. 
7. Use a finally block to display a message such as "ATM transaction completed."
Test Case 1
Input
Account Balance: 5000
Withdrawal Amount: 1000
Expected Output
Withdrawal successful.
Remaining Balance: 4000
ATM transaction completed.
Test Case 2
Input
Account Balance: 5000
Withdrawal Amount: 555
Expected Output
Invalid withdrawal amount. 
Amount must be a multiple of 
10.
ATM transaction completed.
Test Case 3
Input
Account Balance: 5000
Withdrawal Amount: 0
Expected Output
Invalid withdrawal amount.
ATM transaction completed.*/

//Source Code:
import java.util.Scanner;
public class ATMWithdrawal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int balance = sc.nextInt();
        int amount = sc.nextInt();
        try {
            if (amount <= 0) {
                throw new IllegalArgumentException("Invalid withdrawal amount.");
            }
            int check = 10 / amount;
            if (amount % 10 != 0) {
                throw new IllegalArgumentException("Invalid withdrawal amount. Amount must be a multiple of 10.");
            }
            if (amount > balance) {
                throw new IllegalArgumentException("Insufficient balance.");
            }
            balance -= amount;
            System.out.println("Withdrawal successful.");
            System.out.println("Remaining Balance: " + balance);
        } catch (ArithmeticException e) {
            System.out.println("Invalid withdrawal amount.");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        } finally {
            System.out.println("ATM transaction completed.");
        }
        sc.close();
    }
}


