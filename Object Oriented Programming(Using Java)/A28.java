/* Problem Statement:

Develop a Bank Counter Transaction System using Java multithreading.
A bank has a single account with an initial balance. Two customers attempt to withdraw money from the same account at nearly the same time.
Create a class BankAccount with:
• Account Number 
• Account Holder Name 
• Balance 
Implement:
• deposit() 
• withdraw() 
• displayBalance() 
Create two withdrawal threads:
• Customer-1 
• Customer-2 
Both threads should attempt to withdraw money from the same bank account.
The withdraw() method must be declared synchronized so that only one thread can modify the account balance at a time.
The withdrawal should be successful only if sufficient balance is available.
If sufficient balance is not available, display:
Insufficient Balance
After both threads complete their operations, display the final account balance.
Use join() in the main thread to wait for both withdrawal threads to finish.
Test Case 1
Input
Account Number: 1001
Account Holder: Amit
Initial Balance: 5000
Customer-1 Withdrawal: 3000
Customer-2 Withdrawal: 2000
Output
Account Number: 1001
Account Holder: Amit
Customer-1: Withdrawal 
successful: 3000
Customer-2: Withdrawal 
successful: 2000
Final Balance: 0
Test Case 2
Input
Account Number: 1002
Account Holder: Suman
Initial Balance: 5000
Customer-1 Withdrawal: 4000
Customer-2 Withdrawal: 3000
Output
Account Number: 1002
Account Holder: Suman
Customer-1: Withdrawal 
successful: 4000
Customer-2: Insufficient 
Balance
Final Balance: 1000*/

//Source Code:
import java.util.Scanner;
class BankAccount {
    int accountNumber;
    String accountHolderName;
    int balance;
    BankAccount(int accountNumber, String accountHolderName, int balance) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
    }
    public void deposit(int amount) {
        balance += amount;
    }
    public synchronized void withdraw(String customerThreadName, int amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println(customerThreadName + ": Withdrawal successful: " + amount);
        } else {
            System.out.println(customerThreadName + ": Insufficient Balance");
        }
    }
    public void displayBalance() {
        System.out.println("Final Balance: " + balance);
    }
}
class WithdrawalThread extends Thread {
    BankAccount account;
    int amount;
    WithdrawalThread(BankAccount account, String name, int amount) {
        super(name);
        this.account = account;
        this.amount = amount;
    }
    public void run() {
        account.withdraw(getName(), amount);
    }
}
public class BankCounterDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int accNo = sc.nextInt();
        String holder = sc.next();
        int initialBalance = sc.nextInt();
        int w1 = sc.nextInt();
        int w2 = sc.nextInt();
        BankAccount account = new BankAccount(accNo, holder, initialBalance);
        System.out.println("Account Number: " + account.accountNumber);
        System.out.println("Account Holder: " + account.accountHolderName);
        WithdrawalThread t1 = new WithdrawalThread(account, "Customer-1", w1);
        WithdrawalThread t2 = new WithdrawalThread(account, "Customer-2", w2);
        t1.start();
        t2.start();
        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            System.out.println(e.getMessage());
        }
        account.displayBalance();
        sc.close();
    }
}
