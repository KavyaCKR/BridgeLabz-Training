package com.capgemini.training.programmingelement.level1;

// Program to perform basic arithmetic operations

import java.util.Scanner;

public class BasicCalculator {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Declare variables
        double number1;
        double number2;

        // Take user input
        System.out.print("Enter first number: ");
        number1 = input.nextDouble();

        System.out.print("Enter second number: ");
        number2 = input.nextDouble();

        // Perform arithmetic operations
        double addition = number1 + number2;
        double subtraction = number1 - number2;
        double multiplication = number1 * number2;

        // Check division by zero
        if (number2 != 0) {
            double division = number1 / number2;

            System.out.println("Addition: " + addition);
            System.out.println("Subtraction: " + subtraction);
            System.out.println("Multiplication: " + multiplication);
            System.out.println("Division: " + division);
        } else {
            System.out.println("Division is not possible by zero");

            System.out.println("Addition: " + addition);
            System.out.println("Subtraction: " + subtraction);
            System.out.println("Multiplication: " + multiplication);
        }

        // Close Scanner
        input.close();
    }
}
