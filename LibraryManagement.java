// ============================================
//  Library Management System - OOP Mini Project
//  Concepts: Class, Objects, Boolean flags, Methods
// ============================================

import java.util.Scanner;

class Book {
    // Attributes
    int bookId;
    String title;
    String author;
    boolean isAvailable;

    // Constructor
    public Book(int bookId, String title, String author) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.isAvailable = true; // available by default
    }

    // Display book info
    public void display() {
        System.out.println("-----------------------------");
        System.out.println("Book ID   : " + bookId);
        System.out.println("Title     : " + title);
        System.out.println("Author    : " + author);
        System.out.println("Status    : " + (isAvailable ? "Available" : "Issued"));
        System.out.println("-----------------------------");
    }
}

public class LibraryManagement {
    static Book[] books = new Book[50];
    static int count = 0;
    static Scanner sc = new Scanner(System.in);

    // Add book
    public static void addBook() {
        System.out.print("Enter Book ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Title: ");
        String title = sc.nextLine();
        System.out.print("Enter Author: ");
        String author = sc.nextLine();

        books[count] = new Book(id, title, author);
        count++;
        System.out.println("Book added successfully!");
    }

    // Display all books
    public static void displayAll() {
        if (count == 0) {
            System.out.println("No books in library!");
            return;
        }
        System.out.println("\n===== All Books =====");
        for (int i = 0; i < count; i++) {
            books[i].display();
        }
    }

    // Issue book
    public static void issueBook() {
        System.out.print("Enter Book ID to issue: ");
        int id = sc.nextInt();

        for (int i = 0; i < count; i++) {
            if (books[i].bookId == id) {
                if (books[i].isAvailable) {
                    books[i].isAvailable = false;
                    System.out.println("Book issued successfully!");
                } else {
                    System.out.println("Book is already issued!");
                }
                return;
            }
        }
        System.out.println("Book not found!");
    }

    // Return book
    public static void returnBook() {
        System.out.print("Enter Book ID to return: ");
        int id = sc.nextInt();

        for (int i = 0; i < count; i++) {
            if (books[i].bookId == id) {
                if (!books[i].isAvailable) {
                    books[i].isAvailable = true;
                    System.out.println("Book returned successfully!");
                } else {
                    System.out.println("Book was not issued!");
                }
                return;
            }
        }
        System.out.println("Book not found!");
    }

    // Search book by title
    public static void searchBook() {
        sc.nextLine();
        System.out.print("Enter title to search: ");
        String title = sc.nextLine().toLowerCase();

        boolean found = false;
        for (int i = 0; i < count; i++) {
            if (books[i].title.toLowerCase().contains(title)) {
                books[i].display();
                found = true;
            }
        }
        if (!found) System.out.println("No book found with that title!");
    }

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n===== Library Management System =====");
            System.out.println("1. Add Book");
            System.out.println("2. Display All Books");
            System.out.println("3. Issue Book");
            System.out.println("4. Return Book");
            System.out.println("5. Search Book");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1: addBook(); break;
                case 2: displayAll(); break;
                case 3: issueBook(); break;
                case 4: returnBook(); break;
                case 5: searchBook(); break;
                case 6: System.out.println("Goodbye!"); break;
                default: System.out.println("Invalid choice!");
            }
        } while (choice != 6);

        sc.close();
    }
}
