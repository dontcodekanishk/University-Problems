/*Problem Statement:

Develop a small Bank Account Management System that handles 
insufficient balance using a user-defined exception.
Create a class InsufficientBalanceException that extends Exception.
The BankAccount class should contain:
• Account number 
• Account holder name 
• Account balance 
Create a method:
withdraw(amount)
The method should:
1. Check whether the withdrawal amount is greater than the available balance. 
2. If sufficient balance is available, perform the withdrawal. 
3. If the amount is greater than the balance, explicitly generate an InsufficientBalanceException using throw. 
4. Declare the exception using throws. 
5. Handle the exception in the calling method using try-catch. 
6. Display the remaining balance after a successful withdrawal. Use finally to display a transaction-completion message. 
Test Case 1
Input
Account Balance: 5000
Withdrawal Amount: 2000
Expected Output
Withdrawal successful.
Remaining Balance: 3000
Transaction completed.
Test Case 2
Input
Account Balance: 5000
Withdrawal Amount: 7000
Expected Output
Transaction failed: Insufficient 
balance.
Available Balance: 5000
Transaction completed.*/

//Source Code:

import java.util.Scanner;
class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException(String message) {
        super(message);
    }
}
class BankAccount {
    int accountNumber;
    String accountHolderName;
    int balance;
    BankAccount(int accountNumber, String accountHolderName, int balance) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
    }
    void withdraw(int amount) throws InsufficientBalanceException {
        if (amount > balance) {
            throw new InsufficientBalanceException("Insufficient balance.");
        }
        balance -= amount;
        System.out.println("Withdrawal successful.");
        System.out.println("Remaining Balance: " + balance);
    }
}
public class BankExceptionDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int initialBalance = sc.nextInt();
        int withdrawAmount = sc.nextInt();
        BankAccount acc = new BankAccount(1001, "Rahul", initialBalance);
        try {
            acc.withdraw(withdrawAmount);
        } catch (InsufficientBalanceException e) {
            System.out.println("Transaction failed: " + e.getMessage());
            System.out.println("Available Balance: " + acc.balance);
        } finally {
            System.out.println("Transaction completed.");
        }
        sc.close();
    }
}
