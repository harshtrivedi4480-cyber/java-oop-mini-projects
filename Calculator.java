// ============================================
//  Calculator - OOP Mini Project
//  Concepts: Class, Methods, Object creation
// ============================================

import java.util.Scanner;

class Calculator {
    // Attributes
    private double result;

    // Constructor
    public Calculator() {
        this.result = 0;
    }

    // Methods
    public double add(double a, double b) {
        return a + b;
    }

    public double subtract(double a, double b) {
        return a - b;
    }

    public double multiply(double a, double b) {
        return a * b;
    }

    public double divide(double a, double b) {
        if (b == 0) {
            System.out.println("Error: Division by zero!");
            return 0;
        }
        return a / b;
    }

    public double modulus(double a, double b) {
        return a % b;
    }

    public void displayResult(double result) {
        System.out.println("Result: " + result);
    }
}

public class CalculatorMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Calculator calc = new Calculator();

        System.out.println("===== OOP Calculator =====");

        System.out.print("Enter first number: ");
        double a = sc.nextDouble();

        System.out.print("Enter second number: ");
        double b = sc.nextDouble();

        System.out.println("\nChoose operation:");
        System.out.println("1. Addition");
        System.out.println("2. Subtraction");
        System.out.println("3. Multiplication");
        System.out.println("4. Division");
        System.out.println("5. Modulus");
        System.out.print("Enter choice: ");
        int choice = sc.nextInt();

        double result = 0;

        switch (choice) {
            case 1: result = calc.add(a, b); break;
            case 2: result = calc.subtract(a, b); break;
            case 3: result = calc.multiply(a, b); break;
            case 4: result = calc.divide(a, b); break;
            case 5: result = calc.modulus(a, b); break;
            default: System.out.println("Invalid choice!");
        }

        calc.displayResult(result);
        sc.close();
    }
}
