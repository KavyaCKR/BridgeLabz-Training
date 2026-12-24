package com.capgemini.training.programmingelement.level1;

// Program to calculate discount using user input

import java.util.Scanner;

public class DiscountInput {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Declare variables
        double fee;
        double discountPercent;

        // Take user input
        System.out.print("Enter university fee: ");
        fee = input.nextDouble();

        System.out.print("Enter discount percentage: ");
        discountPercent = input.nextDouble();

        // Calculate discount
        double discount = (fee * discountPercent) / 100;

        // Calculate final fee
        double finalFee = fee - discount;

        // Display result
        System.out.println("The discount amount is INR "
                + discount
                + " and final discounted fee is INR "
                + finalFee);

        // Close Scanner
        input.close();
    }
}
