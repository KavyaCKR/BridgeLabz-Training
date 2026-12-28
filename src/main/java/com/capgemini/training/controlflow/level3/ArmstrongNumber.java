package com.capgemini.training.controlflow.level3;


import java.util.Scanner;

class ArmstrongNumber {
    public static void main(String[] args) {
        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get number input
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Initialize variables
        int originalNumber = number;
        int temp = Math.abs(number);
        int sum = 0;

        // Calculate sum of cubes of digits
        while (temp != 0) {
            int digit = temp % 10;
            int cube = digit * digit * digit;

            sum = sum + cube;
            temp = temp / 10;
        }

        // Check Armstrong number
        if (number >= 0 && sum == originalNumber) {
            System.out.println(number + " is an Armstrong Number");
        } else {
            System.out.println(number + " is not an Armstrong Number");
        }

        input.close();
    }
}
