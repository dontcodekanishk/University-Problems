/* Problem Statement:
Develop a Java Employee Management System.
Create an Employee class in the emp package. The class should 
contain the following employee information:
• Employee Name 
• Employee ID
• Salary
• Department 
Declare these members using different access modifiers:
• name as private
• employeeId as default (package-private)
• salary as protected
• department as public
Next, create an HRManager class in a separate hr package. The HRManager class must inherit from the Employee class. 
Finally, create a Main class outside of emp and hr package. The Main class should create an object of HRManager and display the employee information that is legally accessible.
Input:
Employee Name: Rahul
Employee ID: 101
Salary: 45000
Department: Computer 
Science
Expected Output:
===== EMPLOYEE 
INFORMATION =====
Employee Name: Rahul
Employee ID: 101
Salary: 45000.0
Department: Computer Science*/

//Source Code:
//HR manager:

package hr;
import emp.Employee;
public class HRManager extends Employee {
    public HRManager(String name, int employeeId, double salary, String department) {
        super(name, employeeId, salary, department);
    }
    public void displayAccessibleInfo() {
        System.out.println("===== EMPLOYEE INFORMATION =====");
        System.out.println("Employee Name: " + getName());
        System.out.println("Employee ID: " + getEmployeeId());
        System.out.println("Salary: " + salary);
        System.out.println("Department: " + department);
    }
}

//EMP:

package emp;
public class Employee {
    private String name;
    int employeeId;
    protected double salary;
    public String department;
    public Employee(String name, int employeeId, double salary, String department) {
        this.name = name;
        this.employeeId = employeeId;
        this.salary = salary;
        this.department = department;
    }
    public String getName() {
        return name;
    }
    public int getEmployeeId() {
        return employeeId;
    }
}

//App:

package app;
import java.util.Scanner;
import hr.HRManager;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine();
        int id = sc.nextInt();
        double salary = sc.nextDouble();
        sc.nextLine();
        String department = sc.nextLine();
        HRManager mgr = new HRManager(name, id, salary, department);
        mgr.displayAccessibleInfo();
        sc.close();
    }
}
