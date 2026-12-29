package com.capgemini.training.methods.level3;

import java.util.Scanner;

class NumberCheckerFive {
    public static int[] findFactors(int number) {
        int count = 0;

        for (int i = 1; i < number; i++) {
            if (number % i == 0) {
                count++;
            }
        }

        int[] factors = new int[count];
        int index = 0;

        for (int i = 1; i < number; i++) {
            if (number % i == 0) {
                factors[index] = i;
                index++;
            }
        }

        return factors;
    }

    public static int greatestFactor(int[] factors) {
        int greatest = 0;

        for (int i = 0; i < factors.length; i++) {
            if (factors[i] > greatest) {
                greatest = factors[i];
            }
        }

        return greatest;
    }

    public static int sumFactors(int[] factors) {
        int sum = 0;

        for (int i = 0; i < factors.length; i++) {
            sum += factors[i];
        }

        return sum;
    }

    public static long productFactors(int[] factors) {
        long product = 1;

        for (int i = 0; i < factors.length; i++) {
            product *= factors[i];
        }

        return product;
    }

    public static double sumCubeFactors(int[] factors) {
        double sum = 0;

        for (int i = 0; i < factors.length; i++) {
            sum += Math.pow(factors[i], 3);
        }

        return sum;
    }

    public static boolean isPerfect(int number, int[] factors) {
        return sumFactors(factors) == number;
    }

    public static boolean isAbundant(int number, int[] factors) {
        return sumFactors(factors) > number;
    }

    public static boolean isDeficient(int number, int[] factors) {
        return sumFactors(factors) < number;
    }

    public static int factorial(int number) {
        int fact = 1;

        for (int i = 1; i <= number; i++) {
            fact *= i;
        }

        return fact;
    }

    public static boolean isStrong(int number) {
        int temp = number;
        int sum = 0;

        do {
            int digit = temp % 10;
            sum += factorial(digit);
            temp /= 10;
        } while (temp > 0);

        return sum == number;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = input.nextInt();

        if (number <= 0) {
            System.out.println("Enter a positive number");
            input.close();
            return;
        }

        int[] factors = findFactors(number);

        System.out.print("Proper factors: ");
        for (int i = 0; i < factors.length; i++) {
            System.out.print(factors[i] + " ");
        }

        System.out.println("\nGreatest factor: " + greatestFactor(factors));
        System.out.println("Sum: " + sumFactors(factors));
        System.out.println("Product: " + productFactors(factors));
        System.out.println("Sum of cubes: " + sumCubeFactors(factors));
        System.out.println("Perfect: " + isPerfect(number, factors));
        System.out.println("Abundant: " + isAbundant(number, factors));
        System.out.println("Deficient: " + isDeficient(number, factors));
        System.out.println("Strong: " + isStrong(number));

        input.close();
    }
}
