/* Problem Statement:
An electricity board wants to develop a simple Java program to 
calculate a customer's electricity bill. The customer details and the 
number of units consumed will be provided through command-line 
arguments.
Write a Java program that accepts the following information 
through command-line arguments:
1. Customer Name 
2. Customer ID 
3. Number of units consumed 
Calculate the electricity bill according to the following tariff:
Units Consumed Rate per Unit
First 100 units ₹2.00
Next 100 units (101–200) ₹3.00
Above 200 units ₹5.00
Additionally, add a 5% surcharge to the calculated bill if the total 
bill before surcharge exceeds ₹1,000.
Sample Input
java ElectricityBill "Rahul" 1025 250
Expected Output
Customer Name : Rahul
Customer ID : 1
Units Consumed : 1025
Basic Bill : Rs.4625.00
Surcharge : Rs.231.25
Total Bill : Rs.4856.25*/

//Source Code:
public class ElectricityBill {
    public static void main(String[] args) {
        if (args.length < 3) {
            System.out.println("Usage: java ElectricityBill <CustomerName> <CustomerID> <UnitsConsumed>");
            return;
        }

        String customerName = args[0];
        String customerId = args[1];
        int units = Integer.parseInt(args[2]);

        double basicBill = 0.0;
        if (units <= 100) {
            basicBill = units * 2.0;
        } else if (units <= 200) {
            basicBill = (100 * 2.0) + ((units - 100) * 3.0);
        } else {
            basicBill = (100 * 2.0) + (100 * 3.0) + ((units - 200) * 5.0);
        }

        double surcharge = 0.0;
        if (basicBill > 1000.0) {
            surcharge = basicBill * 0.05;
        }

        double totalBill = basicBill + surcharge;

        System.out.println("Customer Name: " + customerName);
        System.out.println("Customer ID: " + customerId);
        System.out.println("Units Consumed: " + units);
        System.out.printf("Basic Bill: Rs.%.2f%n", basicBill);
        System.out.printf("Surcharge: Rs.%.2f%n", surcharge);
        System.out.printf("Total Bill: Rs.%.2f%n", totalBill);
    }
}
