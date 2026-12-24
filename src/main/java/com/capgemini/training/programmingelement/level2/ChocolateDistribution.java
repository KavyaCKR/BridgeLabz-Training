package com.capgemini.training.programmingelement.level2;


import java.util.Scanner;

// Program to distribute chocolates among children
public class ChocolateDistribution {

    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Declare variables
        int numberOfChocolates;
        int numberOfChildren;
        int chocolatesPerChild;
        int remainingChocolates;

        // Get number of chocolates
        System.out.print("Enter number of chocolates: ");
        numberOfChocolates = input.nextInt();

        // Get number of children
        System.out.print("Enter number of children: ");
        numberOfChildren = input.nextInt();

        // Calculate chocolates per child and remaining chocolates
        chocolatesPerChild = numberOfChocolates / numberOfChildren;
        remainingChocolates = numberOfChocolates % numberOfChildren;

        // Display distribution details
        System.out.println("The number of chocolates each child gets is "
                + chocolatesPerChild
                + " and the number of remaining chocolates are "
                + remainingChocolates);

        input.close();
    }
}

