package com.capgemini.training.programmingelement.level1;

// Program to convert kilometers into miles

public class KmToMiles {
    public static void main(String[] args) {

        // Declare distance
        double kilometers = 10.8;
        double conversionFactor = 1.6;

        // Calculate miles
        double miles = kilometers / conversionFactor;

        // Display result
        System.out.println("The distance " + kilometers
                + " km in miles is " + miles);
    }
}
