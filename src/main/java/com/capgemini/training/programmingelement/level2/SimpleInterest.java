package com.capgemini.training.programmingelement.level2;


import java.util.Scanner;

// Program to calculate simple interest
public class SimpleInterest {

    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Declare variables
        double principal;
        double rate;
        double time;
        double simpleInterest;

        // Declare fixed value
        double percentageValue = 100.0;

        // Get principal amount
        System.out.print("Enter principal amount: ");
        principal = input.nextDouble();

        // Get rate of interest
        System.out.print("Enter rate of interest: ");
        rate = input.nextDouble();

        // Get time period
        System.out.print("Enter time in years: ");
        time = input.nextDouble();

        // Calculate simple interest
        simpleInterest = (principal * rate * time) / percentageValue;

        // Display result
        System.out.println("The Simple Interest is " + simpleInterest
                + " for Principal " + principal
                + ", Rate of Interest " + rate
                + " and Time " + time);

        input.close();
    }
}

