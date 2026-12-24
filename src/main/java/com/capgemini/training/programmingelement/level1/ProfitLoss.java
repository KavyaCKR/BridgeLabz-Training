package com.capgemini.training.programmingelement.level1;

// Program to calculate profit and profit percentage

public class ProfitLoss {
    public static void main(String[] args) {

        // Declare cost price and selling price
        double costPrice = 129;
        double sellingPrice = 191;

        // Calculate profit
        double profit = sellingPrice - costPrice;

        // Calculate profit percentage
        double profitPercentage = (profit / costPrice) * 100;

        // Display result using a single print statement
        System.out.println("The Cost Price is INR " + costPrice
                + " and Selling Price is INR " + sellingPrice
                + "\nThe Profit is INR " + profit
                + " and the Profit Percentage is "
                + profitPercentage);
    }
}
