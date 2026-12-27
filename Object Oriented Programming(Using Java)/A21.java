/* Problem Statement:

Develop a Student Result Management System using Java 
packages.
Package student
• Create a class Student. 
• Store: 
o Student ID 
o Student Name 
o Roll Number 
• Provide methods to display student information. 
Package result
• Create a class Result. 
• Store marks in three subjects. 
• Calculate: 
o Total marks 
o Percentage 
o Result (Pass if percentage ≥ 40, otherwise Fail) 
Package app
• Create Main. 
• Import classes from the student and result packages. 
• Accept student details and marks from the user. 
• Display the complete result. 
Test Case 1
Input
Student ID: 101
Name: Rahul
Roll No: 25
Marks 1: 75
Marks 2: 80
Marks 3: 65
Expected Output
Student ID: 101
Name: Rahul
Roll No: 25
Total Marks: 220
Percentage: 73.33
Result: Pass
Test Case 2
Input
Student ID: 102
Name: Ankit
Roll No: 26
Marks 1: 35
Marks 2: 42
Marks 3: 30
Expected Output
Student ID: 102
Name: Ankit
Roll No: 26
Total Marks: 107
Percentage: 35.67
Result: Fail*/

//Source Code:

//Student:
package student;

public class Student {
    private int studentId;
    private String name;
    private int rollNo;

    public Student(int studentId, String name, int rollNo) {
        this.studentId = studentId;
        this.name = name;
        this.rollNo = rollNo;
    }

    public void displayStudentInfo() {
        System.out.println("Student ID: " + studentId);
        System.out.println("Name: " + name);
        System.out.println("Roll No: " + rollNo);
    }
}

//Result:
package result;

public class Result {
    private int m1;
    private int m2;
    private int m3;

    public Result(int m1, int m2, int m3) {
        this.m1 = m1;
        this.m2 = m2;
        this.m3 = m3;
    }

    public void displayResult() {
        int total = m1 + m2 + m3;
        double percentage = total / 3.0;
        String status = (percentage >= 40.0) ? "Pass" : "Fail";

        System.out.println("Total Marks: " + total);
        System.out.printf("Percentage: %.2f%n", percentage);
        System.out.println("Result: " + status);
    }
}

//App:
package app;

import java.util.Scanner;
import student.Student;
import result.Result;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Student ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.print("Roll No: ");
        int rollNo = sc.nextInt();

        System.out.print("Marks 1: ");
        int m1 = sc.nextInt();

        System.out.print("Marks 2: ");
        int m2 = sc.nextInt();

        System.out.print("Marks 3: ");
        int m3 = sc.nextInt();

        Student s = new Student(id, name, rollNo);
        Result r = new Result(m1, m2, m3);

        System.out.println();
        s.displayStudentInfo();
        r.displayResult();

        sc.close();
    }
}
