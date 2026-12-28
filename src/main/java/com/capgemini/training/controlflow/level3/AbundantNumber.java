package com.capgemini.training.controlflow.level3;


import java.util.Scanner;

class AbundantNumber {
    public static void main(String[] args) {
        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get number input
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Initialize sum
        int sum = 0;

        // Find factors and calculate sum
        for (int i = 1; i < number; i++) {
            if (number % i == 0) {
                sum = sum + i;
            }
        }

        // Check abundant number
        if (number > 0 && sum > number) {
            System.out.println(number + " is an Abundant Number");
        } else {
            System.out.println(number + " is not an Abundant Number");
        }

        input.close();
    }
}
