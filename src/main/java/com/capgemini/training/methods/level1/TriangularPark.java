package com.capgemini.training.methods.level1;


import java.util.Scanner;

class TriangularPark {
    public static double calculateRounds(double a, double b, double c) {
        double perimeter = a + b + c;
        return Math.ceil(5000 / perimeter);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter first side: ");
        double a = input.nextDouble();

        System.out.print("Enter second side: ");
        double b = input.nextDouble();

        System.out.print("Enter third side: ");
        double c = input.nextDouble();

        if (a <= 0 || b <= 0 || c <= 0 ||
                a + b <= c || a + c <= b || b + c <= a) {
            System.out.println("Invalid triangle");
        } else {
            System.out.println("Rounds required: " +
                    calculateRounds(a, b, c));
        }

        input.close();
    }
}
