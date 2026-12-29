package com.capgemini.training.methods.level1;

import java.util.Scanner;

class SumNaturalNumbers {
    public static int calculateSum(int n) {
        int sum = 0;

        for (int i = 1; i <= n; i++) {
            sum += i;
        }

        return sum;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter n: ");
        int n = input.nextInt();

        if (n <= 0) {
            System.out.println("Enter a natural number");
        } else {
            System.out.println("Sum = " + calculateSum(n));
        }

        input.close();
    }
}
