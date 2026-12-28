package com.capgemini.training.arrays.level1;


import java.util.Scanner;

class StoreNumbers {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double[] numbers = new double[10];
        int index = 0;
        double total = 0.0;

        // Accept numbers until 0, negative, or array is full
        while (true) {
            if (index == numbers.length) {
                break;
            }

            System.out.print("Enter a number: ");
            double number = input.nextDouble();

            if (number <= 0) {
                break;
            }

            numbers[index] = number;
            index++;
        }

        // Calculate sum
        for (int i = 0; i < index; i++) {
            System.out.println(numbers[i]);
            total += numbers[i];
        }

        System.out.println("Total = " + total);
        input.close();
    }
}
