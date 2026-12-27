/*Problem Statement:

Design a simplified college management system using Java 
inheritance.
The system should contain:
Person
Common information:
• Name 
• Age 
• Contact number 
Student
Additional information:
• Roll number 
• Course 
• Semester 
Teacher
Additional information:
• Employee ID 
• Subject 
• Salary 
Researcher
An interface containing:
• conductResearch()
A Professor should inherit teacher-related information and 
implement research functionality.
Test Case:
===== STUDENT INFORMATION =====
Name: Rahul Sharma
Age: 20
Contact Number: 9876543210
Roll Number: 101
Course: B.Tech CSE
Semester: 4
===== PROFESSOR INFORMATION =====
Name: Dr. Ananya Sen
Age: 45
Contact Number: 9123456780
Employee ID: 501
Subject: Artificial Intelligence
Salary: Rs. 85000.0
Professor is conducting research. */

//Sourc Code: 

class Person {
    String name;
    int age;
    String contactNumber;

    Person(String name, int age, String contactNumber) {
        this.name = name;
        this.age = age;
        this.contactNumber = contactNumber;
    }

    void displayPersonInfo() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Contact Number: " + contactNumber);
    }
}

class Student extends Person {
    int rollNumber;
    String course;
    int semester;

    Student(String name, int age, String contactNumber, int rollNumber, String course, int semester) {
        super(name, age, contactNumber);
        this.rollNumber = rollNumber;
        this.course = course;
        this.semester = semester;
    }

    void displayStudentInfo() {
        System.out.println("===== STUDENT INFORMATION =====");
        displayPersonInfo();
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Course: " + course);
        System.out.println("Semester: " + semester);
    }
}

class Teacher extends Person {
    int employeeId;
    String subject;
    double salary;

    Teacher(String name, int age, String contactNumber, int employeeId, String subject, double salary) {
        super(name, age, contactNumber);
        this.employeeId = employeeId;
        this.subject = subject;
        this.salary = salary;
    }

    void displayTeacherInfo() {
        displayPersonInfo();
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Subject: " + subject);
        System.out.println("Salary: Rs. " + salary);
    }
}

interface Researcher {
    void conductResearch();
}

class Professor extends Teacher implements Researcher {
    Professor(String name, int age, String contactNumber, int employeeId, String subject, double salary) {
        super(name, age, contactNumber, employeeId, subject, salary);
    }

    public void conductResearch() {
        System.out.println("Professor is conducting research.");
    }

    void displayProfessorInfo() {
        System.out.println("===== PROFESSOR INFORMATION =====");
        displayTeacherInfo();
        conductResearch();
    }
}

public class Main {
    public static void main(String[] args) {
        Student s = new Student("Rahul Sharma", 20, "9876543210", 101, "B.Tech CSE", 4);
        Professor p = new Professor("Dr. Ananya Sen", 45, "9123456780", 501, "Artificial Intelligence", 85000.0);

        s.displayStudentInfo();
        System.out.println();
        p.displayProfessorInfo();
    }
}
