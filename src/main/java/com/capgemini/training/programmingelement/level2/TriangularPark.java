package com.capgemini.training.programmingelement.level2;


import java.util.Scanner;

// Program to calculate the number of rounds in a triangular park
public class TriangularPark {

    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Declare variables for triangle sides
        double side1;
        double side2;
        double side3;

        // Declare variables for distance calculation
        double totalDistanceInKm = 5.0;
        double metersPerKm = 1000.0;
        double totalDistanceInMeters;

        // Declare result variables
        double perimeter;
        double numberOfRounds;

        // Get triangle sides from user
        System.out.print("Enter first side in meters: ");
        side1 = input.nextDouble();

        System.out.print("Enter second side in meters: ");
        side2 = input.nextDouble();

        System.out.print("Enter third side in meters: ");
        side3 = input.nextDouble();

        // Convert kilometers into meters
        totalDistanceInMeters = totalDistanceInKm * metersPerKm;

        // Calculate perimeter of triangular park
        perimeter = side1 + side2 + side3;

        // Calculate number of rounds
        numberOfRounds = totalDistanceInMeters / perimeter;

        // Display result
        System.out.println("The total number of rounds the athlete "
                + "will run is " + numberOfRounds
                + " to complete 5 km");

        input.close();
    }
}

