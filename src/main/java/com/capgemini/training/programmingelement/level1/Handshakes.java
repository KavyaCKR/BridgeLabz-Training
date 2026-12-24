package com.capgemini.training.programmingelement.level1;

// Program to calculate maximum number of handshakes

import java.util.Scanner;

public class Handshakes {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Declare variable
        int numberOfStudents;

        // Take user input
        System.out.print("Enter number of students: ");
        numberOfStudents = input.nextInt();

        // Calculate maximum handshakes
        long handshakes = ((long) numberOfStudents
                * (numberOfStudents - 1)) / 2;

        // Display result
        System.out.println("The maximum number of handshakes is "
                + handshakes);

        // Close Scanner
        input.close();
    }
}
