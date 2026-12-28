package com.capgemini.training.arrays.level2;


import java.util.Scanner;

class LargestDigits {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = input.nextInt();

        if (number < 0) {
            System.out.println("Invalid number");
            input.close();
            return;
        }

        int[] digits = new int[10];
        int index = 0;

        // Store digits in array
        do {
            if (index == digits.length) {
                break;
            }

            digits[index] = number % 10;
            number /= 10;
            index++;
        } while (number != 0);

        int largest = -1;
        int secondLargest = -1;

        // Find largest and second largest
        for (int i = 0; i < index; i++) {
            if (digits[i] > largest) {
                secondLargest = largest;
                largest = digits[i];
            } else if (digits[i] > secondLargest &&
                       digits[i] != largest) {
                secondLargest = digits[i];
            }
        }

        System.out.println("Largest digit: " + largest);

        if (secondLargest == -1) {
            System.out.println("No second largest distinct digit");
        } else {
            System.out.println("Second largest digit: " + secondLargest);
        }

        input.close();
    }
}
