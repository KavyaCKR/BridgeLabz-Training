package com.capgemini.training.programmingelement.level1;

// Program to calculate Harry's age

public class HarryAge {
    public static void main(String[] args) {

        // Declare variables
        int birthYear = 2000;
        int currentYear = 2024;

        // Calculate age
        int age = currentYear - birthYear;

        // Display result
        System.out.println("Harry's age in " + currentYear
                + " is " + age);
    }
}
