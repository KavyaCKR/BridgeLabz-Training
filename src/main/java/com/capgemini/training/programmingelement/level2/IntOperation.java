package com.capgemini.training.programmingelement.level2;


import java.util.Scanner;

// Program to perform integer arithmetic operations
public class IntOperation {

    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Declare variables
        int a;
        int b;
        int c;
        int result1;
        int result2;
        int result3;
        int result4;

        // Get three integer values from user
        System.out.print("Enter value of a: ");
        a = input.nextInt();

        System.out.print("Enter value of b: ");
        b = input.nextInt();

        System.out.print("Enter value of c: ");
        c = input.nextInt();

        // Perform arithmetic operations
        // Multiplication, division and modulus have higher precedence
        result1 = a + b * c;
        result2 = a * b + c;
        result3 = c + a / b;
        result4 = a % b + c;

        // Display results
        System.out.println("The results of Int Operations are "
                + result1 + ", " + result2 + ", "
                + result3 + " and " + result4);

        input.close();
    }
}

