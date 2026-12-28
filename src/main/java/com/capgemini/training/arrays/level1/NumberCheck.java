package com.capgemini.training.arrays.level1;


import java.util.Scanner;

class NumberCheck {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int[] numbers = new int[5];

        // Input numbers
        for (int i = 0; i < numbers.length; i++) {
            System.out.print("Enter number: ");
            numbers[i] = input.nextInt();
        }

        // Check each number
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] > 0) {
                if (numbers[i] % 2 == 0) {
                    System.out.println(numbers[i] + " is positive and even");
                } else {
                    System.out.println(numbers[i] + " is positive and odd");
                }
            } else if (numbers[i] < 0) {
                System.out.println(numbers[i] + " is negative");
            } else {
                System.out.println("Number is zero");
            }
        }

        // Compare first and last elements
        if (numbers[0] == numbers[4]) {
            System.out.println("First and last are equal");
        } else if (numbers[0] > numbers[4]) {
            System.out.println("First is greater");
        } else {
            System.out.println("Last is greater");
        }

        input.close();
    }
}
