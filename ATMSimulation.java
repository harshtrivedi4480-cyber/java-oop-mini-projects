// ============================================
//  ATM Simulation - OOP Mini Project
//  Concepts: Class, Encapsulation, Methods, Conditions
// ============================================

import java.util.Scanner;

class BankAccount {
    // Private attributes (Encapsulation)
    private String accountHolder;
    private int pin;
    private double balance;

    // Constructor
    public BankAccount(String accountHolder, int pin, double initialBalance) {
        this.accountHolder = accountHolder;
        this.pin = pin;
        this.balance = initialBalance;
    }

    // Validate PIN
    public boolean validatePin(int enteredPin) {
        return this.pin == enteredPin;
    }

    // Check balance
    public void checkBalance() {
        System.out.println("Account Holder : " + accountHolder);
        System.out.println("Current Balance: Rs. " + balance);
    }

    // Deposit money
    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid deposit amount!");
            return;
        }
        balance += amount;
        System.out.println("Rs. " + amount + " deposited successfully!");
        System.out.println("New Balance: Rs. " + balance);
    }

    // Withdraw money
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount!");
            return;
        }
        if (amount > balance) {
            System.out.println("Insufficient balance!");
            System.out.println("Available Balance: Rs. " + balance);
            return;
        }
        balance -= amount;
        System.out.println("Rs. " + amount + " withdrawn successfully!");
        System.out.println("Remaining Balance: Rs. " + balance);
    }

    // Change PIN
    public void changePin(int oldPin, int newPin) {
        if (this.pin == oldPin) {
            this.pin = newPin;
            System.out.println("PIN changed successfully!");
        } else {
            System.out.println("Incorrect old PIN!");
        }
    }

    // Getter for account holder name
    public String getAccountHolder() {
        return accountHolder;
    }
}

public class ATMSimulation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Pre-loaded account
        BankAccount account = new BankAccount("Harsh Trivedi", 1234, 10000.0);

        System.out.println("=============================");
        System.out.println("      Welcome to ATM         ");
        System.out.println("=============================");

        // PIN verification (max 3 attempts)
        int attempts = 0;
        boolean access = false;

        while (attempts < 3) {
            System.out.print("Enter your PIN: ");
            int pin = sc.nextInt();

            if (account.validatePin(pin)) {
                access = true;
                break;
            } else {
                attempts++;
                System.out.println("Wrong PIN! Attempts left: " + (3 - attempts));
            }
        }

        if (!access) {
            System.out.println("Card blocked! Too many wrong attempts.");
            sc.close();
            return;
        }

        System.out.println("\nWelcome, " + account.getAccountHolder() + "!");

        int choice;
        do {
            System.out.println("\n===== ATM Menu =====");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Change PIN");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    account.checkBalance();
                    break;

                case 2:
                    System.out.print("Enter deposit amount: Rs. ");
                    double depositAmt = sc.nextDouble();
                    account.deposit(depositAmt);
                    break;

                case 3:
                    System.out.print("Enter withdrawal amount: Rs. ");
                    double withdrawAmt = sc.nextDouble();
                    account.withdraw(withdrawAmt);
                    break;

                case 4:
                    System.out.print("Enter old PIN: ");
                    int oldPin = sc.nextInt();
                    System.out.print("Enter new PIN: ");
                    int newPin = sc.nextInt();
                    account.changePin(oldPin, newPin);
                    break;

                case 5:
                    System.out.println("Thank you for using ATM. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 5);

        sc.close();
    }
}
