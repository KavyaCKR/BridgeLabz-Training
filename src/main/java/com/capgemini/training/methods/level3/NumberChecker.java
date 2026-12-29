package com.capgemini.training.methods.level3;

import java.util.Scanner;

class NumberChecker {
    public static int countDigits(int number) {
        int count = 0;

        do {
            count++;
            number /= 10;
        } while (number != 0);

        return count;
    }

    public static int[] getDigits(int number) {
        int count = countDigits(number);
        int[] digits = new int[count];

        for (int i = count - 1; i >= 0; i--) {
            digits[i] = number % 10;
            number /= 10;
        }

        return digits;
    }

    public static boolean isDuck(int[] digits) {
        for (int i = 1; i < digits.length; i++) {
            if (digits[i] == 0) {
                return true;
            }
        }

        return false;
    }

    public static boolean isArmstrong(int number, int[] digits) {
        int sum = 0;

        for (int i = 0; i < digits.length; i++) {
            sum += Math.pow(digits[i], digits.length);
        }

        return sum == number;
    }

    public static int[] findLargest(int[] digits) {
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        for (int i = 0; i < digits.length; i++) {
            if (digits[i] > largest) {
                secondLargest = largest;
                largest = digits[i];
            } else if (digits[i] > secondLargest &&
                    digits[i] != largest) {
                secondLargest = digits[i];
            }
        }

        return new int[]{largest, secondLargest};
    }

    public static int[] findSmallest(int[] digits) {
        int smallest = Integer.MAX_VALUE;
        int secondSmallest = Integer.MAX_VALUE;

        for (int i = 0; i < digits.length; i++) {
            if (digits[i] < smallest) {
                secondSmallest = smallest;
                smallest = digits[i];
            } else if (digits[i] < secondSmallest &&
                    digits[i] != smallest) {
                secondSmallest = digits[i];
            }
        }

        return new int[]{smallest, secondSmallest};
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = input.nextInt();

        if (number < 0) {
            System.out.println("Invalid number");
            input.close();
            return;
        }

        int[] digits = getDigits(number);

        System.out.println("Digit count: " + digits.length);
        System.out.println("Duck number: " + isDuck(digits));
        System.out.println("Armstrong number: " +
                isArmstrong(number, digits));

        int[] largest = findLargest(digits);
        int[] smallest = findSmallest(digits);

        System.out.println("Largest: " + largest[0]);
        if (largest[1] == Integer.MIN_VALUE) {
            System.out.println("No second largest distinct digit");
        } else {
            System.out.println("Second largest: " + largest[1]);
        }

        System.out.println("Smallest: " + smallest[0]);
        if (smallest[1] == Integer.MAX_VALUE) {
            System.out.println("No second smallest distinct digit");
        } else {
            System.out.println("Second smallest: " + smallest[1]);
        }

        input.close();
    }
}
