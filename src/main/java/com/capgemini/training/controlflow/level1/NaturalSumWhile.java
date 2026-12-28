package com.capgemini.training.controlflow.level1;


import java.util.Scanner;

class NaturalSumWhile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        if (number > 0) {
            int sum = 0;
            int i = 1;

            while (i <= number) {
                sum = sum + i;
                i++;
            }

            int formula = number * (number + 1) / 2;

            System.out.println("Sum using while loop = " + sum);
            System.out.println("Sum using formula = " + formula);

            System.out.println("Are both results equal? " + (sum == formula));
        } else {
            System.out.println("Not a natural number");
        }
    }
}
