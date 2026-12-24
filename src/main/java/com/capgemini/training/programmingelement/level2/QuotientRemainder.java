package com.capgemini.training.programmingelement.level2;


import java.util.Scanner;

// Program to calculate quotient and remainder
public class QuotientRemainder {

    public static void main(String[] args) {

        // Create Scanner object to get user input
        Scanner input = new Scanner(System.in);

        // Declare and initialize variables
        int number1;
        int number2;
        int quotient;
        int remainder;

        // Take two numbers as input
        System.out.print("Enter first number: ");
        number1 = input.nextInt();

        System.out.print("Enter second number: ");
        number2 = input.nextInt();

        // Calculate quotient and remainder
        quotient = number1 / number2;
        remainder = number1 % number2;

        // Display the results
        System.out.println("The Quotient is " + quotient
                + " and Remainder is " + remainder
                + " of two numbers " + number1
                + " and " + number2);

        // Close Scanner
        input.close();
    }
}

