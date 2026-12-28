package com.capgemini.training.controlflow.level3;


import java.util.Scanner;

class PrimeNumber {
    public static void main(String[] args) {
        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get number input
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Initialize isPrime variable
        boolean isPrime = true;

        // Check prime number
        if (number <= 1) {
            isPrime = false;
        } else {
            for (int i = 2; i < number; i++) {
                if (number % i == 0) {
                    isPrime = false;
                    break;
                }
            }
        }

        // Display result
        if (isPrime) {
            System.out.println(number + " is a Prime Number");
        } else {
            System.out.println(number + " is not a Prime Number");
        }

        input.close();
    }
}
