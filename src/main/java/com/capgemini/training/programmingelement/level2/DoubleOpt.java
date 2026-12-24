package com.capgemini.training.programmingelement.level2;


import java.util.Scanner;

// Program to perform arithmetic operations using double values
public class DoubleOpt {

    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Declare variables
        double a;
        double b;
        double c;
        double result1;
        double result2;
        double result3;
        double result4;

        // Get three double values from user
        System.out.print("Enter value of a: ");
        a = input.nextDouble();

        System.out.print("Enter value of b: ");
        b = input.nextDouble();

        System.out.print("Enter value of c: ");
        c = input.nextDouble();

        // Perform arithmetic operations
        result1 = a + b * c;
        result2 = a * b + c;
        result3 = c + a / b;
        result4 = a % b + c;

        // Display results
        System.out.println("The results of Double Operations are "
                + result1 + ", " + result2 + ", "
                + result3 + " and " + result4);

        input.close();
    }
}

