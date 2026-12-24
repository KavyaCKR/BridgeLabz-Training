package com.capgemini.training.programmingelement.level1;

// Program to calculate total purchase price

import java.util.Scanner;

public class TotalPurchasePrice {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Declare variables
        double unitPrice;
        int quantity;

        // Take user input
        System.out.print("Enter unit price: ");
        unitPrice = input.nextDouble();

        System.out.print("Enter quantity: ");
        quantity = input.nextInt();

        // Calculate total price
        double totalPrice = unitPrice * quantity;

        // Display result
        System.out.println("The total purchase price is INR "
                + totalPrice + " if the quantity is " + quantity
                + " and unit price is INR " + unitPrice);

        // Close Scanner
        input.close();
    }
}
