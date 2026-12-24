package com.capgemini.training.programmingelement.level1;

// Program to calculate side of square using perimeter

import java.util.Scanner;

public class SquareSide {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Declare variables
        double perimeter;
        double numberOfSides = 4;

        // Take user input
        System.out.print("Enter perimeter of square: ");
        perimeter = input.nextDouble();

        // Calculate side
        double side = perimeter / numberOfSides;

        // Display result
        System.out.println("The length of the side is "
                + side + " whose perimeter is " + perimeter);

        // Close Scanner
        input.close();
    }
}
