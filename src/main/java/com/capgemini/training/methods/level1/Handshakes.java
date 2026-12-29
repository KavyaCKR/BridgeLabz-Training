package com.capgemini.training.methods.level1;

import java.util.Scanner;

class Handshakes {
    public static int calculateHandshakes(int n) {
        return (n * (n - 1)) / 2;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = input.nextInt();

        if (n < 0) {
            System.out.println("Invalid number");
        } else {
            System.out.println("Maximum handshakes: " +
                    calculateHandshakes(n));
        }

        input.close();
    }
}
