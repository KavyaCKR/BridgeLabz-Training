package com.capgemini.training.programmingelement.level2;


import java.util.Scanner;

// Program to calculate total travel distance and average speed
public class TravelDetails {

    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Declare String variables
        String name;
        String fromCity;
        String viaCity;
        String toCity;

        // Declare distance and time variables
        double distanceFromToVia;
        double distanceViaToFinalCity;
        double timeTaken;

        // Declare result variables
        double totalDistance;
        double averageSpeed;

        // Get personal and travel details
        System.out.print("Enter name: ");
        name = input.nextLine();

        System.out.print("Enter starting city: ");
        fromCity = input.nextLine();

        System.out.print("Enter via city: ");
        viaCity = input.nextLine();

        System.out.print("Enter destination city: ");
        toCity = input.nextLine();

        // Get distances in miles
        System.out.print("Enter distance from starting city to via city: ");
        distanceFromToVia = input.nextDouble();

        System.out.print("Enter distance from via city to destination: ");
        distanceViaToFinalCity = input.nextDouble();

        // Get travel time in hours
        System.out.print("Enter time taken in hours: ");
        timeTaken = input.nextDouble();

        // Calculate total distance
        totalDistance = distanceFromToVia
                + distanceViaToFinalCity;

        // Calculate average speed
        averageSpeed = totalDistance / timeTaken;

        // Display travel details
        System.out.println("\nTravel Details");
        System.out.println("Name: " + name);
        System.out.println("Starting City: " + fromCity);
        System.out.println("Via City: " + viaCity);
        System.out.println("Destination City: " + toCity);
        System.out.println("Total Distance: " + totalDistance + " miles");
        System.out.println("Time Taken: " + timeTaken + " hours");
        System.out.println("Average Speed: " + averageSpeed + " miles/hour");

        input.close();
    }
}

