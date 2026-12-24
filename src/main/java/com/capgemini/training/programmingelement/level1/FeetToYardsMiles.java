package com.capgemini.training.programmingelement.level1;

// Program to convert distance in feet into yards and miles

import java.util.Scanner;

public class FeetToYardsMiles {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Declare variables
        double distanceInFeet;
        double feetPerYard = 3;
        double yardsPerMile = 1760;

        // Take user input
        System.out.print("Enter distance in feet: ");
        distanceInFeet = input.nextDouble();

        // Convert feet into yards
        double distanceInYards = distanceInFeet / feetPerYard;

        // Convert yards into miles
        double distanceInMiles = distanceInYards / yardsPerMile;

        // Display result
        System.out.println("Distance in feet is " + distanceInFeet);
        System.out.println("Distance in yards is " + distanceInYards);
        System.out.println("Distance in miles is " + distanceInMiles);

        // Close Scanner
        input.close();
    }
}
