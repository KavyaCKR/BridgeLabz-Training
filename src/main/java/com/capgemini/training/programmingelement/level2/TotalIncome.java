package com.capgemini.training.programmingelement.level2;


import java.util.Scanner;

// Program to calculate total income using salary and bonus
public class TotalIncome {

    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Declare variables
        double salary;
        double bonus;
        double totalIncome;

        // Get salary from user
        System.out.print("Enter salary: ");
        salary = input.nextDouble();

        // Get bonus from user
        System.out.print("Enter bonus: ");
        bonus = input.nextDouble();

        // Calculate total income
        totalIncome = salary + bonus;

        // Display result
        System.out.println("The salary is INR " + salary
                + " and bonus is INR " + bonus
                + ". Hence Total Income is INR " + totalIncome);

        input.close();
    }
}

