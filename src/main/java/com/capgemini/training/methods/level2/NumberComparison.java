package com.capgemini.training.methods.level2;

import java.util.Scanner;

class NumberComparison {
    public static boolean isPositive(int number) {
        return number > 0;
    }

    public static boolean isEven(int number) {
        return number % 2 == 0;
    }

    public static int compare(int number1, int number2) {
        if (number1 > number2) {
            return 1;
        } else if (number1 < number2) {
            return -1;
        } else {
            return 0;
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int[] numbers = new int[5];

        for (int i = 0; i < numbers.length; i++) {
            System.out.print("Enter number: ");
            numbers[i] = input.nextInt();

            if (numbers[i] > 0) {
                if (isEven(numbers[i])) {
                    System.out.println("Positive even");
                } else {
                    System.out.println("Positive odd");
                }
            } else if (numbers[i] < 0) {
                System.out.println("Negative");
            } else {
                System.out.println("Zero");
            }
        }

        int result = compare(numbers[0], numbers[4]);

        if (result == 1) {
            System.out.println("First number is greater");
        } else if (result == -1) {
            System.out.println("Last number is greater");
        } else {
            System.out.println("Both are equal");
        }

        input.close();
    }
}
