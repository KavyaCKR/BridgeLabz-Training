package com.capgemini.training.programmingelement.level1;

// Program to calculate discounted university fee

public class DiscountedFee {
    public static void main(String[] args) {

        // Declare variables
        double fee = 125000;
        double discountPercent = 10;

        // Calculate discount amount
        double discount = (fee * discountPercent) / 100;

        // Calculate final fee
        double finalFee = fee - discount;

        // Display result
        System.out.println("The discount amount is INR "
                + discount
                + " and final discounted fee is INR "
                + finalFee);
    }
}
