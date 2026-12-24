package com.capgemini.training.programmingelement.level1;

// Program to convert height from centimeters into feet and inches

import java.util.Scanner;

public class HeightConversion {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Declare variables
        double heightCm;
        double cmPerInch = 2.54;
        int inchesPerFoot = 12;

        // Take user input
        System.out.print("Enter your height in centimeters: ");
        heightCm = input.nextDouble();

        // Convert centimeters into inches
        double totalInches = heightCm / cmPerInch;

        // Calculate feet
        int feet = (int) (totalInches / inchesPerFoot);

        // Calculate remaining inches
        double inches = totalInches % inchesPerFoot;

        // Display result
        System.out.println("Your Height in cm is " + heightCm
                + " while in feet is " + feet
                + " and inches is " + inches);

        // Close Scanner
        input.close();
    }
}
