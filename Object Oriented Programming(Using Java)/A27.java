/* Problem Statement:

Develop a simple Food Delivery Order Processing System using Java multithreading.
Create the following classes:
Class Order
Store:
• Order ID 
• Customer Name 
• Food Item 
Create a method processOrder() that displays the order-processing messages.
Multithreading Requirements
Create three threads to represent three different activities:
1. Order Confirmation Thread
o Displays: Order confirmed for <Customer Name> 
2. Food Preparation Thread
o Displays: 
▪ Food preparation started 
▪ Food preparation completed 
3. Delivery Thread
o Displays: 
▪ Delivery started 
▪ Order delivered 
Use:
• Thread class 
• start() 
• run() 
• sleep() 
Use sleep() to introduce a small delay between activities.
Assign different names to the threads such as:
• OrderConfirmation 
• FoodPreparation 
• Delivery 
Display the thread name while performing each task.
Note: Since multiple threads execute concurrently, the exact order of some messages may vary.
Test Case 1
Input
Order ID: 101
Customer Name: Rahul
Food Item: Pizza
Output
Order ID: 101
Customer Name: Rahul
Food Item: Pizza
Order confirmed for Rahul
Food preparation started
Food preparation completed
Delivery started
Order delivered
Test Case 2
Input
Order ID: 102
Customer Name: Priya
Food Item: Burger
Expected Output
Order ID: 102
Customer Name: Priya
Food Item: Burger
Order confirmed for Priya
Food preparation started
Food preparation completed
Delivery started
Order delivered*/

//Source Code:

import java.util.Scanner;
class Order {
    int orderId;
    String customerName;
    String foodItem;
    Order(int orderId, String customerName, String foodItem) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.foodItem = foodItem;
    }
    void processOrder() {
        System.out.println("Order ID: " + orderId);
        System.out.println("Customer Name: " + customerName);
        System.out.println("Food Item: " + foodItem);
        Thread confirmationThread = new Thread(() -> {
            try {
                System.out.println("[" + Thread.currentThread().getName() + "] Order confirmed for " + customerName);
                Thread.sleep(500);
            } catch (InterruptedException e) {
                System.out.println(e.getMessage());
            }
        }, "OrderConfirmation");
        Thread preparationThread = new Thread(() -> {
            try {
                System.out.println("[" + Thread.currentThread().getName() + "] Food preparation started");
                Thread.sleep(800);
                System.out.println("[" + Thread.currentThread().getName() + "] Food preparation completed");
            } catch (InterruptedException e) {
                System.out.println(e.getMessage());
            }
        }, "FoodPreparation");
        Thread deliveryThread = new Thread(() -> {
            try {
                System.out.println("[" + Thread.currentThread().getName() + "] Delivery started");
                Thread.sleep(800);
                System.out.println("[" + Thread.currentThread().getName() + "] Order delivered");
            } catch (InterruptedException e) {
                System.out.println(e.getMessage());
            }
        }, "Delivery");
        try {
            confirmationThread.start();
            confirmationThread.join();
            preparationThread.start();
            preparationThread.join();
            deliveryThread.start();
            deliveryThread.join();
        } catch (InterruptedException e) {
            System.out.println(e.getMessage());
        }
    }
}
public class FoodDeliveryDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int orderId = sc.nextInt();
        String customerName = sc.next();
        String foodItem = sc.next();
        Order order = new Order(orderId, customerName, foodItem);
        order.processOrder();
        sc.close();
    }
}
