// ============================================
//  Student Management System - OOP Mini Project
//  Concepts: Class, Array of Objects, Methods
// ============================================

import java.util.Scanner;

class Student {
    // Attributes
    int id;
    String name;
    int age;
    double marks;
    String grade;

    // Constructor
    public Student(int id, String name, int age, double marks) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.marks = marks;
        this.grade = calculateGrade(marks);
    }

    // Method to calculate grade
    public String calculateGrade(double marks) {
        if (marks >= 90) return "A+";
        else if (marks >= 80) return "A";
        else if (marks >= 70) return "B";
        else if (marks >= 60) return "C";
        else if (marks >= 50) return "D";
        else return "F";
    }

    // Method to display student info
    public void display() {
        System.out.println("-----------------------------");
        System.out.println("ID    : " + id);
        System.out.println("Name  : " + name);
        System.out.println("Age   : " + age);
        System.out.println("Marks : " + marks);
        System.out.println("Grade : " + grade);
        System.out.println("-----------------------------");
    }
}

public class StudentManagement {
    static Student[] students = new Student[50];
    static int count = 0;
    static Scanner sc = new Scanner(System.in);

    // Add new student
    public static void addStudent() {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        System.out.print("Enter Marks: ");
        double marks = sc.nextDouble();

        students[count] = new Student(id, name, age, marks);
        count++;
        System.out.println("Student added successfully!");
    }

    // Display all students
    public static void displayAll() {
        if (count == 0) {
            System.out.println("No students found!");
            return;
        }
        System.out.println("\n===== All Students =====");
        for (int i = 0; i < count; i++) {
            students[i].display();
        }
    }

    // Search student by ID
    public static void searchStudent() {
        System.out.print("Enter ID to search: ");
        int id = sc.nextInt();
        boolean found = false;

        for (int i = 0; i < count; i++) {
            if (students[i].id == id) {
                students[i].display();
                found = true;
                break;
            }
        }
        if (!found) System.out.println("Student not found!");
    }

    // Delete student by ID
    public static void deleteStudent() {
        System.out.print("Enter ID to delete: ");
        int id = sc.nextInt();

        for (int i = 0; i < count; i++) {
            if (students[i].id == id) {
                for (int j = i; j < count - 1; j++) {
                    students[j] = students[j + 1];
                }
                count--;
                System.out.println("Student deleted successfully!");
                return;
            }
        }
        System.out.println("Student not found!");
    }

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1: addStudent(); break;
                case 2: displayAll(); break;
                case 3: searchStudent(); break;
                case 4: deleteStudent(); break;
                case 5: System.out.println("Goodbye!"); break;
                default: System.out.println("Invalid choice!");
            }
        } while (choice != 5);

        sc.close();
    }
}
