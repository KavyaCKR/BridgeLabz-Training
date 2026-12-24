package com.capgemini.training.programmingelement.level1;

// Program to calculate area of triangle in square inches and centimeters

import java.util.Scanner;

public class TriangleArea {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Declare variables
        double base;
        double height;
        double cmPerInch = 2.54;

        // Take user input
        System.out.print("Enter base in inches: ");
        base = input.nextDouble();

        System.out.print("Enter height in inches: ");
        height = input.nextDouble();

        // Calculate area in square inches
        double areaInches = 0.5 * base * height;

        // Convert area into square centimeters
        double areaCm = areaInches * cmPerInch * cmPerInch;

        // Display result
        System.out.println("Area of triangle in square inches is "
                + areaInches);

        System.out.println("Area of triangle in square centimeters is "
                + areaCm);

        // Close Scanner
        input.close();
    }
}
