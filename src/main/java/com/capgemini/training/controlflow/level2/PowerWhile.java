package com.capgemini.training.controlflow.level2;


import java.util.Scanner;

class PowerWhile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter base number: ");
        int number = sc.nextInt();

        System.out.print("Enter power: ");
        int power = sc.nextInt();

        if (number > 0 && power >= 0) {
            int result = 1;
            int counter = 0;

            while (counter < power) {
                result = result * number;
                counter++;
            }

            System.out.println("Result = " + result);
        } else {
            System.out.println("Enter a positive base and non-negative power");
        }
    }
}
