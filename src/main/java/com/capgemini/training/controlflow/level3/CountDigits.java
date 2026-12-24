package com.capgemini.training.controlflow.level3;


import java.util.Scanner;

class CountDigits {
    public static void main(String[] args) {
        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get number input
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Initialize variables
        int count = 0;
        number = Math.abs(number);

        // Count digits
        while (number != 0) {
            number = number / 10;
            count++;
        }

        // Handle zero separately
        if (count == 0) {
            count = 1;
        }

        // Display count
        System.out.println("Number of digits = " + count);

        input.close();
    }
}
