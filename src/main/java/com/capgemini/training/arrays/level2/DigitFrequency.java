package com.capgemini.training.arrays.level2;


import java.util.Scanner;

class DigitFrequency {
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

        // Frequency array for digits 0 to 9
        int[] frequency = new int[10];

        for (int i = 0; i < digits.length; i++) {
            frequency[digits[i]]++;
        }

        // Display frequency
        for (int i = 0; i < frequency.length; i++) {
            if (frequency[i] > 0) {
                System.out.println(i + " occurs " + frequency[i] + " times");
            }
        }

        input.close();
    }
}
