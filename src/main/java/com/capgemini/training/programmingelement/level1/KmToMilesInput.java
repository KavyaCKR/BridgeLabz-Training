package com.capgemini.training.programmingelement.level1;

// Program to convert kilometers into miles using user input

import java.util.Scanner;

public class KmToMilesInput {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Declare variables
        double km;
        double conversionFactor = 1.6;

        // Take user input
        System.out.print("Enter distance in kilometers: ");
        km = input.nextDouble();

        // Calculate miles
        double miles = km / conversionFactor;

        // Display result
        System.out.println("The total miles is " + miles
                + " mile for the given " + km + " km");

        // Close Scanner
        input.close();
    }
}
