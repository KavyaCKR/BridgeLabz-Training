package com.capgemini.training.controlflow.level1;


import java.util.Scanner;

class FactorialWhile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        if (number >= 0) {
            long factorial = 1;
            int i = 1;

            while (i <= number) {
                factorial = factorial * i;
                i++;
            }

            System.out.println("Factorial = " + factorial);
        } else {
            System.out.println("Not a natural number");
        }
    }
}
