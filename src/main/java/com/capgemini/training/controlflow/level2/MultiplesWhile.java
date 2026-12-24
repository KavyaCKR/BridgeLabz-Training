package com.capgemini.training.controlflow.level2;


import java.util.Scanner;

class MultiplesWhile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        if (number > 0 && number < 100) {
            int counter = 99;

            while (counter > 0) {
                if (counter % number == 0) {
                    System.out.println(counter);
                    counter--;
                    continue;
                }

                counter--;
            }
        } else {
            System.out.println("Enter a positive number less than 100");
        }
    }
}
