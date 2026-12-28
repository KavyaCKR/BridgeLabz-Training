package com.capgemini.training.arrays.level2;


import java.util.Scanner;

class ReverseNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = input.nextInt();

        if (number < 0) {
            System.out.println("Invalid number");
            input.close();
            return;
        }

        int temp = number;
        int count = 0;

        // Count digits
        do {
            count++;
            temp /= 10;
        } while (temp > 0);

        int[] digits = new int[count];

        // Store digits
        for (int i = 0; i < digits.length; i++) {
            digits[i] = number % 10;
            number /= 10;
        }

        // Display digits in reverse of stored order
        System.out.print("Reversed number: ");

        for (int i = 0; i < digits.length; i++) {
            System.out.print(digits[i]);
        }

        input.close();
    }
}
