package com.capgemini.training.controlflow.level3;


import java.util.Scanner;

class HarshadNumber {
    public static void main(String[] args) {
        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get number input
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Initialize variables
        int temp = number;
        int sum = 0;

        // Calculate sum of digits
        while (temp != 0) {
            int digit = temp % 10;
            sum = sum + digit;
            temp = temp / 10;
        }

        // Check Harshad number
        if (number > 0 && number % sum == 0) {
            System.out.println(number + " is a Harshad Number");
        } else {
            System.out.println(number + " is not a Harshad Number");
        }

        input.close();
    }
}
