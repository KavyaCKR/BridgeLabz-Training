package com.capgemini.training.programmingelement.level2;


import java.util.Scanner;

// Program to convert Fahrenheit into Celsius
public class FahrenheitToCelsius {

    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Declare variables
        double fahrenheit;
        double celsiusResult;

        // Fixed conversion values
        double constantValue = 32.0;
        double conversionFactor = 5.0 / 9.0;

        // Get temperature in Fahrenheit
        System.out.print("Enter temperature in Fahrenheit: ");
        fahrenheit = input.nextDouble();

        // Convert Fahrenheit to Celsius
        celsiusResult = (fahrenheit - constantValue)
                * conversionFactor;

        // Display result
        System.out.println("The " + fahrenheit
                + " Fahrenheit is " + celsiusResult
                + " Celsius");

        input.close();
    }
}

