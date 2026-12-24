package com.capgemini.training.programmingelement.level2;


import java.util.Scanner;

// Program to convert Celsius into Fahrenheit
public class CelsiusToFahrenheit {

    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Declare variables
        double celsius;
        double fahrenheitResult;

        // Fixed conversion values
        double conversionFactor = 9.0 / 5.0;
        double constantValue = 32.0;

        // Get temperature in Celsius
        System.out.print("Enter temperature in Celsius: ");
        celsius = input.nextDouble();

        // Convert Celsius to Fahrenheit
        fahrenheitResult = (celsius * conversionFactor)
                + constantValue;

        // Display result
        System.out.println("The " + celsius
                + " Celsius is " + fahrenheitResult
                + " Fahrenheit");

        input.close();
    }
}

