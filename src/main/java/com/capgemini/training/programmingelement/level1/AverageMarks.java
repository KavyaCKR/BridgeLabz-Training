package com.capgemini.training.programmingelement.level1;

// Program to calculate average PCM marks

public class AverageMarks {
    public static void main(String[] args) {

        // Declare marks
        int mathsMarks = 94;
        int physicsMarks = 95;
        int chemistryMarks = 96;

        // Calculate total marks
        int totalMarks = mathsMarks + physicsMarks + chemistryMarks;

        // Calculate average
        double averageMarks = totalMarks / 3.0;

        // Display result
        System.out.println("Sam's average mark in PCM is "
                + averageMarks);
    }
}
