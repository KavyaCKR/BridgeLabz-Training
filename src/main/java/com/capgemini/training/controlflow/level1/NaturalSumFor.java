package com.capgemini.training.controlflow.level1;


import java.util.Scanner;

class NaturalSumFor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        if (number > 0) {
            int sum = 0;

            for (int i = 1; i <= number; i++) {
                sum = sum + i;
            }

            int formula = number * (number + 1) / 2;

            System.out.println("Sum using for loop = " + sum);
            System.out.println("Sum using formula = " + formula);

            System.out.println("Are both results equal? " + (sum == formula));
        } else {
            System.out.println("Not a natural number");
        }
    }
}
