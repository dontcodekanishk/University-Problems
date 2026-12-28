/* Problem Statement:

Develop a simple Bank Account Management System using Java 
packages.
Package customer
• Create class Customer. 
• Store: 
o Customer ID 
o Customer Name 
o Phone Number 
Package bank
• Create class Account. 
• Store: 
o Account Number 
o Balance 
• Implement: 
o deposit() 
o withdraw() 
o displayBalance() 
The withdrawal should be allowed only when sufficient balance is 
available.
Package app
• Create Main. 
• Import Customer and Account. 
• Perform the required banking operations. 
Test Case 1
Input
Customer ID: 1001
Customer Name: Amit
Phone: 9876543210
Initial Balance: 5000
Deposit: 2000
Withdraw: 1500
Expected Output
Customer ID: 1001
Customer Name: Amit
Account Balance: 5500
Test Case 2
Input
Customer ID: 1002
Customer Name: Suman
Phone: 9876501234
Initial Balance: 3000
Withdraw: 4000
Expected Output
Insufficient Balance
Current Balance: 3000*/


//Source Code:
//Customer:

package customer;
public class Customer {
    private int customerId;
    private String customerName;
    private String phoneNumber;
    public Customer(int customerId, String customerName, String phoneNumber) {
        this.customerId = customerId;
        this.customerName = customerName;
        this.phoneNumber = phoneNumber;
    }
    public void displayCustomer() {
        System.out.println("Customer ID: " + customerId);
        System.out.println("Customer Name: " + customerName);
    }
}

//Bank:

package bank;
public class Account {
    private int accountNumber;
    private int balance;
    public Account(int accountNumber, int balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }
    public void deposit(int amount) {
        balance += amount;
    }
    public void withdraw(int amount) {
        if (amount <= balance) {
            balance -= amount;
        } else {
            System.out.println("Insufficient Balance");
        }
    }
    public void displayBalance() {
        System.out.println("Account Balance: " + balance);
    }
    public void displayCurrentBalance() {
        System.out.println("Current Balance: " + balance);
    }
}

//App:

package app;
import java.util.Scanner;
import customer.Customer;
import bank.Account;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int id = sc.nextInt();
        String name = sc.next();
        String phone = sc.next();
        int initialBalance = sc.nextInt();
        int depositAmt = sc.nextInt();
        int withdrawAmt = sc.nextInt();

        Customer c = new Customer(id, name, phone);
        Account a = new Account(501, initialBalance);
        if (depositAmt > 0) a.deposit(depositAmt);
        a.withdraw(withdrawAmt);
        c.displayCustomer();
        a.displayBalance();
        sc.close();
    }
}

