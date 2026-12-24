package com.capgemini.training.programmingelement.level2;


import java.util.Scanner;

// Program to convert weight from pounds to kilograms
public class PoundToKilogram {

    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Declare variables
        double weightInPounds;
        double weightInKilograms;

        // Declare conversion factor
        double conversionFactor = 0.45359237;

        // Get weight in pounds from user
        System.out.print("Enter weight in pounds: ");
        weightInPounds = input.nextDouble();

        // Convert pounds into kilograms
        weightInKilograms = weightInPounds * conversionFactor;

        // Display result
        System.out.println("The weight of the person in pound is "
                + weightInPounds + " and in kg is "
                + weightInKilograms);

        input.close();
    }
}

