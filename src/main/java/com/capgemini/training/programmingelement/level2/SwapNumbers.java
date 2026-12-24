package com.capgemini.training.programmingelement.level2;


import java.util.Scanner;

// Program to swap two numbers using a temporary variable
public class SwapNumbers {

    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Declare variables
        int number1;
        int number2;
        int temp;

        // Get two numbers from user
        System.out.print("Enter first number: ");
        number1 = input.nextInt();

        System.out.print("Enter second number: ");
        number2 = input.nextInt();

        // Swap the numbers using temporary variable
        temp = number1;
        number1 = number2;
        number2 = temp;

        // Display swapped numbers
        System.out.println("The swapped numbers are "
                + number1 + " and " + number2);

        input.close();
    }
}

